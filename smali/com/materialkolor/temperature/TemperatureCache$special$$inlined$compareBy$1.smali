.class public final Lcom/materialkolor/temperature/TemperatureCache$special$$inlined$compareBy$1;
.super Ljava/lang/Object;
.source "Comparisons.kt"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/materialkolor/temperature/TemperatureCache;->getHctsByTemp()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemperatureCache.kt\ncom/materialkolor/temperature/TemperatureCache\n*L\n1#1,328:1\n259#2:329\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x3,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/materialkolor/temperature/TemperatureCache;


# direct methods
.method public constructor <init>(Lcom/materialkolor/temperature/TemperatureCache;)V
    .locals 0

    iput-object p1, p0, Lcom/materialkolor/temperature/TemperatureCache$special$$inlined$compareBy$1;->this$0:Lcom/materialkolor/temperature/TemperatureCache;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .line 102
    check-cast p1, Lcom/materialkolor/hct/Hct;

    .line 329
    iget-object v0, p0, Lcom/materialkolor/temperature/TemperatureCache$special$$inlined$compareBy$1;->this$0:Lcom/materialkolor/temperature/TemperatureCache;

    invoke-static {v0}, Lcom/materialkolor/temperature/TemperatureCache;->access$getTempsByHct(Lcom/materialkolor/temperature/TemperatureCache;)Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Comparable;

    .line 102
    check-cast p2, Lcom/materialkolor/hct/Hct;

    .line 329
    iget-object p0, p0, Lcom/materialkolor/temperature/TemperatureCache$special$$inlined$compareBy$1;->this$0:Lcom/materialkolor/temperature/TemperatureCache;

    invoke-static {p0}, Lcom/materialkolor/temperature/TemperatureCache;->access$getTempsByHct(Lcom/materialkolor/temperature/TemperatureCache;)Ljava/util/Map;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Comparable;

    .line 102
    invoke-static {p1, p0}, Lkotlin/comparisons/ComparisonsKt;->compareValues(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p0

    return p0
.end method
