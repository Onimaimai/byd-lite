.class public final Lcom/byd/lite/charge/ChargeGuardRowView;
.super Ljava/lang/Object;
.source "ChargeGuardEntry.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0008J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000"
    }
    d2 = {
        "Lcom/byd/lite/charge/ChargeGuardRowView;",
        "",
        "<init>",
        "()V",
        "PREF",
        "",
        "describe",
        "ctx",
        "Landroid/content/Context;",
        "hhmm",
        "min",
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
.field public static final $stable:I = 0x0

.field public static final INSTANCE:Lcom/byd/lite/charge/ChargeGuardRowView;

.field private static final PREF:Ljava/lang/String; = "byd_lite_charge_guard"


# direct methods
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/byd/lite/charge/ChargeGuardRowView;

    invoke-direct {v0}, Lcom/byd/lite/charge/ChargeGuardRowView;-><init>()V

    sput-object v0, Lcom/byd/lite/charge/ChargeGuardRowView;->INSTANCE:Lcom/byd/lite/charge/ChargeGuardRowView;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 80
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final hhmm(I)Ljava/lang/String;
    .registers 2

    .line 94
    rem-int/lit16 p1, p1, 0x5a0

    add-int/lit16 p1, p1, 0x5a0

    rem-int/lit16 p1, p1, 0x5a0

    .line 95
    sget-object p0, Lkotlin/jvm/internal/StringCompanionObject;->INSTANCE:Lkotlin/jvm/internal/StringCompanionObject;

    div-int/lit8 p0, p1, 0x3c

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    rem-int/lit8 p1, p1, 0x3c

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    const/4 p1, 0x2

    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    const-string p1, "%02d:%02d"

    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "format(...)"

    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method


# virtual methods
.method public final describe(Landroid/content/Context;)Ljava/lang/String;
    .registers 5

    const-string v0, "ctx"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    const-string v0, "byd_lite_charge_guard"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 85
    const-string v0, "enabled"

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_17

    const-string p0, "\u672a\u542f\u7528 \u00b7 \u7535\u91cf\u957f\u65f6\u95f4\u4e0d\u6da8\u65f6\u54cd\u94c3\u63d0\u9192"

    return-object p0

    .line 86
    :cond_17
    const-string v0, "window_enabled"

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_22

    const-string p0, "\u5df2\u542f\u7528 \u00b7 \u5168\u5929\u5b88\u62a4"

    return-object p0

    .line 87
    :cond_22
    const-string v0, "window_start"

    const/16 v1, 0x528

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    .line 88
    const-string v1, "window_end"

    const/16 v2, 0x1a4

    invoke-interface {p1, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p1

    if-le v0, p1, :cond_37

    .line 89
    const-string v1, "\uff08\u8de8\u5929\uff09"

    goto :goto_39

    :cond_37
    const-string v1, ""

    .line 90
    :goto_39
    invoke-direct {p0, v0}, Lcom/byd/lite/charge/ChargeGuardRowView;->hhmm(I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1}, Lcom/byd/lite/charge/ChargeGuardRowView;->hhmm(I)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "\u5df2\u542f\u7528 \u00b7 \u6bcf\u5929 "

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\u2013"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
