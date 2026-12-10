.class public final Lcom/materialkolor/palettes/CorePalette$Companion;
.super Ljava/lang/Object;
.source "CorePalette.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/materialkolor/palettes/CorePalette;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0008\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/materialkolor/palettes/CorePalette$Companion;",
        "",
        "<init>",
        "()V",
        "of",
        "Lcom/materialkolor/palettes/CorePalette;",
        "argb",
        "",
        "contentOf",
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

    .line 61
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/materialkolor/palettes/CorePalette$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final contentOf(I)Lcom/materialkolor/palettes/CorePalette;
    .locals 2

    .line 74
    new-instance p0, Lcom/materialkolor/palettes/CorePalette;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Lcom/materialkolor/palettes/CorePalette;-><init>(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object p0
.end method

.method public final of(I)Lcom/materialkolor/palettes/CorePalette;
    .locals 2

    .line 67
    new-instance p0, Lcom/materialkolor/palettes/CorePalette;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, Lcom/materialkolor/palettes/CorePalette;-><init>(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object p0
.end method
