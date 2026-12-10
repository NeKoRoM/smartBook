package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u000f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072,\u0010\u000e\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/SheetState;", "sheetState", "Landroidx/compose/ui/graphics/Shape;", "shape", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "hideBottomSheet", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ModalBottomSheetContainerKt {
    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0163  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01db  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:91:0x0128  */
    /* JADX WARN: Code duplicated, block: B:94:0x014c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0152  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00b3, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public static final void m111099b(final Function0 onDismiss, Modifier modifier, SheetState sheetState, Shape shape, final Function3 content, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        SheetState sheetStateM12095l;
        Shape shape2;
        int i6;
        Modifier modifier3;
        Modifier modifier4;
        Shape shapeM6880e;
        SheetState sheetState2;
        Object objMo14909L;
        Composer.Companion companion;
        boolean z2;
        Object objMo14909L2;
        Composer composer2;
        final Modifier modifier5;
        final Shape shape3;
        final SheetState sheetState3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(onDismiss, "onDismiss");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(340598956);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(onDismiss) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    sheetStateM12095l = sheetState;
                    int i8 = composerMo14944y.mo14935p(sheetStateM12095l) ? 256 : 128;
                    i5 |= i8;
                } else {
                    sheetStateM12095l = sheetState;
                }
                i5 |= i8;
            } else {
                sheetStateM12095l = sheetState;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shape2 = shape;
                    int i9 = composerMo14944y.mo14935p(shape2) ? C13781a.f101803n : 1024;
                    i5 |= i9;
                } else {
                    shape2 = shape;
                }
                i5 |= i9;
            } else {
                shape2 = shape;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(content)) {
                    i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i6 = Segment.SIZE;
                }
                i5 |= i6;
            }
            if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                    }
                    if ((i4 & 8) != 0) {
                        float f3 = 16;
                        i5 &= -7169;
                        modifier4 = modifier3;
                        shapeM6880e = RoundedCornerShapeKt.m6880e(C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 0.0f, 0.0f, 12, null);
                    } else {
                        modifier4 = modifier3;
                    }
                    sheetState2 = sheetStateM12095l;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(340598956, i5, -1, "com.kursx.smartbook.ui.ModalBottomSheetContainer (ModalBottomSheetContainer.kt:24)");
                    }
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                        composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L = compositionScopedCoroutineScopeCanceller;
                    }
                    CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Unit unit = Unit.f175455a;
                    composerMo14944y.mo14936q(1958340589);
                    int i10 = i5 & 896;
                    z2 = ((i10 ^ 384) <= 256 && composerMo14944y.mo14935p(sheetState2)) || (i5 & 384) == 256;
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z2 || objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new ModalBottomSheetContainerKt$ModalBottomSheetContainer$1$1(sheetState2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    composerMo14944y.mo14933n();
                    EffectsKt.m15220e(unit, (Function2) objMo14909L2, composerMo14944y, 6);
                    composer2 = composerMo14944y;
                    ModalBottomSheetKt.m12084a(onDismiss, modifier4, sheetState2, 0.0f, shapeM6880e, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getDialogBackground(), 0L, 0.0f, 0L, ComposableSingletons$ModalBottomSheetContainerKt.f121251a.m111027a(), null, null, ComposableLambdaKt.m16516e(-613403575, true, new ModalBottomSheetContainerKt$ModalBottomSheetContainer$2(content, coroutineScope, sheetState2, onDismiss), composerMo14944y, 54), composer2, (i5 & 14) | DriveFile.MODE_READ_WRITE | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i10 | ((i5 << 3) & 57344), 384, 3528);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier5 = modifier4;
                    shape3 = shapeM6880e;
                    sheetState3 = sheetState2;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                    }
                    modifier4 = modifier2;
                }
                shapeM6880e = shape2;
                sheetState2 = sheetStateM12095l;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(340598956, i5, -1, "com.kursx.smartbook.ui.ModalBottomSheetContainer (ModalBottomSheetContainer.kt:24)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                    composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller2);
                    objMo14909L = compositionScopedCoroutineScopeCanceller2;
                }
                CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                Unit unit2 = Unit.f175455a;
                composerMo14944y.mo14936q(1958340589);
                int i11 = i5 & 896;
                if ((i11 ^ 384) <= 256) {
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z2) {
                    objMo14909L2 = new ModalBottomSheetContainerKt$ModalBottomSheetContainer$1$1(sheetState2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new ModalBottomSheetContainerKt$ModalBottomSheetContainer$1$1(sheetState2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                composerMo14944y.mo14933n();
                EffectsKt.m15220e(unit2, (Function2) objMo14909L2, composerMo14944y, 6);
                composer2 = composerMo14944y;
                ModalBottomSheetKt.m12084a(onDismiss, modifier4, sheetState2, 0.0f, shapeM6880e, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getDialogBackground(), 0L, 0.0f, 0L, ComposableSingletons$ModalBottomSheetContainerKt.f121251a.m111027a(), null, null, ComposableLambdaKt.m16516e(-613403575, true, new ModalBottomSheetContainerKt$ModalBottomSheetContainer$2(content, coroutineScope2, sheetState2, onDismiss), composerMo14944y, 54), composer2, (i5 & 14) | DriveFile.MODE_READ_WRITE | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i11 | ((i5 << 3) & 57344), 384, 3528);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier5 = modifier4;
                shape3 = shapeM6880e;
                sheetState3 = sheetState2;
            } else {
                composerMo14944y.mo14930k();
                modifier5 = modifier2;
                sheetState3 = sheetStateM12095l;
                shape3 = shape2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.x
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ModalBottomSheetContainerKt.m111100c(onDismiss, modifier5, sheetState3, shape3, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                sheetStateM12095l = sheetState;
                if (composerMo14944y.mo14935p(sheetStateM12095l)) {
                }
                i5 |= i8;
            } else {
                sheetStateM12095l = sheetState;
            }
            i5 |= i8;
        } else {
            sheetStateM12095l = sheetState;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i9;
            } else {
                shape2 = shape;
            }
            i5 |= i9;
        } else {
            shape2 = shape;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(content)) {
                i6 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i6 = Segment.SIZE;
            }
            i5 |= i6;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                }
                if ((i4 & 8) != 0) {
                    float f4 = 16;
                    i5 &= -7169;
                    modifier4 = modifier3;
                    shapeM6880e = RoundedCornerShapeKt.m6880e(C1840Dp.m23553h(f4), C1840Dp.m23553h(f4), 0.0f, 0.0f, 12, null);
                } else {
                    modifier4 = modifier3;
                    shapeM6880e = shape2;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                }
                if ((i4 & 8) != 0) {
                    float f5 = 16;
                    i5 &= -7169;
                    modifier4 = modifier3;
                    shapeM6880e = RoundedCornerShapeKt.m6880e(C1840Dp.m23553h(f5), C1840Dp.m23553h(f5), 0.0f, 0.0f, 12, null);
                } else {
                    modifier4 = modifier3;
                    shapeM6880e = shape2;
                }
            }
            sheetState2 = sheetStateM12095l;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(340598956, i5, -1, "com.kursx.smartbook.ui.ModalBottomSheetContainer (ModalBottomSheetContainer.kt:24)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller3);
                objMo14909L = compositionScopedCoroutineScopeCanceller3;
            }
            CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            Unit unit3 = Unit.f175455a;
            composerMo14944y.mo14936q(1958340589);
            int i12 = i5 & 896;
            if ((i12 ^ 384) <= 256) {
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L2 = new ModalBottomSheetContainerKt$ModalBottomSheetContainer$1$1(sheetState2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new ModalBottomSheetContainerKt$ModalBottomSheetContainer$1$1(sheetState2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            EffectsKt.m15220e(unit3, (Function2) objMo14909L2, composerMo14944y, 6);
            composer2 = composerMo14944y;
            ModalBottomSheetKt.m12084a(onDismiss, modifier4, sheetState2, 0.0f, shapeM6880e, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getDialogBackground(), 0L, 0.0f, 0L, ComposableSingletons$ModalBottomSheetContainerKt.f121251a.m111027a(), null, null, ComposableLambdaKt.m16516e(-613403575, true, new ModalBottomSheetContainerKt$ModalBottomSheetContainer$2(content, coroutineScope3, sheetState2, onDismiss), composerMo14944y, 54), composer2, (i5 & 14) | DriveFile.MODE_READ_WRITE | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i12 | ((i5 << 3) & 57344), 384, 3528);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            shape3 = shapeM6880e;
            sheetState3 = sheetState2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                }
                if ((i4 & 8) != 0) {
                    float f6 = 16;
                    i5 &= -7169;
                    modifier4 = modifier3;
                    shapeM6880e = RoundedCornerShapeKt.m6880e(C1840Dp.m23553h(f6), C1840Dp.m23553h(f6), 0.0f, 0.0f, 12, null);
                } else {
                    modifier4 = modifier3;
                    shapeM6880e = shape2;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    sheetStateM12095l = ModalBottomSheetKt.m12095l(false, null, composerMo14944y, 0, 3);
                }
                if ((i4 & 8) != 0) {
                    float f7 = 16;
                    i5 &= -7169;
                    modifier4 = modifier3;
                    shapeM6880e = RoundedCornerShapeKt.m6880e(C1840Dp.m23553h(f7), C1840Dp.m23553h(f7), 0.0f, 0.0f, 12, null);
                } else {
                    modifier4 = modifier3;
                    shapeM6880e = shape2;
                }
            }
            sheetState2 = sheetStateM12095l;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(340598956, i5, -1, "com.kursx.smartbook.ui.ModalBottomSheetContainer (ModalBottomSheetContainer.kt:24)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller4);
                objMo14909L = compositionScopedCoroutineScopeCanceller4;
            }
            CoroutineScope coroutineScope4 = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
            Unit unit4 = Unit.f175455a;
            composerMo14944y.mo14936q(1958340589);
            int i13 = i5 & 896;
            if ((i13 ^ 384) <= 256) {
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z2) {
                objMo14909L2 = new ModalBottomSheetContainerKt$ModalBottomSheetContainer$1$1(sheetState2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new ModalBottomSheetContainerKt$ModalBottomSheetContainer$1$1(sheetState2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            composerMo14944y.mo14933n();
            EffectsKt.m15220e(unit4, (Function2) objMo14909L2, composerMo14944y, 6);
            composer2 = composerMo14944y;
            ModalBottomSheetKt.m12084a(onDismiss, modifier4, sheetState2, 0.0f, shapeM6880e, ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getDialogBackground(), 0L, 0.0f, 0L, ComposableSingletons$ModalBottomSheetContainerKt.f121251a.m111027a(), null, null, ComposableLambdaKt.m16516e(-613403575, true, new ModalBottomSheetContainerKt$ModalBottomSheetContainer$2(content, coroutineScope4, sheetState2, onDismiss), composerMo14944y, 54), composer2, (i5 & 14) | DriveFile.MODE_READ_WRITE | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i13 | ((i5 << 3) & 57344), 384, 3528);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier5 = modifier4;
            shape3 = shapeM6880e;
            sheetState3 = sheetState2;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.ui.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ModalBottomSheetContainerKt.m111100c(onDismiss, modifier5, sheetState3, shape3, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m111100c(Function0 function0, Modifier modifier, SheetState sheetState, Shape shape, Function3 function3, int i3, int i4, Composer composer, int i5) {
        m111099b(function0, modifier, sheetState, shape, function3, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
