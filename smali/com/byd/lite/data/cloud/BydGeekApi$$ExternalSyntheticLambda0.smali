.class public final synthetic Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic f$0:Lcom/byd/lite/data/cloud/BydGeekApi;

.field public final synthetic f$1:Ljava/util/Map;


# direct methods
.method public synthetic constructor <init>(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/util/Map;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda0;->f$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iput-object p2, p0, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda0;->f$1:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 0
    iget-object v0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda0;->f$0:Lcom/byd/lite/data/cloud/BydGeekApi;

    iget-object p0, p0, Lcom/byd/lite/data/cloud/BydGeekApi$$ExternalSyntheticLambda0;->f$1:Ljava/util/Map;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p0, p1}, Lcom/byd/lite/data/cloud/BydGeekApi;->signString$lambda$0(Lcom/byd/lite/data/cloud/BydGeekApi;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method
