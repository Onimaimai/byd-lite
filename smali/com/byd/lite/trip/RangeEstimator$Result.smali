.class public final Lcom/byd/lite/trip/RangeEstimator$Result;
.super Ljava/lang/Object;
.source "RangeEstimator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/trip/RangeEstimator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation


# instance fields
.field public final endSoc:I

.field public final fullRangeKm:D

.field public final percentPer100Km:D

.field public final remainingRangeKm:D

.field public final socDropPercentPoints:I

.field public final startSoc:I


# direct methods
.method constructor <init>(DDDIII)V
    .registers 10

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    iput-wide p1, p0, Lcom/byd/lite/trip/RangeEstimator$Result;->percentPer100Km:D

    iput-wide p3, p0, Lcom/byd/lite/trip/RangeEstimator$Result;->fullRangeKm:D

    iput-wide p5, p0, Lcom/byd/lite/trip/RangeEstimator$Result;->remainingRangeKm:D

    .line 23
    iput p7, p0, Lcom/byd/lite/trip/RangeEstimator$Result;->socDropPercentPoints:I

    iput p8, p0, Lcom/byd/lite/trip/RangeEstimator$Result;->startSoc:I

    iput p9, p0, Lcom/byd/lite/trip/RangeEstimator$Result;->endSoc:I

    return-void
.end method
