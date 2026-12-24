.class public final synthetic Lcom/byd/lite/trip/TripCloud$0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic f$0:Landroid/widget/EditText;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;)V
    .registers 2

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/trip/TripCloud$0;->f$0:Landroid/widget/EditText;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .registers 3

    .line 0
    iget-object p0, p0, Lcom/byd/lite/trip/TripCloud$0;->f$0:Landroid/widget/EditText;

    invoke-static {p0, p1, p2}, Lcom/byd/lite/trip/TripCloud;->loginDialog$lambda$3(Landroid/widget/EditText;Landroid/content/DialogInterface;I)V

    return-void
.end method
