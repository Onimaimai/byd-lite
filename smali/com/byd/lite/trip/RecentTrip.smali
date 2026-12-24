.class public final Lcom/byd/lite/trip/RecentTrip;
.super Ljava/lang/Object;
.source "RecentTrip.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008;\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u00e9\u0001\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u0010\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u0010\u0010<\u001a\u0004\u0018\u00010\u0008H\u00c6\u0003\u00a2\u0006\u0002\u0010%J\u0010\u0010=\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u000b\u0010>\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u0010\u0010E\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u0010\u0010F\u001a\u0004\u0018\u00010\u0008H\u00c6\u0003\u00a2\u0006\u0002\u0010%J\t\u0010G\u001a\u00020\u0016H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u0010\u0010J\u001a\u0004\u0018\u00010\u0008H\u00c6\u0003\u00a2\u0006\u0002\u0010%J\u000b\u0010K\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u00f0\u0001\u0010L\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00082\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00082\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00162\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00082\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010MJ\u0013\u0010N\u001a\u00020\u00162\u0008\u0010O\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010P\u001a\u00020\u0008H\u00d6\u0001J\t\u0010Q\u001a\u00020\u000bH\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\u0008\u001d\u0010\u001eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\u0008 \u0010\u001eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\u0008!\u0010\"R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\u0008$\u0010%R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\u0008\'\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008(\u0010)R\u0013\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008*\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008+\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008,\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008-\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008.\u0010/R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\u00080\u0010\"R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\u00081\u0010\"R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\u00082\u0010%R\u0011\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00083\u00104R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00085\u0010)R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\u00086\u0010\"R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\n\n\u0002\u0010&\u001a\u0004\u00087\u0010%R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u00088\u0010)"
    }
    d2 = {
        "Lcom/byd/lite/trip/RecentTrip;",
        "",
        "startedAtMs",
        "",
        "endedAtMs",
        "distanceKm",
        "",
        "durationMinutes",
        "",
        "energyKwh",
        "startLabel",
        "",
        "endLabel",
        "vehicle",
        "vehicleVin",
        "batteryCurve",
        "estimate",
        "Lcom/byd/lite/trip/RangeEstimator$Result;",
        "avgKwhPer100Km",
        "estimatedRemainingKm",
        "currentSoc",
        "ongoing",
        "",
        "endReason",
        "maxSpeed",
        "pointCount",
        "tripId",
        "<init>",
        "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)V",
        "getStartedAtMs",
        "()Ljava/lang/Long;",
        "Ljava/lang/Long;",
        "getEndedAtMs",
        "getDistanceKm",
        "()Ljava/lang/Double;",
        "Ljava/lang/Double;",
        "getDurationMinutes",
        "()Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "getEnergyKwh",
        "getStartLabel",
        "()Ljava/lang/String;",
        "getEndLabel",
        "getVehicle",
        "getVehicleVin",
        "getBatteryCurve",
        "getEstimate",
        "()Lcom/byd/lite/trip/RangeEstimator$Result;",
        "getAvgKwhPer100Km",
        "getEstimatedRemainingKm",
        "getCurrentSoc",
        "getOngoing",
        "()Z",
        "getEndReason",
        "getMaxSpeed",
        "getPointCount",
        "getTripId",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "component10",
        "component11",
        "component12",
        "component13",
        "component14",
        "component15",
        "component16",
        "component17",
        "component18",
        "component19",
        "copy",
        "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)Lcom/byd/lite/trip/RecentTrip;",
        "equals",
        "other",
        "hashCode",
        "toString"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final avgKwhPer100Km:Ljava/lang/Double;

.field private final batteryCurve:Ljava/lang/String;

.field private final currentSoc:Ljava/lang/Integer;

.field private final distanceKm:Ljava/lang/Double;

.field private final durationMinutes:Ljava/lang/Integer;

.field private final endLabel:Ljava/lang/String;

.field private final endReason:Ljava/lang/String;

.field private final endedAtMs:Ljava/lang/Long;

.field private final energyKwh:Ljava/lang/Double;

.field private final estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

.field private final estimatedRemainingKm:Ljava/lang/Double;

.field private final maxSpeed:Ljava/lang/Double;

.field private final ongoing:Z

.field private final pointCount:Ljava/lang/Integer;

.field private final startLabel:Ljava/lang/String;

.field private final startedAtMs:Ljava/lang/Long;

.field private final tripId:Ljava/lang/String;

.field private final vehicle:Ljava/lang/String;

.field private final vehicleVin:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method public constructor <init>()V
    .registers 23

    const v20, 0x7ffff

    const/16 v21, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v21}, Lcom/byd/lite/trip/RecentTrip;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)V
    .registers 20

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    iput-object p1, p0, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    .line 36
    iput-object p2, p0, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    .line 37
    iput-object p3, p0, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    .line 38
    iput-object p4, p0, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    .line 39
    iput-object p5, p0, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    .line 40
    iput-object p6, p0, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    .line 41
    iput-object p7, p0, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    .line 42
    iput-object p8, p0, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    .line 43
    iput-object p9, p0, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    .line 44
    iput-object p10, p0, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    .line 45
    iput-object p11, p0, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    .line 46
    iput-object p12, p0, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    .line 47
    iput-object p13, p0, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    .line 48
    iput-object p14, p0, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    .line 49
    iput-boolean p15, p0, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    move-object/from16 p1, p16

    .line 50
    iput-object p1, p0, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    move-object/from16 p1, p17

    .line 51
    iput-object p1, p0, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    move-object/from16 p1, p18

    .line 52
    iput-object p1, p0, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    move-object/from16 p1, p19

    .line 53
    iput-object p1, p0, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .registers 42

    move/from16 v0, p20

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_8

    const/4 v1, 0x0

    goto :goto_a

    :cond_8
    move-object/from16 v1, p1

    :goto_a
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_10

    const/4 v3, 0x0

    goto :goto_12

    :cond_10
    move-object/from16 v3, p2

    :goto_12
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_18

    const/4 v4, 0x0

    goto :goto_1a

    :cond_18
    move-object/from16 v4, p3

    :goto_1a
    and-int/lit8 v5, v0, 0x8

    if-eqz v5, :cond_20

    const/4 v5, 0x0

    goto :goto_22

    :cond_20
    move-object/from16 v5, p4

    :goto_22
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_28

    const/4 v6, 0x0

    goto :goto_2a

    :cond_28
    move-object/from16 v6, p5

    :goto_2a
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_30

    const/4 v7, 0x0

    goto :goto_32

    :cond_30
    move-object/from16 v7, p6

    :goto_32
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_38

    const/4 v8, 0x0

    goto :goto_3a

    :cond_38
    move-object/from16 v8, p7

    :goto_3a
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_40

    const/4 v9, 0x0

    goto :goto_42

    :cond_40
    move-object/from16 v9, p8

    :goto_42
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_48

    const/4 v10, 0x0

    goto :goto_4a

    :cond_48
    move-object/from16 v10, p9

    :goto_4a
    and-int/lit16 v11, v0, 0x200

    if-eqz v11, :cond_50

    const/4 v11, 0x0

    goto :goto_52

    :cond_50
    move-object/from16 v11, p10

    :goto_52
    and-int/lit16 v12, v0, 0x400

    if-eqz v12, :cond_58

    const/4 v12, 0x0

    goto :goto_5a

    :cond_58
    move-object/from16 v12, p11

    :goto_5a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_60

    const/4 v13, 0x0

    goto :goto_62

    :cond_60
    move-object/from16 v13, p12

    :goto_62
    and-int/lit16 v14, v0, 0x1000

    if-eqz v14, :cond_68

    const/4 v14, 0x0

    goto :goto_6a

    :cond_68
    move-object/from16 v14, p13

    :goto_6a
    and-int/lit16 v15, v0, 0x2000

    if-eqz v15, :cond_70

    const/4 v15, 0x0

    goto :goto_72

    :cond_70
    move-object/from16 v15, p14

    :goto_72
    and-int/lit16 v2, v0, 0x4000

    if-eqz v2, :cond_78

    const/4 v2, 0x0

    goto :goto_7a

    :cond_78
    move/from16 v2, p15

    :goto_7a
    const v16, 0x8000

    and-int v16, v0, v16

    if-eqz v16, :cond_84

    const/16 v16, 0x0

    goto :goto_86

    :cond_84
    move-object/from16 v16, p16

    :goto_86
    const/high16 v17, 0x10000

    and-int v17, v0, v17

    if-eqz v17, :cond_8f

    const/16 v17, 0x0

    goto :goto_91

    :cond_8f
    move-object/from16 v17, p17

    :goto_91
    const/high16 v18, 0x20000

    and-int v18, v0, v18

    if-eqz v18, :cond_9a

    const/16 v18, 0x0

    goto :goto_9c

    :cond_9a
    move-object/from16 v18, p18

    :goto_9c
    const/high16 v19, 0x40000

    and-int v0, v0, v19

    if-eqz v0, :cond_a5

    const/16 p20, 0x0

    goto :goto_a7

    :cond_a5
    move-object/from16 p20, p19

    :goto_a7
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move/from16 p16, v2

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-object/from16 p17, v16

    move-object/from16 p18, v17

    move-object/from16 p19, v18

    .line 34
    invoke-direct/range {p1 .. p20}, Lcom/byd/lite/trip/RecentTrip;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/byd/lite/trip/RecentTrip;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Object;)Lcom/byd/lite/trip/RecentTrip;
    .registers 39

    move-object/from16 v0, p0

    move/from16 v1, p20

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_b

    iget-object v2, v0, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    goto :goto_d

    :cond_b
    move-object/from16 v2, p1

    :goto_d
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_14

    iget-object v3, v0, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    goto :goto_16

    :cond_14
    move-object/from16 v3, p2

    :goto_16
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_1d

    iget-object v4, v0, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    goto :goto_1f

    :cond_1d
    move-object/from16 v4, p3

    :goto_1f
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_26

    iget-object v5, v0, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    goto :goto_28

    :cond_26
    move-object/from16 v5, p4

    :goto_28
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_2f

    iget-object v6, v0, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    goto :goto_31

    :cond_2f
    move-object/from16 v6, p5

    :goto_31
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_38

    iget-object v7, v0, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    goto :goto_3a

    :cond_38
    move-object/from16 v7, p6

    :goto_3a
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_41

    iget-object v8, v0, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    goto :goto_43

    :cond_41
    move-object/from16 v8, p7

    :goto_43
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_4a

    iget-object v9, v0, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    goto :goto_4c

    :cond_4a
    move-object/from16 v9, p8

    :goto_4c
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_53

    iget-object v10, v0, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    goto :goto_55

    :cond_53
    move-object/from16 v10, p9

    :goto_55
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_5c

    iget-object v11, v0, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    goto :goto_5e

    :cond_5c
    move-object/from16 v11, p10

    :goto_5e
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_65

    iget-object v12, v0, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    goto :goto_67

    :cond_65
    move-object/from16 v12, p11

    :goto_67
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_6e

    iget-object v13, v0, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    goto :goto_70

    :cond_6e
    move-object/from16 v13, p12

    :goto_70
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_77

    iget-object v14, v0, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    goto :goto_79

    :cond_77
    move-object/from16 v14, p13

    :goto_79
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_80

    iget-object v15, v0, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    goto :goto_82

    :cond_80
    move-object/from16 v15, p14

    :goto_82
    move-object/from16 p1, v2

    and-int/lit16 v2, v1, 0x4000

    if-eqz v2, :cond_8b

    iget-boolean v2, v0, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    goto :goto_8d

    :cond_8b
    move/from16 v2, p15

    :goto_8d
    const v16, 0x8000

    and-int v16, v1, v16

    if-eqz v16, :cond_97

    iget-object v1, v0, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    goto :goto_99

    :cond_97
    move-object/from16 v1, p16

    :goto_99
    const/high16 v16, 0x10000

    and-int v16, p20, v16

    move-object/from16 p2, v1

    if-eqz v16, :cond_a4

    iget-object v1, v0, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    goto :goto_a6

    :cond_a4
    move-object/from16 v1, p17

    :goto_a6
    const/high16 v16, 0x20000

    and-int v16, p20, v16

    move-object/from16 p3, v1

    if-eqz v16, :cond_b1

    iget-object v1, v0, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    goto :goto_b3

    :cond_b1
    move-object/from16 v1, p18

    :goto_b3
    const/high16 v16, 0x40000

    and-int v16, p20, v16

    if-eqz v16, :cond_c2

    move-object/from16 p4, v1

    iget-object v1, v0, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    move-object/from16 p19, p4

    move-object/from16 p20, v1

    goto :goto_c6

    :cond_c2
    move-object/from16 p20, p19

    move-object/from16 p19, v1

    :goto_c6
    move-object/from16 p17, p2

    move-object/from16 p18, p3

    move/from16 p16, v2

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-object/from16 p2, p1

    move-object/from16 p1, v0

    invoke-virtual/range {p1 .. p20}, Lcom/byd/lite/trip/RecentTrip;->copy(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)Lcom/byd/lite/trip/RecentTrip;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/Long;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    return-object p0
