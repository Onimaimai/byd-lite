.class public final enum Lcom/byd/lite/data/cloud/SourceMode;
.super Ljava/lang/Enum;
.source "CloudConfig.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/byd/lite/data/cloud/SourceMode;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0005\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/byd/lite/data/cloud/SourceMode;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Mock",
        "Cloud",
        "app"
    }
    k = 0x1
    mv = {
        0x2,
        0x4,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lcom/byd/lite/data/cloud/SourceMode;

.field public static final enum Cloud:Lcom/byd/lite/data/cloud/SourceMode;

.field public static final enum Mock:Lcom/byd/lite/data/cloud/SourceMode;


# direct methods
.method private static final synthetic $values()[Lcom/byd/lite/data/cloud/SourceMode;
    .locals 2

    sget-object v0, Lcom/byd/lite/data/cloud/SourceMode;->Mock:Lcom/byd/lite/data/cloud/SourceMode;

    sget-object v1, Lcom/byd/lite/data/cloud/SourceMode;->Cloud:Lcom/byd/lite/data/cloud/SourceMode;

    filled-new-array {v0, v1}, [Lcom/byd/lite/data/cloud/SourceMode;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 6
    new-instance v0, Lcom/byd/lite/data/cloud/SourceMode;

    const-string v1, "Mock"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/byd/lite/data/cloud/SourceMode;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/byd/lite/data/cloud/SourceMode;->Mock:Lcom/byd/lite/data/cloud/SourceMode;

    new-instance v0, Lcom/byd/lite/data/cloud/SourceMode;

    const-string v1, "Cloud"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/byd/lite/data/cloud/SourceMode;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/byd/lite/data/cloud/SourceMode;->Cloud:Lcom/byd/lite/data/cloud/SourceMode;

    invoke-static {}, Lcom/byd/lite/data/cloud/SourceMode;->$values()[Lcom/byd/lite/data/cloud/SourceMode;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/cloud/SourceMode;->$VALUES:[Lcom/byd/lite/data/cloud/SourceMode;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/byd/lite/data/cloud/SourceMode;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 6
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lcom/byd/lite/data/cloud/SourceMode;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/byd/lite/data/cloud/SourceMode;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/byd/lite/data/cloud/SourceMode;
    .locals 1

    const-class v0, Lcom/byd/lite/data/cloud/SourceMode;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/byd/lite/data/cloud/SourceMode;

    return-object p0
.end method

.method public static values()[Lcom/byd/lite/data/cloud/SourceMode;
    .locals 1

    sget-object v0, Lcom/byd/lite/data/cloud/SourceMode;->$VALUES:[Lcom/byd/lite/data/cloud/SourceMode;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/byd/lite/data/cloud/SourceMode;

    return-object v0
.end method
