.class public final Lcom/materialkolor/scheme/SchemeFidelity;
.super Lcom/materialkolor/scheme/DynamicScheme;
.source "SchemeFidelity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/materialkolor/scheme/SchemeFidelity;",
        "Lcom/materialkolor/scheme/DynamicScheme;",
        "sourceColorHct",
        "Lcom/materialkolor/hct/Hct;",
        "isDark",
        "",
        "contrastLevel",
        "",
        "specVersion",
        "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;",
        "platform",
        "Lcom/materialkolor/scheme/DynamicScheme$Platform;",
        "<init>",
        "(Lcom/materialkolor/hct/Hct;ZDLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;)V",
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
.method public constructor <init>(Lcom/materialkolor/hct/Hct;ZDLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;)V
    .locals 16

    move-object/from16 v7, p5

    const-string v0, "sourceColorHct"

    move-object/from16 v10, p1

    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "specVersion"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platform"

    move-object/from16 v12, p6

    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    sget-object v2, Lcom/materialkolor/scheme/Variant;->FIDELITY:Lcom/materialkolor/scheme/Variant;

    .line 45
    sget-object v0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    .line 46
    invoke-virtual {v0, v7}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v8

    .line 48
    sget-object v9, Lcom/materialkolor/scheme/Variant;->FIDELITY:Lcom/materialkolor/scheme/Variant;

    move/from16 v11, p2

    move-wide/from16 v13, p3

    .line 47
    invoke-interface/range {v8 .. v14}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getPrimaryPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v0

    .line 54
    sget-object v1, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    .line 55
    invoke-virtual {v1, v7}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v8

    .line 57
    sget-object v9, Lcom/materialkolor/scheme/Variant;->FIDELITY:Lcom/materialkolor/scheme/Variant;

    .line 56
    invoke-interface/range {v8 .. v14}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getSecondaryPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v1

    .line 63
    sget-object v3, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    .line 64
    invoke-virtual {v3, v7}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v8

    .line 66
    sget-object v9, Lcom/materialkolor/scheme/Variant;->FIDELITY:Lcom/materialkolor/scheme/Variant;

    .line 65
    invoke-interface/range {v8 .. v14}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getTertiaryPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v3

    .line 72
    sget-object v4, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    .line 73
    invoke-virtual {v4, v7}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v8

    .line 75
    sget-object v9, Lcom/materialkolor/scheme/Variant;->FIDELITY:Lcom/materialkolor/scheme/Variant;

    .line 74
    invoke-interface/range {v8 .. v14}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getNeutralPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v4

    .line 81
    sget-object v5, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    .line 82
    invoke-virtual {v5, v7}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v8

    .line 84
    sget-object v9, Lcom/materialkolor/scheme/Variant;->FIDELITY:Lcom/materialkolor/scheme/Variant;

    .line 83
    invoke-interface/range {v8 .. v14}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getNeutralVariantPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v5

    .line 90
    sget-object v6, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    .line 91
    invoke-virtual {v6, v7}, Lcom/materialkolor/dynamiccolor/ColorSpecs;->get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;

    move-result-object v8

    .line 93
    sget-object v9, Lcom/materialkolor/scheme/Variant;->FIDELITY:Lcom/materialkolor/scheme/Variant;

    .line 92
    invoke-interface/range {v8 .. v14}, Lcom/materialkolor/dynamiccolor/ColorSpec;->getErrorPalette(Lcom/materialkolor/scheme/Variant;Lcom/materialkolor/hct/Hct;ZLcom/materialkolor/scheme/DynamicScheme$Platform;D)Lcom/materialkolor/palettes/TonalPalette;

    move-result-object v6

    move-object v8, v0

    move-object v9, v1

    move-object v1, v10

    move-object/from16 v0, p0

    move-object v10, v3

    move v3, v11

    move-object v11, v4

    move-object v15, v12

    move-object v12, v5

    move-wide v4, v13

    move-object v13, v6

    move-object v6, v15

    .line 32
    invoke-direct/range {v0 .. v13}, Lcom/materialkolor/scheme/DynamicScheme;-><init>(Lcom/materialkolor/hct/Hct;Lcom/materialkolor/scheme/Variant;ZDLcom/materialkolor/scheme/DynamicScheme$Platform;Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;Lcom/materialkolor/palettes/TonalPalette;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/materialkolor/hct/Hct;ZDLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_0

    .line 36
    sget-object p5, Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;->Companion:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion$Companion;

    invoke-virtual {p5}, Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion$Companion;->getDefault()Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    move-result-object p5

    :cond_0
    move-object v5, p5

    and-int/lit8 p5, p7, 0x10

    if-eqz p5, :cond_1

    .line 37
    sget-object p5, Lcom/materialkolor/scheme/DynamicScheme$Platform;->Companion:Lcom/materialkolor/scheme/DynamicScheme$Platform$Companion;

    invoke-virtual {p5}, Lcom/materialkolor/scheme/DynamicScheme$Platform$Companion;->getDefault()Lcom/materialkolor/scheme/DynamicScheme$Platform;

    move-result-object p6

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-wide v3, p3

    move-object v6, p6

    .line 32
    invoke-direct/range {v0 .. v6}, Lcom/materialkolor/scheme/SchemeFidelity;-><init>(Lcom/materialkolor/hct/Hct;ZDLcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;Lcom/materialkolor/scheme/DynamicScheme$Platform;)V

    return-void
.end method
