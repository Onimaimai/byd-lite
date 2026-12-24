.class public final synthetic Lcom/byd/lite/trip/TripCloud$2;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/content/DialogInterface$OnShowListener;


# instance fields
.field public final synthetic f$0:Landroid/app/AlertDialog;

.field public final synthetic f$1:Landroid/widget/EditText;

.field public final synthetic f$2:Landroid/widget/EditText;

.field public final synthetic f$3:Landroid/content/Context;

.field public final synthetic f$4:Lkotlinx/coroutines/CoroutineScope;


# direct methods
.method public synthetic constructor <init>(Landroid/app/AlertDialog;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V
    .registers 6

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/trip/TripCloud$2;->f$0:Landroid/app/AlertDialog;

    iput-object p2, p0, Lcom/byd/lite/trip/TripCloud$2;->f$1:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/byd/lite/trip/TripCloud$2;->f$2:Landroid/widget/EditText;

    iput-object p4, p0, Lcom/byd/lite/trip/TripCloud$2;->f$3:Landroid/content/Context;

    iput-object p5, p0, Lcom/byd/lite/trip/TripCloud$2;->f$4:Lkotlinx/coroutines/CoroutineScope;

    return-void
.end method


# virtual methods
.method public final onShow(Landroid/content/DialogInterface;)V
    .registers 8

    .line 0
    iget-object v0, p0, Lcom/byd/lite/trip/TripCloud$2;->f$0:Landroid/app/AlertDialog;

    iget-object v1, p0, Lcom/byd/lite/trip/TripCloud$2;->f$1:Landroid/widget/EditText;

    iget-object v2, p0, Lcom/byd/lite/trip/TripCloud$2;->f$2:Landroid/widget/EditText;

    iget-object v3, p0, Lcom/byd/lite/trip/TripCloud$2;->f$3:Landroid/content/Context;

    iget-object v4, p0, Lcom/byd/lite/trip/TripCloud$2;->f$4:Lkotlinx/coroutines/CoroutineScope;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/byd/lite/trip/TripCloud;->loginDialog$lambda$6(Landroid/app/AlertDialog;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Landroid/content/DialogInterface;)V

    return-void
.end method