.end method

.method public final component10()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    return-object p0
.end method

.method public final component11()Lcom/byd/lite/trip/RangeEstimator$Result;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    return-object p0
.end method

.method public final component12()Ljava/lang/Double;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    return-object p0
.end method

.method public final component13()Ljava/lang/Double;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    return-object p0
.end method

.method public final component14()Ljava/lang/Integer;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    return-object p0
.end method

.method public final component15()Z
    .registers 1

    iget-boolean p0, p0, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    return p0
.end method

.method public final component16()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    return-object p0
.end method

.method public final component17()Ljava/lang/Double;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    return-object p0
.end method

.method public final component18()Ljava/lang/Integer;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    return-object p0
.end method

.method public final component19()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    return-object p0
.end method

.method public final component2()Ljava/lang/Long;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    return-object p0
.end method

.method public final component3()Ljava/lang/Double;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    return-object p0
.end method

.method public final component4()Ljava/lang/Integer;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    return-object p0
.end method

.method public final component5()Ljava/lang/Double;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    return-object p0
.end method

.method public final component6()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    return-object p0
.end method

.method public final component7()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    return-object p0
.end method

.method public final component8()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    return-object p0
.end method

.method public final component9()Ljava/lang/String;
    .registers 1

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    return-object p0
.end method

