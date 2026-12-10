.class public final Lcom/materialkolor/dynamiccolor/ToneDeltaPair;
.super Ljava/lang/Object;
.source "ToneDeltaPair.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001:\u0001 B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\n\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0013\u0010\u001a\u001a\u00020\n2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u001c\u001a\u00020\u001dH\u0016J\u0008\u0010\u001e\u001a\u00020\u001fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u000c\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006!"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/ToneDeltaPair;",
        "",
        "roleA",
        "Lcom/materialkolor/dynamiccolor/DynamicColor;",
        "roleB",
        "delta",
        "",
        "polarity",
        "Lcom/materialkolor/dynamiccolor/TonePolarity;",
        "stayTogether",
        "",
        "deltaConstraint",
        "Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;",
        "<init>",
        "(Lcom/materialkolor/dynamiccolor/DynamicColor;Lcom/materialkolor/dynamiccolor/DynamicColor;DLcom/materialkolor/dynamiccolor/TonePolarity;ZLcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;)V",
        "getRoleA",
        "()Lcom/materialkolor/dynamiccolor/DynamicColor;",
        "getRoleB",
        "getDelta",
        "()D",
        "getPolarity",
        "()Lcom/materialkolor/dynamiccolor/TonePolarity;",
        "getStayTogether",
        "()Z",
        "getDeltaConstraint",
        "()Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
        "",
        "DeltaConstraint",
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


# instance fields
.field private final delta:D

.field private final deltaConstraint:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

.field private final polarity:Lcom/materialkolor/dynamiccolor/TonePolarity;

.field private final roleA:Lcom/materialkolor/dynamiccolor/DynamicColor;

.field private final roleB:Lcom/materialkolor/dynamiccolor/DynamicColor;

.field private final stayTogether:Z


# direct methods
.method public constructor <init>(Lcom/materialkolor/dynamiccolor/DynamicColor;Lcom/materialkolor/dynamiccolor/DynamicColor;DLcom/materialkolor/dynamiccolor/TonePolarity;ZLcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;)V
    .locals 1

    const-string v0, "roleA"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "roleB"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "polarity"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deltaConstraint"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 51
    iput-object p1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleA:Lcom/materialkolor/dynamiccolor/DynamicColor;

    .line 52
    iput-object p2, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleB:Lcom/materialkolor/dynamiccolor/DynamicColor;

    .line 53
    iput-wide p3, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->delta:D

    .line 54
    iput-object p5, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->polarity:Lcom/materialkolor/dynamiccolor/TonePolarity;

    .line 55
    iput-boolean p6, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->stayTogether:Z

    .line 56
    iput-object p7, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->deltaConstraint:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/materialkolor/dynamiccolor/DynamicColor;Lcom/materialkolor/dynamiccolor/DynamicColor;DLcom/materialkolor/dynamiccolor/TonePolarity;ZLcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    and-int/lit8 v0, p8, 0x10

    if-eqz v0, :cond_0

    const/4 p6, 0x1

    :cond_0
    move v6, p6

    and-int/lit8 p6, p8, 0x20

    if-eqz p6, :cond_1

    .line 56
    sget-object p6, Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;->EXACT:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

    move-object v7, p6

    goto :goto_0

    :cond_1
    move-object v7, p7

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-wide v3, p3

    move-object v5, p5

    .line 50
    invoke-direct/range {v0 .. v7}, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;-><init>(Lcom/materialkolor/dynamiccolor/DynamicColor;Lcom/materialkolor/dynamiccolor/DynamicColor;DLcom/materialkolor/dynamiccolor/TonePolarity;ZLcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleA:Lcom/materialkolor/dynamiccolor/DynamicColor;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleA:Lcom/materialkolor/dynamiccolor/DynamicColor;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleB:Lcom/materialkolor/dynamiccolor/DynamicColor;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleB:Lcom/materialkolor/dynamiccolor/DynamicColor;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->delta:D

    iget-wide v5, p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->delta:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->polarity:Lcom/materialkolor/dynamiccolor/TonePolarity;

    iget-object v3, p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->polarity:Lcom/materialkolor/dynamiccolor/TonePolarity;

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-boolean v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->stayTogether:Z

    iget-boolean v3, p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->stayTogether:Z

    if-eq v1, v3, :cond_6

    return v2

    :cond_6
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->deltaConstraint:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

    iget-object p1, p1, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->deltaConstraint:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

    if-eq p0, p1, :cond_7

    return v2

    :cond_7
    return v0
.end method

.method public final getDelta()D
    .locals 2

    .line 53
    iget-wide v0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->delta:D

    return-wide v0
.end method

.method public final getDeltaConstraint()Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;
    .locals 0

    .line 56
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->deltaConstraint:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

    return-object p0
.end method

.method public final getPolarity()Lcom/materialkolor/dynamiccolor/TonePolarity;
    .locals 0

    .line 54
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->polarity:Lcom/materialkolor/dynamiccolor/TonePolarity;

    return-object p0
.end method

.method public final getRoleA()Lcom/materialkolor/dynamiccolor/DynamicColor;
    .locals 0

    .line 51
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleA:Lcom/materialkolor/dynamiccolor/DynamicColor;

    return-object p0
.end method

.method public final getRoleB()Lcom/materialkolor/dynamiccolor/DynamicColor;
    .locals 0

    .line 52
    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleB:Lcom/materialkolor/dynamiccolor/DynamicColor;

    return-object p0
.end method

.method public final getStayTogether()Z
    .locals 0

    .line 55
    iget-boolean p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->stayTogether:Z

    return p0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleA:Lcom/materialkolor/dynamiccolor/DynamicColor;

    invoke-virtual {v0}, Lcom/materialkolor/dynamiccolor/DynamicColor;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleB:Lcom/materialkolor/dynamiccolor/DynamicColor;

    invoke-virtual {v1}, Lcom/materialkolor/dynamiccolor/DynamicColor;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->delta:D

    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->polarity:Lcom/materialkolor/dynamiccolor/TonePolarity;

    invoke-virtual {v1}, Lcom/materialkolor/dynamiccolor/TonePolarity;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->stayTogether:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->deltaConstraint:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

    invoke-virtual {p0}, Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;->hashCode()I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    iget-object v0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleA:Lcom/materialkolor/dynamiccolor/DynamicColor;

    iget-object v1, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->roleB:Lcom/materialkolor/dynamiccolor/DynamicColor;

    iget-wide v2, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->delta:D

    iget-object v4, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->polarity:Lcom/materialkolor/dynamiccolor/TonePolarity;

    iget-boolean v5, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->stayTogether:Z

    iget-object p0, p0, Lcom/materialkolor/dynamiccolor/ToneDeltaPair;->deltaConstraint:Lcom/materialkolor/dynamiccolor/ToneDeltaPair$DeltaConstraint;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "ToneDeltaPair(roleA="

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v6, ", roleB="

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", delta="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", polarity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", stayTogether="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", deltaConstraint="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
