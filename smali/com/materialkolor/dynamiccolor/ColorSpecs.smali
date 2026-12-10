.class public final Lcom/materialkolor/dynamiccolor/ColorSpecs;
.super Ljava/lang/Object;
.source "ColorSpecs.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/ColorSpecs;",
        "",
        "<init>",
        "()V",
        "SPEC_2021",
        "Lcom/materialkolor/dynamiccolor/ColorSpec;",
        "SPEC_2025",
        "get",
        "specVersion",
        "Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;",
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
.field public static final INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

.field private static final SPEC_2021:Lcom/materialkolor/dynamiccolor/ColorSpec;

.field private static final SPEC_2025:Lcom/materialkolor/dynamiccolor/ColorSpec;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/dynamiccolor/ColorSpecs;

    invoke-direct {v0}, Lcom/materialkolor/dynamiccolor/ColorSpecs;-><init>()V

    sput-object v0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->INSTANCE:Lcom/materialkolor/dynamiccolor/ColorSpecs;

    .line 22
    new-instance v0, Lcom/materialkolor/dynamiccolor/ColorSpec2021;

    invoke-direct {v0}, Lcom/materialkolor/dynamiccolor/ColorSpec2021;-><init>()V

    check-cast v0, Lcom/materialkolor/dynamiccolor/ColorSpec;

    sput-object v0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->SPEC_2021:Lcom/materialkolor/dynamiccolor/ColorSpec;

    .line 23
    new-instance v0, Lcom/materialkolor/dynamiccolor/ColorSpec2025;

    invoke-direct {v0}, Lcom/materialkolor/dynamiccolor/ColorSpec2025;-><init>()V

    check-cast v0, Lcom/materialkolor/dynamiccolor/ColorSpec;

    sput-object v0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->SPEC_2025:Lcom/materialkolor/dynamiccolor/ColorSpec;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get(Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;)Lcom/materialkolor/dynamiccolor/ColorSpec;
    .locals 0

    .line 26
    sget-object p0, Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;->SPEC_2025:Lcom/materialkolor/dynamiccolor/ColorSpec$SpecVersion;

    if-ne p1, p0, :cond_0

    sget-object p0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->SPEC_2025:Lcom/materialkolor/dynamiccolor/ColorSpec;

    return-object p0

    :cond_0
    sget-object p0, Lcom/materialkolor/dynamiccolor/ColorSpecs;->SPEC_2021:Lcom/materialkolor/dynamiccolor/ColorSpec;

    return-object p0
.end method
