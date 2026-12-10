.class public final enum Lcom/materialkolor/dynamiccolor/TonePolarity;
.super Ljava/lang/Enum;
.source "TonePolarity.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/materialkolor/dynamiccolor/TonePolarity;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\t\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/materialkolor/dynamiccolor/TonePolarity;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "DARKER",
        "LIGHTER",
        "RELATIVE_DARKER",
        "RELATIVE_LIGHTER",
        "NEARER",
        "FARTHER",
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
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lcom/materialkolor/dynamiccolor/TonePolarity;

.field public static final enum DARKER:Lcom/materialkolor/dynamiccolor/TonePolarity;

.field public static final enum FARTHER:Lcom/materialkolor/dynamiccolor/TonePolarity;
    .annotation runtime Lkotlin/Deprecated;
        message = "Use DeltaConstraint instead."
    .end annotation
.end field

.field public static final enum LIGHTER:Lcom/materialkolor/dynamiccolor/TonePolarity;

.field public static final enum NEARER:Lcom/materialkolor/dynamiccolor/TonePolarity;
    .annotation runtime Lkotlin/Deprecated;
        message = "Use DeltaConstraint instead."
    .end annotation
.end field

.field public static final enum RELATIVE_DARKER:Lcom/materialkolor/dynamiccolor/TonePolarity;

.field public static final enum RELATIVE_LIGHTER:Lcom/materialkolor/dynamiccolor/TonePolarity;


# direct methods
.method private static final synthetic $values()[Lcom/materialkolor/dynamiccolor/TonePolarity;
    .locals 6

    sget-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->DARKER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    sget-object v1, Lcom/materialkolor/dynamiccolor/TonePolarity;->LIGHTER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    sget-object v2, Lcom/materialkolor/dynamiccolor/TonePolarity;->RELATIVE_DARKER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    sget-object v3, Lcom/materialkolor/dynamiccolor/TonePolarity;->RELATIVE_LIGHTER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    sget-object v4, Lcom/materialkolor/dynamiccolor/TonePolarity;->NEARER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    sget-object v5, Lcom/materialkolor/dynamiccolor/TonePolarity;->FARTHER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    filled-new-array/range {v0 .. v5}, [Lcom/materialkolor/dynamiccolor/TonePolarity;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 29
    new-instance v0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    const-string v1, "DARKER"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/materialkolor/dynamiccolor/TonePolarity;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->DARKER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    .line 30
    new-instance v0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    const-string v1, "LIGHTER"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/materialkolor/dynamiccolor/TonePolarity;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->LIGHTER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    .line 31
    new-instance v0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    const-string v1, "RELATIVE_DARKER"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/materialkolor/dynamiccolor/TonePolarity;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->RELATIVE_DARKER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    .line 32
    new-instance v0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    const-string v1, "RELATIVE_LIGHTER"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/materialkolor/dynamiccolor/TonePolarity;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->RELATIVE_LIGHTER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    .line 34
    new-instance v0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    const-string v1, "NEARER"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/materialkolor/dynamiccolor/TonePolarity;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->NEARER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    .line 37
    new-instance v0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    const-string v1, "FARTHER"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/materialkolor/dynamiccolor/TonePolarity;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->FARTHER:Lcom/materialkolor/dynamiccolor/TonePolarity;

    invoke-static {}, Lcom/materialkolor/dynamiccolor/TonePolarity;->$values()[Lcom/materialkolor/dynamiccolor/TonePolarity;

    move-result-object v0

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->$VALUES:[Lcom/materialkolor/dynamiccolor/TonePolarity;

    check-cast v0, [Ljava/lang/Enum;

    invoke-static {v0}, Lkotlin/enums/EnumEntriesKt;->enumEntries([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    move-result-object v0

    sput-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 28
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries<",
            "Lcom/materialkolor/dynamiccolor/TonePolarity;",
            ">;"
        }
    .end annotation

    sget-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/materialkolor/dynamiccolor/TonePolarity;
    .locals 1

    const-class v0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/materialkolor/dynamiccolor/TonePolarity;

    return-object p0
.end method

.method public static values()[Lcom/materialkolor/dynamiccolor/TonePolarity;
    .locals 1

    sget-object v0, Lcom/materialkolor/dynamiccolor/TonePolarity;->$VALUES:[Lcom/materialkolor/dynamiccolor/TonePolarity;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/materialkolor/dynamiccolor/TonePolarity;

    return-object v0
.end method
