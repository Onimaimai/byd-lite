.class public final Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;
.super Ljava/lang/Object;
.source "DynamicColor.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/dynamiccolor/DynamicColor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$Builder;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\tJ>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\rJ,\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\t2\u0018\u0008\u0002\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\t\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;",
        "",
        "<init>",
        "()V",
        "fromPalette",
        "Lcom/materialkolor/dynamiccolor/DynamicColor;",
        "name",
        "",
        "palette",
        "Lkotlin/Function1;",
        "Lcom/materialkolor/scheme/DynamicScheme;",
        "Lcom/materialkolor/palettes/TonalPalette;",
        "tone",
        "",
        "isBackground",
        "",
        "fromArgb",
        "argb",
        "",
        "foregroundTone",
        "bgTone",
        "ratio",
        "enableLightForeground",
        "tonePrefersLightForeground",
        "toneAllowsLightForeground",
        "getInitialToneFromBackground",
        "background",
        "Builder",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 150
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;-><init>()V

    return-void
.end method

.method static final fromArgb$lambda$0(Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/scheme/DynamicScheme;)Lcom/materialkolor/palettes/TonalPalette;
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method static final fromArgb$lambda$1(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/DynamicScheme;)D
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 242
    invoke-virtual {p0}, Lcom/materialkolor/hct/Hct;->getTone()D

    move-result-wide p0

    return-wide p0
.end method

