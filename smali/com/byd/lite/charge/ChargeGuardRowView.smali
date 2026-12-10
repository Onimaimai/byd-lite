.class public final Lcom/byd/lite/charge/ChargeGuardRowView;
.super Landroid/widget/LinearLayout;
.source "ChargeGuardEntry.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/charge/ChargeGuardRowView$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0010\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0008\u0010\u000c\u001a\u00020\tH\u0014J\u0006\u0010\r\u001a\u00020\tJ\u0008\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000"
    }
    d2 = {
        "Lcom/byd/lite/charge/ChargeGuardRowView;",
        "Landroid/widget/LinearLayout;",
        "context",
        "Landroid/content/Context;",
        "<init>",
        "(Landroid/content/Context;)V",
        "summary",
        "Landroid/widget/TextView;",
        "onWindowVisibilityChanged",
        "",
        "visibility",
        "",
        "onAttachedToWindow",
        "refresh",
        "dark",
        "",
        "argb",
        "v",
        "",
        "dp",
        "",
        "rounded",
        "Landroid/graphics/drawable/GradientDrawable;",
        "fill",
        "openSettings",
        "ctx",
        "Companion"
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
.field public static final $stable:I

.field public static final Companion:Lcom/byd/lite/charge/ChargeGuardRowView$Companion;

.field private static final PREF:Ljava/lang/String; = "byd_lite_charge_guard"


# instance fields
.field private final summary:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/byd/lite/charge/ChargeGuardRowView$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/byd/lite/charge/ChargeGuardRowView$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/byd/lite/charge/ChargeGuardRowView;->Companion:Lcom/byd/lite/charge/ChargeGuardRowView$Companion;

    const/16 v0, 0x8

    sput v0, Lcom/byd/lite/charge/ChargeGuardRowView;->$stable:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 8

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Lcom/byd/lite/charge/ChargeGuardRowView;->setOrientation(I)V

    const/16 v1, 0x10

    .line 37
    invoke-virtual {p0, v1}, Lcom/byd/lite/charge/ChargeGuardRowView;->setGravity(I)V

    const/high16 v2, 0x41800000    # 16.0f

    .line 38
    invoke-direct {p0, v2}, Lcom/byd/lite/charge/ChargeGuardRowView;->dp(F)I

    move-result v3

    const/high16 v4, 0x41600000    # 14.0f

    invoke-direct {p0, v4}, Lcom/byd/lite/charge/ChargeGuardRowView;->dp(F)I

    move-result v5

    invoke-direct {p0, v2}, Lcom/byd/lite/charge/ChargeGuardRowView;->dp(F)I

    move-result v6

    invoke-direct {p0, v4}, Lcom/byd/lite/charge/ChargeGuardRowView;->dp(F)I

    move-result v4

    invoke-virtual {p0, v3, v5, v6, v4}, Lcom/byd/lite/charge/ChargeGuardRowView;->setPadding(IIII)V

    .line 39
    new-instance v3, Landroid/graphics/drawable/RippleDrawable;

    .line 40
    invoke-direct {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->dark()Z

    move-result v4

    if-eqz v4, :cond_0

    const-wide/32 v4, 0x33ffffff

    goto :goto_0

    :cond_0
    const-wide/32 v4, 0x1a000000

    :goto_0
    invoke-direct {p0, v4, v5}, Lcom/byd/lite/charge/ChargeGuardRowView;->argb(J)I

    move-result v4

    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v4

    .line 41
    invoke-direct {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->dark()Z

    move-result v5

    if-eqz v5, :cond_1

    const-wide v5, 0xff1c1c1eL

    goto :goto_1

    :cond_1
    const-wide v5, 0xffffffffL

    :goto_1
    invoke-direct {p0, v5, v6}, Lcom/byd/lite/charge/ChargeGuardRowView;->argb(J)I

    move-result v5

    invoke-direct {p0, v5}, Lcom/byd/lite/charge/ChargeGuardRowView;->rounded(I)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v5

    check-cast v5, Landroid/graphics/drawable/Drawable;

    const/4 v6, 0x0

    .line 39
    invoke-direct {v3, v4, v5, v6}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    check-cast v3, Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0, v3}, Lcom/byd/lite/charge/ChargeGuardRowView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    const/4 v3, 0x1

    .line 44
    invoke-virtual {p0, v3}, Lcom/byd/lite/charge/ChargeGuardRowView;->setClickable(Z)V

    .line 45
    invoke-virtual {p0, v3}, Lcom/byd/lite/charge/ChargeGuardRowView;->setFocusable(Z)V

    .line 47
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 48
    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 49
    new-instance v3, Landroid/widget/TextView;

    invoke-direct {v3, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 50
    const-string v5, "\u5145\u7535\u5b88\u62a4"

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v3, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v5, 0x2

    .line 51
    invoke-virtual {v3, v5, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 52
    invoke-direct {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->dark()Z

    move-result v2

    if-eqz v2, :cond_2

    const-wide v6, 0xfff2f2f7L

    goto :goto_2

    :cond_2
    const-wide v6, 0xff1a1a1aL

    :goto_2
    invoke-direct {p0, v6, v7}, Lcom/byd/lite/charge/ChargeGuardRowView;->argb(J)I

    move-result v2

    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 53
    check-cast v3, Landroid/view/View;

    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 54
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/byd/lite/charge/ChargeGuardRowView;->summary:Landroid/widget/TextView;

    const/high16 v3, 0x41500000    # 13.0f

    .line 55
    invoke-virtual {v2, v5, v3}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 56
    invoke-direct {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->dark()Z

    move-result v3

    if-eqz v3, :cond_3

    const-wide v6, 0xff8e8e93L

    goto :goto_3

    :cond_3
    const-wide v6, 0xff8a8a8eL

    :goto_3
    invoke-direct {p0, v6, v7}, Lcom/byd/lite/charge/ChargeGuardRowView;->argb(J)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 57
    check-cast v2, Landroid/view/View;

    invoke-virtual {v4, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 58
    check-cast v4, Landroid/view/View;

    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v2, v0, v3, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    check-cast v2, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p0, v4, v2}, Lcom/byd/lite/charge/ChargeGuardRowView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 60
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 61
    const-string v2, "\u203a"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v2, 0x41b00000    # 22.0f

    .line 62
    invoke-virtual {v0, v5, v2}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 63
    invoke-direct {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->dark()Z

    move-result v2

    if-eqz v2, :cond_4

    const-wide v2, 0xff636366L

    goto :goto_4

    :cond_4
    const-wide v2, 0xffc7c7ccL

    :goto_4
    invoke-direct {p0, v2, v3}, Lcom/byd/lite/charge/ChargeGuardRowView;->argb(J)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 64
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 65
    check-cast v0, Landroid/view/View;

    invoke-virtual {p0, v0}, Lcom/byd/lite/charge/ChargeGuardRowView;->addView(Landroid/view/View;)V

    .line 67
    new-instance v0, Lcom/byd/lite/charge/ChargeGuardRowView$0;

    invoke-direct {v0, p0, p1}, Lcom/byd/lite/charge/ChargeGuardRowView$0;-><init>(Lcom/byd/lite/charge/ChargeGuardRowView;Landroid/content/Context;)V

    invoke-virtual {p0, v0}, Lcom/byd/lite/charge/ChargeGuardRowView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 68
    invoke-virtual {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->refresh()V

    return-void
.end method

.method static final _init_$lambda$0(Lcom/byd/lite/charge/ChargeGuardRowView;Landroid/content/Context;Landroid/view/View;)V
    .locals 0

    .line 67
    invoke-direct {p0, p1}, Lcom/byd/lite/charge/ChargeGuardRowView;->openSettings(Landroid/content/Context;)V

    return-void
.end method

.method private final argb(J)I
    .locals 0

    long-to-int p0, p1

    return p0
.end method

.method private final dark()Z
    .locals 1

    .line 86
    invoke-virtual {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 p0, p0, 0x30

    const/16 v0, 0x20

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private final dp(F)I
    .locals 0

    .line 91
    invoke-virtual {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    const/high16 p0, 0x3f000000    # 0.5f

    add-float/2addr p1, p0

    float-to-int p0, p1

    return p0
.end method

.method private final openSettings(Landroid/content/Context;)V
    .locals 1

    .line 101
    new-instance p0, Landroid/content/Intent;

    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    const-string v0, "com.byd.lite.charge.ChargeGuardSettingsActivity"

    invoke-virtual {p0, p1, v0}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    const-string v0, "setClassName(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    instance-of v0, p1, Landroid/app/Activity;

    if-nez v0, :cond_0

    const/high16 v0, 0x10000000

    invoke-virtual {p0, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 103
    :cond_0
    invoke-virtual {p1, p0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private final rounded(I)Landroid/graphics/drawable/GradientDrawable;
    .locals 2

    .line 94
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const/4 v1, 0x0

    .line 95
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    const/high16 v1, 0x41900000    # 18.0f

    .line 96
    invoke-direct {p0, v1}, Lcom/byd/lite/charge/ChargeGuardRowView;->dp(F)I

    move-result p0

    int-to-float p0, p0

    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 97
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    return-object v0
.end method


# virtual methods
.method protected onAttachedToWindow()V
    .locals 0

    .line 77
    invoke-super {p0}, Landroid/widget/LinearLayout;->onAttachedToWindow()V

    .line 78
    invoke-virtual {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->refresh()V

    return-void
.end method

.method protected onWindowVisibilityChanged(I)V
    .locals 0

    .line 72
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onWindowVisibilityChanged(I)V

    if-nez p1, :cond_0

    .line 73
    invoke-virtual {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->refresh()V

    :cond_0
    return-void
.end method

.method public final refresh()V
    .locals 3

    .line 82
    iget-object v0, p0, Lcom/byd/lite/charge/ChargeGuardRowView;->summary:Landroid/widget/TextView;

    sget-object v1, Lcom/byd/lite/charge/ChargeGuardRowView;->Companion:Lcom/byd/lite/charge/ChargeGuardRowView$Companion;

    invoke-virtual {p0}, Lcom/byd/lite/charge/ChargeGuardRowView;->getContext()Landroid/content/Context;

    move-result-object p0

    const-string v2, "getContext(...)"

    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Lcom/byd/lite/charge/ChargeGuardRowView$Companion;->describe(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    check-cast p0, Ljava/lang/CharSequence;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