.method public final copy(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)Lcom/byd/lite/trip/RecentTrip;
    .registers 40

    new-instance v0, Lcom/byd/lite/trip/RecentTrip;

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move/from16 v15, p15

    move-object/from16 v16, p16

    move-object/from16 v17, p17

    move-object/from16 v18, p18

    move-object/from16 v19, p19

    invoke-direct/range {v0 .. v19}, Lcom/byd/lite/trip/RecentTrip;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/byd/lite/trip/RangeEstimator$Result;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    :cond_4
    instance-of v1, p1, Lcom/byd/lite/trip/RecentTrip;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    :cond_a
    check-cast p1, Lcom/byd/lite/trip/RecentTrip;

    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    return v2

    :cond_17
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    return v2

    :cond_22
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2d

    return v2

    :cond_2d
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_38

    return v2

    :cond_38
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_43

    return v2

    :cond_43
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4e

    return v2

    :cond_4e
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    return v2

    :cond_59
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_64

    return v2

    :cond_64
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6f

    return v2

    :cond_6f
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7a

    return v2

    :cond_7a
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_85

    return v2

    :cond_85
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_90

    return v2

    :cond_90
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9b

    return v2

    :cond_9b
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a6

    return v2

    :cond_a6
    iget-boolean v1, p0, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    iget-boolean v3, p1, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    if-eq v1, v3, :cond_ad

    return v2

    :cond_ad
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b8

    return v2

    :cond_b8
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c3

    return v2

    :cond_c3
    iget-object v1, p0, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    iget-object v3, p1, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_ce

    return v2

    :cond_ce
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    iget-object p1, p1, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_d9

    return v2

    :cond_d9
    return v0
