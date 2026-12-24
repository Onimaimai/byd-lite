package com.byd.lite.trip;

import java.util.List;

/** Pure calculation from explicit cloud responses at local receipt times, not vehicle measurement times. */
public final class RangeEstimator {
    public static final long MAX_EDGE_MS = 5 * 60_000L;
    /** Curve display gap. */
    public static final long MAX_GAP_MS = 15 * 60_000L;
    /** Cloud trip boundaries are sparse: local samples between them may be up to 45 min apart. */
    public static final long TRIP_MAX_GAP_MS = 45 * 60_000L;
    public static final class Sample {
        public final long timeMs; public final int soc; public final boolean charging, trusted;
        public Sample(long timeMs, int soc, boolean charging, boolean trusted) {
            this.timeMs=timeMs; this.soc=soc; this.charging=charging; this.trusted=trusted;
        }
    }
    public static final class Result {
        public final double percentPer100Km, fullRangeKm, remainingRangeKm;
        public final int socDropPercentPoints, startSoc, endSoc;
        Result(double p, double f, double r, int drop, int start, int end) {
            percentPer100Km=p; fullRangeKm=f; remainingRangeKm=r;
            socDropPercentPoints=drop; startSoc=start; endSoc=end;
        }
    }
    /** ordered chronological samples for exactly one VIN; null means no defensible estimate. */
    public static Result estimate(long start, long end, double km, List<Sample> samples) {
        if (start <= 0 || end <= start || !Double.isFinite(km) || km < 1 || samples == null || samples.size() < 2) return null;
        // Reject unordered/duplicate samples before selecting boundaries.
        for (int i=0;i<samples.size();i++) {
            Sample s=samples.get(i);
            if (s == null || (i>0 && s.timeMs <= samples.get(i-1).timeMs)) return null;
        }
        // Closest bracketing observations; if the cloud trip boundary falls between samples,
        // allow the nearest observation on the other side within MAX_EDGE_MS.
        int left=-1, right=-1;
        for (int i=0;i<samples.size();i++) if (samples.get(i).timeMs <= start) left=i;
        if (left < 0) {
            for (int i=0;i<samples.size();i++) {
                Sample s=samples.get(i);
                if (s.timeMs > start) { if (s.timeMs - start <= MAX_EDGE_MS) left=i; break; }
            }
        }
        if (left < 0) return null;
        for (int i=left+1;i<samples.size();i++) {
            if (samples.get(i).timeMs >= end) { right=i; break; }
        }
        if (right < 0) {
            for (int i=left+1;i<samples.size();i++) {
                Sample s=samples.get(i);
                if (s.timeMs < end) right=i; else break;
            }
            if (right < 0 || end - samples.get(right).timeMs > MAX_EDGE_MS) return null;
        }
        if (right > left + 1 && samples.get(right).timeMs - end > MAX_EDGE_MS) {
            // The first sample after the trip end can be too far away; fall back to the
            // closest observation before the end when that one is within MAX_EDGE_MS.
            Sample before = samples.get(right - 1);
            if (end - before.timeMs <= MAX_EDGE_MS) right = right - 1;
        }
        if (right <= left) return null;
        Sample first=samples.get(left), last=samples.get(right);
        if (start - first.timeMs > MAX_EDGE_MS || last.timeMs - end > MAX_EDGE_MS) return null;
        // Preferred: every sample explicitly known to be non-charging.
        Result strict=compute(start,end,km,samples,left,right,true);
        if (strict!=null) return strict;
        // Fallback: SOC change only. Legacy rows were recorded before chargingState/chargeState
        // were parsed correctly (all flagged charging), so ignore those flags and rely on the
        // SOC trajectory itself: it must be valid and never rise during the trip.
        return compute(start,end,km,samples,left,right,false);
    }
    private static Result compute(long start,long end,double km,List<Sample> samples,int left,int right,boolean strict) {
        Sample prev=null;
        Sample first=samples.get(left);
        for (int i=left;i<=right;i++) {
            Sample s=samples.get(i);
            if (strict && (!s.trusted || s.charging)) return null;
            if (s.soc < 0 || s.soc > 100) return null;
            if (prev != null) {
                if (s.timeMs-prev.timeMs > TRIP_MAX_GAP_MS) return null;
                if (s.soc > prev.soc) {
                    // Quantized integer SOC can wobble by one point between two cloud polls
                    // (e.g. 71 -> 72 -> 71). Treat a single +1 step that never exceeds the
                    // trip's starting SOC as noise; any larger or drifting rise still means
                    // the trajectory is not a reliable discharge (charging or bad data).
                    if (s.soc-prev.soc > 1 || s.soc > first.soc) return null;
                }
            }
            prev=s;
        }
        Sample last=samples.get(right);
        int drop=first.soc-last.soc;
        if (drop < 2) return null; // quantized integer SOC makes smaller changes too noisy
        double per=drop*100.0/km;
        return new Result(per, km*100.0/drop, km*last.soc/drop, drop, first.soc, last.soc);
    }
}
