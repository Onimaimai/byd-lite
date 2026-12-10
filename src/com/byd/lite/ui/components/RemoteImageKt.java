package com.byd.lite.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.Dp;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import top.yukonga.miuix.kmp.theme.MiuixTheme;

/* JADX INFO: compiled from: RemoteImage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002"}, d2 = {"imageCache", "", "", "Landroidx/compose/ui/graphics/ImageBitmap;", "RemoteImage", "", "url", "modifier", "Landroidx/compose/ui/Modifier;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/ContentScale;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "app", "bitmap"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class RemoteImageKt {
    private static final Map<String, ImageBitmap> imageCache = new LinkedHashMap();

    static final Unit RemoteImage$lambda$4(String str, Modifier modifier, ContentScale contentScale, int i, int i2, Composer composer, int i3) {
        RemoteImage(str, modifier, contentScale, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x011f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0150  */
    /* JADX WARN: Code duplicated, block: B:73:0x0154  */
    /* JADX WARN: Code duplicated, block: B:76:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void RemoteImage(final String str, Modifier modifier, ContentScale contentScale, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        ContentScale fit;
        int i5;
        boolean z;
        final Modifier modifier3;
        final ContentScale contentScale2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i6;
        boolean z2;
        Object objRememberedValue;
        ImageBitmap imageBitmap;
        MutableState mutableState;
        boolean zChanged;
        RemoteImageKt$RemoteImage$1$1 remoteImageKt$RemoteImage$1$1RememberedValue;
        ImageBitmap imageBitmapRemoteImage$lambda$1;
        Composer composerStartRestartGroup = composer.startRestartGroup(1242401681);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RemoteImage)N(url,modifier,contentScale)33@1167L61,34@1253L641,34@1233L661:RemoteImage.kt#qp1x42");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    fit = contentScale;
                    if (composerStartRestartGroup.changed(fit)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                } else {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        fit = ContentScale.INSTANCE.getFit();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1242401681, i3, -1, "com.byd.lite.ui.components.RemoteImage (RemoteImage.kt:32)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52888210, "CC(remember):RemoteImage.kt#9igjgp");
                    i6 = i3 & 14;
                    if (i6 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        if (str != null) {
                            imageBitmap = imageCache.get(str);
                        } else {
                            imageBitmap = null;
                        }
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageBitmap, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52884878, "CC(remember):RemoteImage.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableState) | (i6 == 4);
                    remoteImageKt$RemoteImage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || remoteImageKt$RemoteImage$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        remoteImageKt$RemoteImage$1$1RememberedValue = new RemoteImageKt$RemoteImage$1$1(str, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(remoteImageKt$RemoteImage$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) remoteImageKt$RemoteImage$1$1RememberedValue, composerStartRestartGroup, i6);
                    imageBitmapRemoteImage$lambda$1 = RemoteImage$lambda$1(mutableState);
                    if (imageBitmapRemoteImage$lambda$1 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1638773117);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "53@1943L94");
                        ImageKt.m343Image5hnEew(imageBitmapRemoteImage$lambda$1, null, modifier2, null, fit, 0.0f, null, 0, composerStartRestartGroup, ((i3 << 3) & 896) | 48 | ((i3 << 6) & 57344), 232);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1638658045);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "55@2094L11,55@2059L94");
                        BoxKt.Box(BackgroundKt.m285backgroundbw27NRU(modifier2, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11044getSecondaryContainer0d7_KjU(), RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(16.0f))), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                modifier3 = modifier2;
                contentScale2 = fit;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.components.RemoteImageKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RemoteImageKt.RemoteImage$lambda$4(str, modifier3, contentScale2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            fit = contentScale;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    fit = ContentScale.INSTANCE.getFit();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1242401681, i3, -1, "com.byd.lite.ui.components.RemoteImage (RemoteImage.kt:32)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52888210, "CC(remember):RemoteImage.kt#9igjgp");
                i6 = i3 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    if (str != null) {
                        imageBitmap = imageCache.get(str);
                    } else {
                        imageBitmap = null;
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageBitmap, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    if (str != null) {
                        imageBitmap = imageCache.get(str);
                    } else {
                        imageBitmap = null;
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageBitmap, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52884878, "CC(remember):RemoteImage.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableState) | (i6 == 4);
                remoteImageKt$RemoteImage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    remoteImageKt$RemoteImage$1$1RememberedValue = new RemoteImageKt$RemoteImage$1$1(str, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(remoteImageKt$RemoteImage$1$1RememberedValue);
                } else {
                    remoteImageKt$RemoteImage$1$1RememberedValue = new RemoteImageKt$RemoteImage$1$1(str, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(remoteImageKt$RemoteImage$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) remoteImageKt$RemoteImage$1$1RememberedValue, composerStartRestartGroup, i6);
                imageBitmapRemoteImage$lambda$1 = RemoteImage$lambda$1(mutableState);
                if (imageBitmapRemoteImage$lambda$1 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1638773117);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "53@1943L94");
                    ImageKt.m343Image5hnEew(imageBitmapRemoteImage$lambda$1, null, modifier2, null, fit, 0.0f, null, 0, composerStartRestartGroup, ((i3 << 3) & 896) | 48 | ((i3 << 6) & 57344), 232);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1638658045);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "55@2094L11,55@2059L94");
                    BoxKt.Box(BackgroundKt.m285backgroundbw27NRU(modifier2, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11044getSecondaryContainer0d7_KjU(), RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(16.0f))), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            modifier3 = modifier2;
            contentScale2 = fit;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.components.RemoteImageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RemoteImageKt.RemoteImage$lambda$4(str, modifier3, contentScale2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                fit = contentScale;
                if (composerStartRestartGroup.changed(fit)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    fit = ContentScale.INSTANCE.getFit();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1242401681, i3, -1, "com.byd.lite.ui.components.RemoteImage (RemoteImage.kt:32)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52888210, "CC(remember):RemoteImage.kt#9igjgp");
                i6 = i3 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    if (str != null) {
                        imageBitmap = imageCache.get(str);
                    } else {
                        imageBitmap = null;
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageBitmap, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    if (str != null) {
                        imageBitmap = imageCache.get(str);
                    } else {
                        imageBitmap = null;
                    }
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageBitmap, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52884878, "CC(remember):RemoteImage.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableState) | (i6 == 4);
                remoteImageKt$RemoteImage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    remoteImageKt$RemoteImage$1$1RememberedValue = new RemoteImageKt$RemoteImage$1$1(str, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(remoteImageKt$RemoteImage$1$1RememberedValue);
                } else {
                    remoteImageKt$RemoteImage$1$1RememberedValue = new RemoteImageKt$RemoteImage$1$1(str, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(remoteImageKt$RemoteImage$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) remoteImageKt$RemoteImage$1$1RememberedValue, composerStartRestartGroup, i6);
                imageBitmapRemoteImage$lambda$1 = RemoteImage$lambda$1(mutableState);
                if (imageBitmapRemoteImage$lambda$1 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1638773117);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "53@1943L94");
                    ImageKt.m343Image5hnEew(imageBitmapRemoteImage$lambda$1, null, modifier2, null, fit, 0.0f, null, 0, composerStartRestartGroup, ((i3 << 3) & 896) | 48 | ((i3 << 6) & 57344), 232);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1638658045);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "55@2094L11,55@2059L94");
                    BoxKt.Box(BackgroundKt.m285backgroundbw27NRU(modifier2, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11044getSecondaryContainer0d7_KjU(), RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(16.0f))), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            modifier3 = modifier2;
            contentScale2 = fit;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.components.RemoteImageKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RemoteImageKt.RemoteImage$lambda$4(str, modifier3, contentScale2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        fit = contentScale;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i7 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i4 != 0) {
                fit = ContentScale.INSTANCE.getFit();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1242401681, i3, -1, "com.byd.lite.ui.components.RemoteImage (RemoteImage.kt:32)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52888210, "CC(remember):RemoteImage.kt#9igjgp");
            i6 = i3 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                if (str != null) {
                    imageBitmap = imageCache.get(str);
                } else {
                    imageBitmap = null;
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageBitmap, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                if (str != null) {
                    imageBitmap = imageCache.get(str);
                } else {
                    imageBitmap = null;
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(imageBitmap, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -52884878, "CC(remember):RemoteImage.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(mutableState) | (i6 == 4);
            remoteImageKt$RemoteImage$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                remoteImageKt$RemoteImage$1$1RememberedValue = new RemoteImageKt$RemoteImage$1$1(str, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(remoteImageKt$RemoteImage$1$1RememberedValue);
            } else {
                remoteImageKt$RemoteImage$1$1RememberedValue = new RemoteImageKt$RemoteImage$1$1(str, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(remoteImageKt$RemoteImage$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) remoteImageKt$RemoteImage$1$1RememberedValue, composerStartRestartGroup, i6);
            imageBitmapRemoteImage$lambda$1 = RemoteImage$lambda$1(mutableState);
            if (imageBitmapRemoteImage$lambda$1 != null) {
                composerStartRestartGroup.startReplaceGroup(-1638773117);
                ComposerKt.sourceInformation(composerStartRestartGroup, "53@1943L94");
                ImageKt.m343Image5hnEew(imageBitmapRemoteImage$lambda$1, null, modifier2, null, fit, 0.0f, null, 0, composerStartRestartGroup, ((i3 << 3) & 896) | 48 | ((i3 << 6) & 57344), 232);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1638658045);
                ComposerKt.sourceInformation(composerStartRestartGroup, "55@2094L11,55@2059L94");
                BoxKt.Box(BackgroundKt.m285backgroundbw27NRU(modifier2, MiuixTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).m11044getSecondaryContainer0d7_KjU(), RoundedCornerShapeKt.m1378RoundedCornerShape0680j_4(Dp.m8157constructorimpl(16.0f))), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        modifier3 = modifier2;
        contentScale2 = fit;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.byd.lite.ui.components.RemoteImageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RemoteImageKt.RemoteImage$lambda$4(str, modifier3, contentScale2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageBitmap RemoteImage$lambda$1(MutableState<ImageBitmap> mutableState) {
        return mutableState.getValue();
    }
}