.end method

.method public final getAvgKwhPer100Km()Ljava/lang/Double;
    .registers 1

    .line 46
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    return-object p0
.end method

.method public final getBatteryCurve()Ljava/lang/String;
    .registers 1

    .line 44
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    return-object p0
.end method

.method public final getCurrentSoc()Ljava/lang/Integer;
    .registers 1

    .line 48
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    return-object p0
.end method

.method public final getDistanceKm()Ljava/lang/Double;
    .registers 1

    .line 37
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    return-object p0
.end method

.method public final getDurationMinutes()Ljava/lang/Integer;
    .registers 1

    .line 38
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    return-object p0
.end method

.method public final getEndLabel()Ljava/lang/String;
    .registers 1

    .line 41
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    return-object p0
.end method

.method public final getEndReason()Ljava/lang/String;
    .registers 1

    .line 50
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    return-object p0
.end method

.method public final getEndedAtMs()Ljava/lang/Long;
    .registers 1

    .line 36
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    return-object p0
.end method

.method public final getEnergyKwh()Ljava/lang/Double;
    .registers 1

    .line 39
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    return-object p0
.end method

.method public final getEstimate()Lcom/byd/lite/trip/RangeEstimator$Result;
    .registers 1

    .line 45
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    return-object p0
.end method

