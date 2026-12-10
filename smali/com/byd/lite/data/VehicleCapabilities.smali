.class public final Lcom/byd/lite/data/VehicleCapabilities;
.super Ljava/lang/Object;
.source "Model.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/byd/lite/data/VehicleCapabilities$Companion;,
        Lcom/byd/lite/data/VehicleCapabilities$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0087\u0008\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB9\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u00032\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u000b\u00ca\u0001\u000c\u0008!\u0012\u0008\u0008\"\u0012\u0004\u0008\u0003\u0010\u0002\u00a8\u0006 "
    }
    d2 = {
        "Lcom/byd/lite/data/VehicleCapabilities;",
        "",
        "supportsWingDoor",
        "",
        "supportsChargePort",
        "supportsFrontHatch",
        "supportsSeat",
        "supportsFridge",
        "<init>",
        "(ZZZZZ)V",
        "getSupportsWingDoor",
        "()Z",
        "getSupportsChargePort",
        "getSupportsFrontHatch",
        "getSupportsSeat",
        "getSupportsFridge",
        "supports",
        "command",
        "Lcom/byd/lite/data/ControlCommand;",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
        "",
        "Companion",
        "app",
        "Landroidx/compose/runtime/internal/StabilityInferred;",
        "parameters"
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
.field public static final $stable:I

.field public static final Companion:Lcom/byd/lite/data/VehicleCapabilities$Companion;

.field private static final Default:Lcom/byd/lite/data/VehicleCapabilities;


# instance fields
.field private final supportsChargePort:Z

.field private final supportsFridge:Z

.field private final supportsFrontHatch:Z

.field private final supportsSeat:Z

.field private final supportsWingDoor:Z


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, Lcom/byd/lite/data/VehicleCapabilities$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/byd/lite/data/VehicleCapabilities$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/byd/lite/data/VehicleCapabilities;->Companion:Lcom/byd/lite/data/VehicleCapabilities$Companion;

    .line 139
    new-instance v2, Lcom/byd/lite/data/VehicleCapabilities;

    const/16 v8, 0x1f

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v9}, Lcom/byd/lite/data/VehicleCapabilities;-><init>(ZZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v2, Lcom/byd/lite/data/VehicleCapabilities;->Default:Lcom/byd/lite/data/VehicleCapabilities;

    return-void
.end method

.method public constructor <init>()V
    .locals 8

    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/byd/lite/data/VehicleCapabilities;-><init>(ZZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(ZZZZZ)V
    .locals 0

    .line 122
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 123
    iput-boolean p1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    .line 124
    iput-boolean p2, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    .line 125
    iput-boolean p3, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    .line 126
    iput-boolean p4, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    .line 127
    iput-boolean p5, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    return-void
.end method

.method public synthetic constructor <init>(ZZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p7, p6, 0x1

    const/4 v0, 0x1

    if-eqz p7, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    move p2, v0

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    move p3, v0

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    move p4, v0

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    const/4 p5, 0x0

    .line 122
    :cond_4
    invoke-direct/range {p0 .. p5}, Lcom/byd/lite/data/VehicleCapabilities;-><init>(ZZZZZ)V

    return-void
.end method

.method public static final synthetic access$getDefault$cp()Lcom/byd/lite/data/VehicleCapabilities;
    .locals 1

    .line 122
    sget-object v0, Lcom/byd/lite/data/VehicleCapabilities;->Default:Lcom/byd/lite/data/VehicleCapabilities;

    return-object v0
.end method

.method public static synthetic copy$default(Lcom/byd/lite/data/VehicleCapabilities;ZZZZZILjava/lang/Object;)Lcom/byd/lite/data/VehicleCapabilities;
    .locals 0

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-boolean p1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget-boolean p2, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    iget-boolean p3, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    iget-boolean p4, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    iget-boolean p5, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    :cond_4
    move p6, p4

    move p7, p5

    move p4, p2

    move p5, p3

    move-object p2, p0

    move p3, p1

    invoke-virtual/range {p2 .. p7}, Lcom/byd/lite/data/VehicleCapabilities;->copy(ZZZZZ)Lcom/byd/lite/data/VehicleCapabilities;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 0

    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    return p0
.end method

.method public final component2()Z
    .locals 0

    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    return p0
.end method

.method public final component3()Z
    .locals 0

    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    return p0
.end method

.method public final component4()Z
    .locals 0

    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    return p0
.end method

.method public final component5()Z
    .locals 0

    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    return p0
.end method

.method public final copy(ZZZZZ)Lcom/byd/lite/data/VehicleCapabilities;
    .locals 0

    new-instance p0, Lcom/byd/lite/data/VehicleCapabilities;

    invoke-direct/range {p0 .. p5}, Lcom/byd/lite/data/VehicleCapabilities;-><init>(ZZZZZ)V

    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/byd/lite/data/VehicleCapabilities;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/byd/lite/data/VehicleCapabilities;

    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    iget-boolean v3, p1, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    iget-boolean v3, p1, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    iget-boolean v3, p1, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    iget-boolean v3, p1, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    iget-boolean p1, p1, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    if-eq p0, p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getSupportsChargePort()Z
    .locals 0

    .line 124
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    return p0
.end method

.method public final getSupportsFridge()Z
    .locals 0

    .line 127
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    return p0
.end method

.method public final getSupportsFrontHatch()Z
    .locals 0

    .line 125
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    return p0
.end method

.method public final getSupportsSeat()Z
    .locals 0

    .line 126
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    return p0
.end method

.method public final getSupportsWingDoor()Z
    .locals 0

    .line 123
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    return p0
.end method

.method public hashCode()I
    .locals 2

    iget-boolean v0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method public final supports(Lcom/byd/lite/data/ControlCommand;)Z
    .locals 1

    const-string v0, "command"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    sget-object v0, Lcom/byd/lite/data/VehicleCapabilities$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p1}, Lcom/byd/lite/data/ControlCommand;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    const/4 p0, 0x1

    return p0

    .line 134
    :pswitch_0
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    return p0

    .line 133
    :pswitch_1
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    return p0

    .line 132
    :pswitch_2
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    return p0

    .line 130
    :pswitch_3
    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    return p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-boolean v0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsWingDoor:Z

    iget-boolean v1, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsChargePort:Z

    iget-boolean v2, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFrontHatch:Z

    iget-boolean v3, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsSeat:Z

    iget-boolean p0, p0, Lcom/byd/lite/data/VehicleCapabilities;->supportsFridge:Z

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "VehicleCapabilities(supportsWingDoor="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, ", supportsChargePort="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", supportsFrontHatch="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", supportsSeat="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", supportsFridge="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, ")"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
