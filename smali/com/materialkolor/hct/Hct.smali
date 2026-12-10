.class public final Lcom/materialkolor/hct/Hct;
.super Ljava/lang/Object;
.source "Hct.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/hct/Hct$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0006\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0013\u0010\u001c\u001a\u00020\u00192\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u001e\u001a\u00020\u0003H\u0016J\u0008\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\tR\u0011\u0010\u000c\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\t\u00a8\u0006\""
    }
    d2 = {
        "Lcom/materialkolor/hct/Hct;",
        "",
        "argb",
        "",
        "<init>",
        "(I)V",
        "hue",
        "",
        "getHue",
        "()D",
        "chroma",
        "getChroma",
        "tone",
        "getTone",
        "toInt",
        "withHue",
        "newHue",
        "withChroma",
        "newChroma",
        "withTone",
        "newTone",
        "inViewingConditions",
        "vc",
        "Lcom/materialkolor/hct/ViewingConditions;",
        "isBlue",
        "",
        "isYellow",
        "isCyan",
        "equals",
        "other",
        "hashCode",
        "toString",
        "",
        "Companion",
        "material-color-utilities"
    }
    k = 0x1
    mv = {
        0x2,
        0x3,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/materialkolor/hct/Hct$Companion;


# instance fields
.field private final argb:I

.field private final chroma:D

.field private final hue:D

.field private final tone:D


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/materialkolor/hct/Hct$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/materialkolor/hct/Hct$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    return-void
.end method

.method private constructor <init>(I)V
    .locals 3

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    iput p1, p0, Lcom/materialkolor/hct/Hct;->argb:I

    .line 49
    sget-object v0, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    invoke-virtual {v0, p1}, Lcom/materialkolor/hct/Cam16$Companion;->fromInt(I)Lcom/materialkolor/hct/Cam16;

    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/materialkolor/hct/Cam16;->getHue()D

    move-result-wide v1

    iput-wide v1, p0, Lcom/materialkolor/hct/Hct;->hue:D

    .line 51
    invoke-virtual {v0}, Lcom/materialkolor/hct/Cam16;->getChroma()D

    move-result-wide v0

    iput-wide v0, p0, Lcom/materialkolor/hct/Hct;->chroma:D

    .line 52
    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    invoke-virtual {v0, p1}, Lcom/materialkolor/utils/ColorUtils;->lstarFromArgb(I)D

    move-result-wide v0

    iput-wide v0, p0, Lcom/materialkolor/hct/Hct;->tone:D

    return-void
.end method

.method public synthetic constructor <init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/materialkolor/hct/Hct;-><init>(I)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/materialkolor/hct/Hct;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/materialkolor/hct/Hct;

    iget p0, p0, Lcom/materialkolor/hct/Hct;->argb:I

    iget p1, p1, Lcom/materialkolor/hct/Hct;->argb:I

    if-eq p0, p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getChroma()D
    .locals 2

    .line 45
    iget-wide v0, p0, Lcom/materialkolor/hct/Hct;->chroma:D

    return-wide v0
.end method

.method public final getHue()D
    .locals 2

    .line 44
    iget-wide v0, p0, Lcom/materialkolor/hct/Hct;->hue:D

    return-wide v0
.end method

.method public final getTone()D
    .locals 2

    .line 46
    iget-wide v0, p0, Lcom/materialkolor/hct/Hct;->tone:D

    return-wide v0
.end method

.method public hashCode()I
    .locals 0

    iget p0, p0, Lcom/materialkolor/hct/Hct;->argb:I

    return p0
.end method

.method public final inViewingConditions(Lcom/materialkolor/hct/ViewingConditions;)Lcom/materialkolor/hct/Hct;
    .locals 8

    const-string/jumbo v0, "vc"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    sget-object v0, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->toInt()I

    move-result p0

    invoke-virtual {v0, p0}, Lcom/materialkolor/hct/Cam16$Companion;->fromInt(I)Lcom/materialkolor/hct/Cam16;

    move-result-object p0

    const/4 v0, 0x0

    .line 97
    invoke-virtual {p0, p1, v0}, Lcom/materialkolor/hct/Cam16;->xyzInViewingConditions(Lcom/materialkolor/hct/ViewingConditions;[D)[D

    move-result-object p0

    .line 100
    sget-object v0, Lcom/materialkolor/hct/Cam16;->Companion:Lcom/materialkolor/hct/Cam16$Companion;

    const/4 p1, 0x0

    .line 101
    aget-wide v1, p0, p1

    const/4 p1, 0x1

    .line 102
    aget-wide v3, p0, p1

    const/4 v5, 0x2

    .line 103
    aget-wide v5, p0, v5

    .line 104
    sget-object v7, Lcom/materialkolor/hct/ViewingConditions;->Companion:Lcom/materialkolor/hct/ViewingConditions$Companion;

    invoke-virtual {v7}, Lcom/materialkolor/hct/ViewingConditions$Companion;->getDEFAULT()Lcom/materialkolor/hct/ViewingConditions;

    move-result-object v7

    .line 100
    invoke-virtual/range {v0 .. v7}, Lcom/materialkolor/hct/Cam16$Companion;->fromXyzInViewingConditions(DDDLcom/materialkolor/hct/ViewingConditions;)Lcom/materialkolor/hct/Cam16;

    move-result-object v0

    .line 110
    sget-object v1, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {v0}, Lcom/materialkolor/hct/Cam16;->getHue()D

    move-result-wide v2

    invoke-virtual {v0}, Lcom/materialkolor/hct/Cam16;->getChroma()D

    move-result-wide v4

    sget-object v0, Lcom/materialkolor/utils/ColorUtils;->INSTANCE:Lcom/materialkolor/utils/ColorUtils;

    aget-wide p0, p0, p1

    invoke-virtual {v0, p0, p1}, Lcom/materialkolor/utils/ColorUtils;->lstarFromY(D)D

    move-result-wide v6

    invoke-virtual/range {v1 .. v7}, Lcom/materialkolor/hct/Hct$Companion;->from(DDD)Lcom/materialkolor/hct/Hct;

    move-result-object p0

    return-object p0
.end method

.method public final isBlue()Z
    .locals 3

    .line 113
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v1, p0, Lcom/materialkolor/hct/Hct;->hue:D

    invoke-virtual {v0, v1, v2}, Lcom/materialkolor/hct/Hct$Companion;->isBlue(D)Z

    move-result p0

    return p0
.end method

.method public final isCyan()Z
    .locals 3

    .line 117
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v1, p0, Lcom/materialkolor/hct/Hct;->hue:D

    invoke-virtual {v0, v1, v2}, Lcom/materialkolor/hct/Hct$Companion;->isCyan(D)Z

    move-result p0

    return p0
.end method

.method public final isYellow()Z
    .locals 3

    .line 115
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    iget-wide v1, p0, Lcom/materialkolor/hct/Hct;->hue:D

    invoke-virtual {v0, v1, v2}, Lcom/materialkolor/hct/Hct$Companion;->isYellow(D)Z

    move-result p0

    return p0
.end method

.method public final toInt()I
    .locals 0

    .line 55
    iget p0, p0, Lcom/materialkolor/hct/Hct;->argb:I

    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget p0, p0, Lcom/materialkolor/hct/Hct;->argb:I

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Hct(argb="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public final withChroma(D)Lcom/materialkolor/hct/Hct;
    .locals 8

    .line 71
    new-instance v0, Lcom/materialkolor/hct/Hct;

    sget-object v1, Lcom/materialkolor/hct/HctSolver;->INSTANCE:Lcom/materialkolor/hct/HctSolver;

    iget-wide v2, p0, Lcom/materialkolor/hct/Hct;->hue:D

    iget-wide v6, p0, Lcom/materialkolor/hct/Hct;->tone:D

    move-wide v4, p1

    invoke-virtual/range {v1 .. v7}, Lcom/materialkolor/hct/HctSolver;->solveToInt(DDD)I

    move-result p0

    invoke-direct {v0, p0}, Lcom/materialkolor/hct/Hct;-><init>(I)V

    return-object v0
.end method

.method public final withHue(D)Lcom/materialkolor/hct/Hct;
    .locals 8

    .line 63
    new-instance v0, Lcom/materialkolor/hct/Hct;

    sget-object v1, Lcom/materialkolor/hct/HctSolver;->INSTANCE:Lcom/materialkolor/hct/HctSolver;

    iget-wide v4, p0, Lcom/materialkolor/hct/Hct;->chroma:D

    iget-wide v6, p0, Lcom/materialkolor/hct/Hct;->tone:D

    move-wide v2, p1

    invoke-virtual/range {v1 .. v7}, Lcom/materialkolor/hct/HctSolver;->solveToInt(DDD)I

    move-result p0

    invoke-direct {v0, p0}, Lcom/materialkolor/hct/Hct;-><init>(I)V

    return-object v0
.end method

.method public final withTone(D)Lcom/materialkolor/hct/Hct;
    .locals 8

    .line 79
    new-instance v0, Lcom/materialkolor/hct/Hct;

    sget-object v1, Lcom/materialkolor/hct/HctSolver;->INSTANCE:Lcom/materialkolor/hct/HctSolver;

    iget-wide v2, p0, Lcom/materialkolor/hct/Hct;->hue:D

    iget-wide v4, p0, Lcom/materialkolor/hct/Hct;->chroma:D

    move-wide v6, p1

    invoke-virtual/range {v1 .. v7}, Lcom/materialkolor/hct/HctSolver;->solveToInt(DDD)I

    move-result p0

    invoke-direct {v0, p0}, Lcom/materialkolor/hct/Hct;-><init>(I)V

    return-object v0
.end method