.method public final getEstimatedRemainingKm()Ljava/lang/Double;
    .registers 1

    .line 47
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    return-object p0
.end method

.method public final getMaxSpeed()Ljava/lang/Double;
    .registers 1

    .line 51
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    return-object p0
.end method

.method public final getOngoing()Z
    .registers 1

    .line 49
    iget-boolean p0, p0, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    return p0
.end method

.method public final getPointCount()Ljava/lang/Integer;
    .registers 1

    .line 52
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    return-object p0
.end method

.method public final getStartLabel()Ljava/lang/String;
    .registers 1

    .line 40
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    return-object p0
.end method

.method public final getStartedAtMs()Ljava/lang/Long;
    .registers 1

    .line 35
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    return-object p0
.end method

.method public final getTripId()Ljava/lang/String;
    .registers 1

    .line 53
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    return-object p0
.end method

.method public final getVehicle()Ljava/lang/String;
    .registers 1

    .line 42
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    return-object p0
.end method

.method public final getVehicleVin()Ljava/lang/String;
    .registers 1

    .line 43
    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    return-object p0
.end method

.method public hashCode()I
    .registers 4

    iget-object v0, p0, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    const/4 v1, 0x0

    if-nez v0, :cond_7

    move v0, v1

    goto :goto_b

    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_b
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    if-nez v2, :cond_13

    move v2, v1

    goto :goto_17

    :cond_13
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_17
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    if-nez v2, :cond_20

    move v2, v1

    goto :goto_24

    :cond_20
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_24
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    if-nez v2, :cond_2d

    move v2, v1

    goto :goto_31

    :cond_2d
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_31
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    if-nez v2, :cond_3a

    move v2, v1

    goto :goto_3e

    :cond_3a
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_3e
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    if-nez v2, :cond_47

    move v2, v1

    goto :goto_4b

    :cond_47
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_4b
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    if-nez v2, :cond_54

    move v2, v1

    goto :goto_58

    :cond_54
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_58
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    if-nez v2, :cond_61

    move v2, v1

    goto :goto_65

    :cond_61
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_65
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    if-nez v2, :cond_6e

    move v2, v1

    goto :goto_72

    :cond_6e
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_72
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    if-nez v2, :cond_7b

    move v2, v1

    goto :goto_7f

    :cond_7b
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_7f
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    if-nez v2, :cond_88

    move v2, v1

    goto :goto_8c

    :cond_88
    invoke-virtual {v2}, Lcom/byd/lite/trip/RangeEstimator$Result;->hashCode()I

    move-result v2

    :goto_8c
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    if-nez v2, :cond_95

    move v2, v1

    goto :goto_99

    :cond_95
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_99
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    if-nez v2, :cond_a2

    move v2, v1

    goto :goto_a6

    :cond_a2
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_a6
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    if-nez v2, :cond_af

    move v2, v1

    goto :goto_b3

    :cond_af
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_b3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v2, p0, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    invoke-static {v2}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v2

    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    if-nez v2, :cond_c5

    move v2, v1

    goto :goto_c9

    :cond_c5
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_c9
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    if-nez v2, :cond_d2

    move v2, v1

    goto :goto_d6

    :cond_d2
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_d6
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    if-nez v2, :cond_df

    move v2, v1

    goto :goto_e3

    :cond_df
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_e3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    if-nez p0, :cond_eb

    goto :goto_ef

    :cond_eb
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_ef
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 21

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/byd/lite/trip/RecentTrip;->startedAtMs:Ljava/lang/Long;

    iget-object v2, v0, Lcom/byd/lite/trip/RecentTrip;->endedAtMs:Ljava/lang/Long;

    iget-object v3, v0, Lcom/byd/lite/trip/RecentTrip;->distanceKm:Ljava/lang/Double;

    iget-object v4, v0, Lcom/byd/lite/trip/RecentTrip;->durationMinutes:Ljava/lang/Integer;

    iget-object v5, v0, Lcom/byd/lite/trip/RecentTrip;->energyKwh:Ljava/lang/Double;

    iget-object v6, v0, Lcom/byd/lite/trip/RecentTrip;->startLabel:Ljava/lang/String;

    iget-object v7, v0, Lcom/byd/lite/trip/RecentTrip;->endLabel:Ljava/lang/String;

    iget-object v8, v0, Lcom/byd/lite/trip/RecentTrip;->vehicle:Ljava/lang/String;

    iget-object v9, v0, Lcom/byd/lite/trip/RecentTrip;->vehicleVin:Ljava/lang/String;

    iget-object v10, v0, Lcom/byd/lite/trip/RecentTrip;->batteryCurve:Ljava/lang/String;

    iget-object v11, v0, Lcom/byd/lite/trip/RecentTrip;->estimate:Lcom/byd/lite/trip/RangeEstimator$Result;

    iget-object v12, v0, Lcom/byd/lite/trip/RecentTrip;->avgKwhPer100Km:Ljava/lang/Double;

    iget-object v13, v0, Lcom/byd/lite/trip/RecentTrip;->estimatedRemainingKm:Ljava/lang/Double;

    iget-object v14, v0, Lcom/byd/lite/trip/RecentTrip;->currentSoc:Ljava/lang/Integer;

    iget-boolean v15, v0, Lcom/byd/lite/trip/RecentTrip;->ongoing:Z

    move/from16 v16, v15

    iget-object v15, v0, Lcom/byd/lite/trip/RecentTrip;->endReason:Ljava/lang/String;

    move-object/from16 v17, v15

    iget-object v15, v0, Lcom/byd/lite/trip/RecentTrip;->maxSpeed:Ljava/lang/Double;

    move-object/from16 v18, v15

    iget-object v15, v0, Lcom/byd/lite/trip/RecentTrip;->pointCount:Ljava/lang/Integer;

    iget-object v0, v0, Lcom/byd/lite/trip/RecentTrip;->tripId:Ljava/lang/String;

    move-object/from16 p0, v0

    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v19, v15

    const-string v15, "RecentTrip(startedAtMs="

    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", endedAtMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", distanceKm="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", durationMinutes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", energyKwh="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", startLabel="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", endLabel="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", vehicle="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", vehicleVin="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", batteryCurve="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", estimate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", avgKwhPer100Km="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", estimatedRemainingKm="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", currentSoc="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", ongoing="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", endReason="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v17

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", maxSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v18

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", pointCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v19

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", tripId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