.method public static synthetic getInitialToneFromBackground$default(Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlin/jvm/functions/Function1;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 306
    :cond_0
    invoke-virtual {p0, p1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;->getInitialToneFromBackground(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;

    move-result-object p0

    return-object p0
.end method

.method static final getInitialToneFromBackground$lambda$0(Lcom/materialkolor/scheme/DynamicScheme;)D
    .locals 2

    const-string v0, "scheme"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide/high16 v0, 0x4049000000000000L    # 50.0

    return-wide v0
.end method

.method static final getInitialToneFromBackground$lambda$1(Lkotlin/jvm/functions/Function1;Lcom/materialkolor/scheme/DynamicScheme;)D
    .locals 2

    const-wide/high16 v0, 0x4049000000000000L    # 50.0

    if-nez p1, :cond_0

    return-wide v0

    .line 313
    :cond_0
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/materialkolor/dynamiccolor/DynamicColor;

    if-eqz p0, :cond_1

    invoke-virtual {p0, p1}, Lcom/materialkolor/dynamiccolor/DynamicColor;->getTone(Lcom/materialkolor/scheme/DynamicScheme;)D

    move-result-wide p0

    return-wide p0

    :cond_1
    return-wide v0
.end method


# virtual methods
.method public final enableLightForeground(D)D
    .locals 1

    .line 285
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;->tonePrefersLightForeground(D)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;->toneAllowsLightForeground(D)Z

    move-result p0

    if-nez p0, :cond_0

    const-wide p0, 0x4048800000000000L    # 49.0

    return-wide p0

    :cond_0
    return-wide p1
.end method

.method public final foregroundTone(DD)D
    .locals 10

    .line 253
    sget-object v0, Lcom/materialkolor/contrast/Contrast;->INSTANCE:Lcom/materialkolor/contrast/Contrast;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/materialkolor/contrast/Contrast;->lighterUnsafe(DD)D

    move-result-wide v0

    .line 254
    sget-object v2, Lcom/materialkolor/contrast/Contrast;->INSTANCE:Lcom/materialkolor/contrast/Contrast;

    invoke-virtual {v2, p1, p2, p3, p4}, Lcom/materialkolor/contrast/Contrast;->darkerUnsafe(DD)D

    move-result-wide v2

    .line 255
    sget-object v4, Lcom/materialkolor/contrast/Contrast;->INSTANCE:Lcom/materialkolor/contrast/Contrast;

    invoke-virtual {v4, v0, v1, p1, p2}, Lcom/materialkolor/contrast/Contrast;->ratioOfTones(DD)D

    move-result-wide v4

    .line 256
    sget-object v6, Lcom/materialkolor/contrast/Contrast;->INSTANCE:Lcom/materialkolor/contrast/Contrast;

    invoke-virtual {v6, v2, v3, p1, p2}, Lcom/materialkolor/contrast/Contrast;->ratioOfTones(DD)D

    move-result-wide v6

    .line 257
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;->tonePrefersLightForeground(D)Z

    move-result p0

    if-eqz p0, :cond_1

    sub-double p0, v4, v6

    .line 267
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    move-result-wide p0

    const-wide v8, 0x3fb999999999999aL    # 0.1

    cmpg-double p0, p0, v8

    if-gez p0, :cond_0

    cmpg-double p0, v4, p3

    if-gez p0, :cond_0

    cmpg-double p0, v6, p3

    if-gez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    cmpl-double p1, v4, p3

    if-gez p1, :cond_2

    cmpl-double p1, v4, v6

    if-gez p1, :cond_2

    if-eqz p0, :cond_3

    goto :goto_1

    :cond_1
    cmpl-double p0, v6, p3

    if-gez p0, :cond_3

    cmpl-double p0, v6, v4

    if-ltz p0, :cond_2

    goto :goto_2

    :cond_2
    :goto_1
    return-wide v0

    :cond_3
    :goto_2
    return-wide v2
.end method

.method public final fromArgb(Ljava/lang/String;I)Lcom/materialkolor/dynamiccolor/DynamicColor;
    .locals 2

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 240
    sget-object v0, Lcom/materialkolor/hct/Hct;->Companion:Lcom/materialkolor/hct/Hct$Companion;

    invoke-virtual {v0, p2}, Lcom/materialkolor/hct/Hct$Companion;->fromInt(I)Lcom/materialkolor/hct/Hct;

    move-result-object v0

    .line 241
    sget-object v1, Lcom/materialkolor/palettes/TonalPalette;->Companion:Lcom/materialkolor/palettes/TonalPalette$Companion;

    invoke-virtual {v1, p2}, Lcom/materialkolor/palettes/TonalPalette$Companion;->fromInt(I)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object p2

    .line 242
    new-instance v1, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda0;

    invoke-direct {v1, p2}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda0;-><init>(Lcom/materialkolor/palettes/TonalPalette;)V

    new-instance p2, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda1;

    invoke-direct {p2, v0}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda1;-><init>(Lcom/materialkolor/hct/Hct;)V

    invoke-virtual {p0, p1, v1, p2}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion;->fromPalette(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor;

    move-result-object p0

    return-object p0
.end method

.method public final fromPalette(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/materialkolor/dynamiccolor/DynamicColor;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/palettes/TonalPalette;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;)",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;"
        }
    .end annotation

    const-string p0, "name"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "palette"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "tone"

    move-object/from16 v3, p3

    invoke-static {v3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    new-instance v0, Lcom/materialkolor/dynamiccolor/DynamicColor;

    const/16 v11, 0x210

    const/4 v12, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v12}, Lcom/materialkolor/dynamiccolor/DynamicColor;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public final fromPalette(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Lcom/materialkolor/dynamiccolor/DynamicColor;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/palettes/TonalPalette;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;Z)",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;"
        }
    .end annotation

    const-string p0, "name"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "palette"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "tone"

    move-object/from16 v3, p3

    invoke-static {v3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    new-instance v0, Lcom/materialkolor/dynamiccolor/DynamicColor;

    const/16 v11, 0x210

    const/4 v12, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v1, p1

    move-object v2, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v12}, Lcom/materialkolor/dynamiccolor/DynamicColor;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public final getInitialToneFromBackground(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Lcom/materialkolor/dynamiccolor/DynamicColor;",
            ">;)",
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/materialkolor/scheme/DynamicScheme;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    if-nez p1, :cond_0

    .line 309
    new-instance p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda2;

    invoke-direct {p0}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda2;-><init>()V

    return-object p0

    .line 312
    :cond_0
    new-instance p0, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda3;

    invoke-direct {p0, p1}, Lcom/materialkolor/dynamiccolor/DynamicColor$Companion$$ExternalSyntheticLambda3;-><init>(Lkotlin/jvm/functions/Function1;)V

    return-object p0
.end method

.method public final toneAllowsLightForeground(D)Z
    .locals 2

    .line 304
    invoke-static {p1, p2}, Ljava/lang/Math;->rint(D)D

    move-result-wide p0

    const-wide v0, 0x4048800000000000L    # 49.0

    cmpg-double p0, p0, v0

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final tonePrefersLightForeground(D)Z
    .locals 2

    .line 301
    invoke-static {p1, p2}, Ljava/lang/Math;->rint(D)D

    move-result-wide p0

    const-wide/high16 v0, 0x404e000000000000L    # 60.0

    cmpg-double p0, p0, v0

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method
