.class public final Lcom/byd/lite/trip/RangeEstimator$Sample;
.super Ljava/lang/Object;
.source "RangeEstimator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/trip/RangeEstimator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Sample"
.end annotation


# instance fields
.field public final charging:Z

.field public final soc:I

.field public final timeMs:J

.field public final trusted:Z


# direct methods
.method public constructor <init>(JIZZ)V
    .registers 6

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    iput-wide p1, p0, Lcom/byd/lite/trip/RangeEstimator$Sample;->timeMs:J

    iput p3, p0, Lcom/byd/lite/trip/RangeEstimator$Sample;->soc:I

    iput-boolean p4, p0, Lcom/byd/lite/trip/RangeEstimator$Sample;->charging:Z

    iput-boolean p5, p0, Lcom/byd/lite/trip/RangeEstimator$Sample;->trusted:Z

    return-void
.end method
