.class final Lcom/byd/lite/data/cloud/Wbsk$Key;
.super Ljava/lang/Object;
.source "Wbsk.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/byd/lite/data/cloud/Wbsk;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Key"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0015\n\u0002\u0010\u000e\n\u0000\u0008\u0082\u0008\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u00072\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0010R\u0011\u0010\u0008\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0012\u0010\u000f\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/byd/lite/data/cloud/Wbsk$Key;",
        "",
        "keyData",
        "",
        "numRounds",
        "",
        "isDecrypt",
        "",
        "blockSize",
        "mode",
        "<init>",
        "([BIZII)V",
        "getKeyData",
        "()[B",
        "getNumRounds",
        "()I",
        "()Z",
        "getBlockSize",
        "getMode",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "equals",
        "other",
        "hashCode",
        "toString",
        "",
        "app"
    }
    k = 0x1
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final blockSize:I

.field private final isDecrypt:Z

.field private final keyData:[B

.field private final mode:I

.field private final numRounds:I


# direct methods
.method public constructor <init>([BIZII)V
    .locals 1

    const-string v0, "keyData"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    .line 17
    iput p2, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    .line 18
    iput-boolean p3, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    .line 19
    iput p4, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    .line 20
    iput p5, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    return-void
.end method

.method public static synthetic copy$default(Lcom/byd/lite/data/cloud/Wbsk$Key;[BIZIIILjava/lang/Object;)Lcom/byd/lite/data/cloud/Wbsk$Key;
    .locals 0

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-object p1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget p2, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    iget-boolean p3, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    iget p4, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    iget p5, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    :cond_4
    move p6, p4

    move p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move-object p3, p1

    invoke-virtual/range {p2 .. p7}, Lcom/byd/lite/data/cloud/Wbsk$Key;->copy([BIZII)Lcom/byd/lite/data/cloud/Wbsk$Key;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()[B
    .locals 0

    iget-object p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    return-object p0
.end method

.method public final component2()I
    .locals 0

    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    return p0
.end method

.method public final component3()Z
    .locals 0

    iget-boolean p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    return p0
.end method

.method public final component4()I
    .locals 0

    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    return p0
.end method

.method public final component5()I
    .locals 0

    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    return p0
.end method

.method public final copy([BIZII)Lcom/byd/lite/data/cloud/Wbsk$Key;
    .locals 6

    const-string p0, "keyData"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/byd/lite/data/cloud/Wbsk$Key;

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/byd/lite/data/cloud/Wbsk$Key;-><init>([BIZII)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/byd/lite/data/cloud/Wbsk$Key;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/byd/lite/data/cloud/Wbsk$Key;

    iget-object v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    iget-object v3, p1, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    iget v3, p1, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    iget-boolean v3, p1, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    iget v3, p1, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    iget p1, p1, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    if-eq p0, p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getBlockSize()I
    .locals 0

    .line 19
    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    return p0
.end method

.method public final getKeyData()[B
    .locals 0

    .line 16
    iget-object p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    return-object p0
.end method

.method public final getMode()I
    .locals 0

    .line 20
    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    return p0
.end method

.method public final getNumRounds()I
    .locals 0

    .line 17
    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    return p0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public final isDecrypt()Z
    .locals 0

    .line 18
    iget-boolean p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->keyData:[B

    invoke-static {v0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    move-result-object v0

    iget v1, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->numRounds:I

    iget-boolean v2, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->isDecrypt:Z

    iget v3, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->blockSize:I

    iget p0, p0, Lcom/byd/lite/data/cloud/Wbsk$Key;->mode:I

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Key(keyData="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, ", numRounds="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", isDecrypt="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", blockSize="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", mode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
