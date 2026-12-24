package com.byd.lite.range;
/** Receipt-age checks only: they make no claim about the vehicle's measurement time. *\n * Dynamic range = SOC * capacity / latest 50km average consumption (km), updated on each status refresh. */
public final class RangePolicy {
 public static final long OBS_MAX=30*60_000L, RESULT_MAX=7*24*60*60_000L;
 public static int estimate(long now,long observed,int soc,boolean noncharging,long tripEnd,double remainingKm) {
  // Charging no longer suppresses the estimate: SOC*capacity/average stays meaningful while plugged in.
  if(observed<=0 || observed>now || now-observed>OBS_MAX || tripEnd<=0 || tripEnd>now || now-tripEnd>RESULT_MAX || observed<tripEnd || soc<0 || soc>100 || !Double.isFinite(remainingKm) || remainingKm<1 || remainingKm>3000) return -1;
  return (int)Math.round(remainingKm);
 }
}
