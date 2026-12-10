.class public final Lcom/materialkolor/quantize/QuantizerCelebi;
.super Ljava/lang/Object;
.source "QuantizerCelebi.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\"\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0006\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/materialkolor/quantize/QuantizerCelebi;",
        "",
        "<init>",
        "()V",
        "quantize",
        "",
        "",
        "pixels",
        "",
        "maxColors",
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
.field public static final INSTANCE:Lcom/materialkolor/quantize/QuantizerCelebi;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/materialkolor/quantize/QuantizerCelebi;

    invoke-direct {v0}, Lcom/materialkolor/quantize/QuantizerCelebi;-><init>()V

    sput-object v0, Lcom/materialkolor/quantize/QuantizerCelebi;->INSTANCE:Lcom/materialkolor/quantize/QuantizerCelebi;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final quantize([II)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const-string p0, "pixels"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    new-instance p0, Lcom/materialkolor/quantize/QuantizerWu;

    invoke-direct {p0}, Lcom/materialkolor/quantize/QuantizerWu;-><init>()V

    .line 44
    invoke-virtual {p0, p1, p2}, Lcom/materialkolor/quantize/QuantizerWu;->quantize-2cFl40w([II)Ljava/util/Map;

    move-result-object p0

    .line 45
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p0

    .line 47
    invoke-interface {p0}, Ljava/util/Set;->size()I

    move-result v0

    new-array v0, v0, [I

    .line 48
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    add-int/lit8 v3, v1, 0x1

    .line 49
    aput v2, v0, v1

    move v1, v3

    goto :goto_0

    .line 51
    :cond_0
    sget-object p0, Lcom/materialkolor/quantize/QuantizerWsmeans;->INSTANCE:Lcom/materialkolor/quantize/QuantizerWsmeans;

    invoke-virtual {p0, p1, v0, p2}, Lcom/materialkolor/quantize/QuantizerWsmeans;->quantize([I[II)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method
