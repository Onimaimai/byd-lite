.class public final Lcom/byd/lite/ui/ac/RemoteAcDefaults;
.super Ljava/lang/Object;
.source "AcScheduleEngine.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0011\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\u0008\u0087\u0008\u0018\u00002\u00020\u0001B%\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\'\u0010\u0013\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000c\u0010\t\"\u0004\u0008\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\t\"\u0004\u0008\u000f\u0010\u000b"
    }
    d2 = {
        "Lcom/byd/lite/ui/ac/RemoteAcDefaults;",
        "",
        "tempC",
        "",
        "durationMin",
        "cycleMode",
        "<init>",
        "(III)V",
        "getTempC",
        "()I",
        "setTempC",
        "(I)V",
        "getDurationMin",
        "setDurationMin",
        "getCycleMode",
        "setCycleMode",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "toString",
        ""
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
.field private cycleMode:I

.field private durationMin:I

.field private tempC:I


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method public constructor <init>()V
    .registers 7

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;-><init>(IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(III)V
    .registers 4

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    iput p1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    .line 41
    iput p2, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    .line 42
    iput p3, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    return-void
.end method

.method public synthetic constructor <init>(IIIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .registers 6

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_6

    const/16 p1, 0x18

    :cond_6
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_c

    const/16 p2, 0xa

    :cond_c
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_11

    const/4 p3, 0x2

    .line 39
    :cond_11
    invoke-direct {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;-><init>(III)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/byd/lite/ui/ac/RemoteAcDefaults;IIIILjava/lang/Object;)Lcom/byd/lite/ui/ac/RemoteAcDefaults;
    .registers 6

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_6

    iget p1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    :cond_6
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_c

    iget p2, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    :cond_c
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_12

    iget p3, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    :cond_12
    invoke-virtual {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->copy(III)Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    return p0
.end method

.method public final component2()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    return p0
.end method

.method public final component3()I
    .registers 1

    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    return p0
.end method

.method public final copy(III)Lcom/byd/lite/ui/ac/RemoteAcDefaults;
    .registers 4

    new-instance p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    invoke-direct {p0, p1, p2, p3}, Lcom/byd/lite/ui/ac/RemoteAcDefaults;-><init>(III)V

    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    :cond_4
    instance-of v1, p1, Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    :cond_a
    check-cast p1, Lcom/byd/lite/ui/ac/RemoteAcDefaults;

    iget v1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    iget v3, p1, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    if-eq v1, v3, :cond_13

    return v2

    :cond_13
    iget v1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    iget v3, p1, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    if-eq v1, v3, :cond_1a

    return v2

    :cond_1a
    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    iget p1, p1, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    if-eq p0, p1, :cond_21

    return v2

    :cond_21
    return v0
.end method

.method public final getCycleMode()I
    .registers 1

    .line 42
    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    return p0
.end method

.method public final getDurationMin()I
    .registers 1

    .line 41
    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    return p0
.end method

.method public final getTempC()I
    .registers 1

    .line 40
    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    return p0
.end method

.method public hashCode()I
    .registers 3

    iget v0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public final setCycleMode(I)V
    .registers 2

    .line 42
    iput p1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    return-void
.end method

.method public final setDurationMin(I)V
    .registers 2

    .line 41
    iput p1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    return-void
.end method

.method public final setTempC(I)V
    .registers 2

    .line 40
    iput p1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 5

    iget v0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->tempC:I

    iget v1, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->durationMin:I

    iget p0, p0, Lcom/byd/lite/ui/ac/RemoteAcDefaults;->cycleMode:I

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RemoteAcDefaults(tempC="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", durationMin="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", cycleMode="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
