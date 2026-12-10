package androidx.constraintlayout.compose;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.node.Ref;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.compose.carousel.CarouselSwipeableKt;
import androidx.constraintlayout.compose.carousel.CarouselSwipeableKt$carouselSwipeable$1;
import androidx.constraintlayout.compose.carousel.CarouselSwipeableState;
import androidx.constraintlayout.compose.carousel.FractionalThreshold;
import androidx.constraintlayout.compose.carousel.SwipeableDefaults;
import androidx.constraintlayout.compose.carousel.ThresholdConfig;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ah\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a:\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\t2\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a.\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\"²\u0006\u000e\u0010\u001e\u001a\u00020\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/constraintlayout/compose/MotionScene;", "motionScene", "", "initialSlotIndex", "numSlots", "", "backwardTransition", "forwardTransition", "slotPrefix", "", "showSlots", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/MotionCarouselScope;", "", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/constraintlayout/compose/MotionScene;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "i", "showSlot", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "function", "a", "(ILjava/lang/String;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/State;", "Landroidx/constraintlayout/compose/MotionItemsProvider;", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "", "componentWidth", "Landroidx/constraintlayout/compose/CarouselState;", "state", "currentIndex", "constraintlayout-compose_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MotionCarouselKt {
    /* JADX INFO: renamed from: a */
    public static final void m24137a(final int i3, final String str, final boolean z2, final Function2 function2, Composer composer, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(1970516035);
        if ((i4 & 6) == 0) {
            i5 = (composerMo14944y.mo14940u(i3) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(str) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1970516035, i5, -1, "androidx.constraintlayout.compose.ItemHolder (MotionCarousel.kt:250)");
            }
            Modifier modifierM24033d = ConstraintLayoutTagKt.m24033d(Modifier.INSTANCE, str + i3, null, 2, null);
            if (z2) {
                float f3 = 20;
                modifierM24033d = BorderKt.m3908f(ClipKt.m17131a(modifierM24033d, RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3))), C1840Dp.m23553h(2), ColorKt.m17849c(0, 0, 0, 60), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3)));
            }
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM24033d);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            function2.invoke(composerMo14944y, Integer.valueOf((i5 >> 9) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$ItemHolder$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24148b(Composer composer2, int i6) {
                    MotionCarouselKt.m24137a(i3, str, z2, function2, composer2, RecomposeScopeImplKt.m15433a(i4 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m24148b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x0124  */
    /* JADX WARN: Code duplicated, block: B:107:0x012c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x0187  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:124:0x020a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0231  */
    /* JADX WARN: Code duplicated, block: B:128:0x0271  */
    /* JADX WARN: Code duplicated, block: B:131:0x0280  */
    /* JADX WARN: Code duplicated, block: B:134:0x029b  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:139:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:147:0x0306  */
    /* JADX WARN: Code duplicated, block: B:149:0x0312  */
    /* JADX WARN: Code duplicated, block: B:157:0x0349  */
    /* JADX WARN: Code duplicated, block: B:161:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:167:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:170:0x0433  */
    /* JADX WARN: Code duplicated, block: B:174:0x0442  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x0115  */
    /* JADX WARN: Code duplicated, block: B:98:0x0118  */
    /* JADX WARN: Code duplicated, block: B:99:0x011b  */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    /* JADX INFO: renamed from: b */
    public static final void m24138b(final MotionScene motionScene, final int i3, final int i4, String str, String str2, String str3, boolean z2, final Function1 function1, Composer composer, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        String str4;
        int i10;
        int i11;
        String str5;
        int i12;
        int i13;
        String str6;
        int i14;
        int i15;
        boolean z3;
        int i16;
        int i17;
        int i18;
        String str7;
        String str8;
        String str9;
        final androidx.compose.runtime.State stateM24147k;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableFloatState mutableFloatState;
        CarouselSwipeableState carouselSwipeableStateM24295h;
        float fMo15227c;
        Object objMo14909L2;
        MutableState mutableState;
        Object objMo14909L3;
        final MutableIntState mutableIntState;
        String str10;
        int i19;
        boolean z4;
        ?? r2;
        int i20;
        Map mapO;
        Object objMo14909L4;
        MutableState mutableState2;
        Object objMo14909L5;
        Object objMo14909L6;
        Object objMo14909L7;
        Object obj;
        boolean z5;
        final String str11;
        final String str12;
        final String str13;
        boolean z6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1035994944);
        if ((i6 & 1) != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (composerMo14944y.mo14935p(motionScene) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i6 & 2) == 0) {
            if ((i5 & 48) == 0) {
                i7 |= composerMo14944y.mo14940u(i3) ? 32 : 16;
            }
            if ((4 & i6) != 0) {
                if ((i5 & 384) == 0) {
                    if (composerMo14944y.mo14940u(i4)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i7 |= i8;
                }
                i9 = i6 & 8;
                if (i9 != 0) {
                    if ((i5 & 3072) == 0) {
                        str4 = str;
                        if (composerMo14944y.mo14935p(str4)) {
                            i10 = C13781a.f101803n;
                        } else {
                            i10 = 1024;
                        }
                        i7 |= i10;
                    }
                    i11 = 16 & i6;
                    if (i11 != 0) {
                        if ((i5 & 24576) == 0) {
                            str5 = str2;
                            if (composerMo14944y.mo14935p(str5)) {
                                i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i12 = Segment.SIZE;
                            }
                            i7 |= i12;
                        }
                        i13 = 32 & i6;
                        if (i13 != 0) {
                            i7 |= 196608;
                            str6 = str3;
                        } else {
                            str6 = str3;
                            if ((i5 & 196608) == 0) {
                                if (composerMo14944y.mo14935p(str6)) {
                                    i14 = 131072;
                                } else {
                                    i14 = 65536;
                                }
                                i7 |= i14;
                            }
                        }
                        i15 = i6 & 64;
                        if (i15 != 0) {
                            i7 |= 1572864;
                            z3 = z2;
                        } else {
                            z3 = z2;
                            if ((i5 & 1572864) == 0) {
                                if (composerMo14944y.mo14938s(z3)) {
                                    i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                                } else {
                                    i16 = 524288;
                                }
                                i7 |= i16;
                            }
                        }
                        if ((128 & i6) != 0) {
                            i7 |= 12582912;
                        } else if ((i5 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function1)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i7 |= i17;
                        }
                        i18 = i7;
                        if ((4793491 & i18) == 4793490 || !composerMo14944y.mo14921b()) {
                            if (i9 != 0) {
                                str7 = ToolBar.BACKWARD;
                            } else {
                                str7 = str4;
                            }
                            if (i11 != 0) {
                                str8 = ToolBar.FORWARD;
                            } else {
                                str8 = str5;
                            }
                            if (i13 != 0) {
                                str9 = "slot";
                            } else {
                                str9 = str6;
                            }
                            if (i15 != 0) {
                                z3 = false;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                            }
                            stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableFloatState = (MutableFloatState) objMo14909L;
                            carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                            fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            mutableState = (MutableState) objMo14909L2;
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            mutableIntState = (MutableIntState) objMo14909L3;
                            if (m24142f(mutableIntState) == 0) {
                                str10 = "start";
                                i19 = i18;
                                z4 = z3;
                                z6 = true;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            } else {
                                str10 = "start";
                                i19 = i18;
                                z4 = z3;
                                r2 = 1;
                                z6 = true;
                                if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                                } else {
                                    str9 = str9;
                                    i20 = 2;
                                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                                }
                                objMo14909L4 = composerMo14944y.mo14909L();
                                if (objMo14909L4 == companion.m14946a()) {
                                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                    composerMo14944y.mo14902E(objMo14909L4);
                                }
                                mutableState2 = (MutableState) objMo14909L4;
                                if (fMo15227c < 0.0f || m24141e(mutableState).getIndex() <= 0) {
                                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                    mutableState2.setValue(str8);
                                } else {
                                    m24141e(mutableState).m23958c(MotionCarouselDirection.BACKWARD);
                                    mutableState2.setValue(str7);
                                    fMo15227c *= -1;
                                }
                                composerMo14944y.mo14936q(1162062662);
                                if (!carouselSwipeableStateM24295h.m24339x()) {
                                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD && ((String) carouselSwipeableStateM24295h.m24331p()).equals("next")) {
                                        composerMo14944y.mo14936q(1664382685);
                                        Boolean bool = Boolean.TRUE;
                                        boolean zMo14935p = composerMo14944y.mo14935p(stateM24147k) | composerMo14944y.mo14935p(carouselSwipeableStateM24295h);
                                        Object objMo14909L8 = composerMo14944y.mo14909L();
                                        if (zMo14935p || objMo14909L8 == companion.m14946a()) {
                                            objMo14909L8 = new MotionCarouselKt$MotionCarousel$1$1(stateM24147k, carouselSwipeableStateM24295h, str10, mutableState, null);
                                            composerMo14944y.mo14902E(objMo14909L8);
                                        }
                                        EffectsKt.m15220e(bool, (Function2) objMo14909L8, composerMo14944y, 6);
                                        composerMo14944y.mo14933n();
                                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD || !((String) carouselSwipeableStateM24295h.m24331p()).equals("previous")) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1664841950);
                                        Boolean bool2 = Boolean.TRUE;
                                        boolean zMo14935p2 = composerMo14944y.mo14935p(carouselSwipeableStateM24295h);
                                        Object objMo14909L9 = composerMo14944y.mo14909L();
                                        if (zMo14935p2 || objMo14909L9 == companion.m14946a()) {
                                            objMo14909L9 = new MotionCarouselKt$MotionCarousel$2$1(carouselSwipeableStateM24295h, str10, mutableState, null);
                                            composerMo14944y.mo14902E(objMo14909L9);
                                        }
                                        EffectsKt.m15220e(bool2, (Function2) objMo14909L9, composerMo14944y, 6);
                                        composerMo14944y.mo14933n();
                                    }
                                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                                }
                                composerMo14944y.mo14933n();
                                String str14 = (String) mutableState2.getValue();
                                Modifier modifierM24290c = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                    @Override // kotlin.jvm.functions.Function2
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final ThresholdConfig invoke(String str15, String str16) {
                                        return new FractionalThreshold(0.3f);
                                    }
                                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                                objMo14909L5 = composerMo14944y.mo14909L();
                                if (objMo14909L5 == companion.m14946a()) {
                                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24151b(long j3) {
                                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m24151b(((IntSize) obj2).getPackedValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composerMo14944y.mo14902E(objMo14909L5);
                                }
                                Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM24290c, (Function1) objMo14909L5);
                                int iM24056a = DebugFlags.INSTANCE.m24056a();
                                final InvalidationStrategy invalidationStrategyM24089a = InvalidationStrategy.INSTANCE.m24089a();
                                objMo14909L6 = composerMo14944y.mo14909L();
                                if (objMo14909L6 == companion.m14946a()) {
                                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                    composerMo14944y.mo14902E(objMo14909L6);
                                }
                                final MutableState mutableState3 = (MutableState) objMo14909L6;
                                objMo14909L7 = composerMo14944y.mo14909L();
                                obj = objMo14909L7;
                                if (objMo14909L7 == companion.m14946a()) {
                                    Ref ref = new Ref();
                                    ref.m20724b(CompositionSource.Unknown);
                                    composerMo14944y.mo14902E(ref);
                                    obj = ref;
                                }
                                final Ref ref2 = (Ref) obj;
                                final String str15 = str9;
                                final boolean z7 = z4;
                                final int i21 = i19;
                                MotionLayoutKt.m24185b(motionScene, fMo15227c, str14, 257, iM24056a, modifierM19773a, mutableState3, ref2, invalidationStrategyM24089a, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i22) {
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-23317463, i22, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                        }
                                        mutableState3.setValue(Unit.f175455a);
                                        if (invalidationStrategyM24089a.getOnObservedStateChange() == null && ref2.getValue() == CompositionSource.Unknown) {
                                            ref2.m20724b(CompositionSource.Content);
                                        }
                                        composer2.mo14936q(-1854403913);
                                        composer2.mo14936q(1187106508);
                                        for (int i23 = 0; i23 < i4; i23++) {
                                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i23) - i3;
                                            final boolean z8 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                            final String str16 = str15;
                                            boolean z9 = z7;
                                            final androidx.compose.runtime.State state = stateM24147k;
                                            final int i24 = i23;
                                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m24152b(Composer composer3, int i25) {
                                                    if ((i25 & 3) == 2 && composer3.mo14921b()) {
                                                        composer3.mo14930k();
                                                        return;
                                                    }
                                                    if (ComposerKt.m15069J()) {
                                                        ComposerKt.m15078S(-2020349941, i25, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                    }
                                                    if (z8) {
                                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                            composer3.mo14936q(-2023112919);
                                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str16 + i24, composer3, 0)).invoke(composer3, 0);
                                                            composer3.mo14933n();
                                                        } else {
                                                            composer3.mo14936q(-2022913031);
                                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                            composer3.mo14933n();
                                                        }
                                                    }
                                                    if (ComposerKt.m15069J()) {
                                                        ComposerKt.m15077R();
                                                    }
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                    return Unit.f175455a;
                                                }
                                            }, composer2, 54);
                                            int i25 = i21;
                                            MotionCarouselKt.m24137a(i23, str16, z9, composableLambdaM16516e, composer2, ((i25 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i25 >> 12) & 896));
                                        }
                                        composer2.mo14933n();
                                        composer2.mo14933n();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                z5 = z4;
                                str11 = str8;
                                str12 = str7;
                                str13 = str9;
                            }
                            i20 = 2;
                            r2 = z6;
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str16 = (String) mutableState2.getValue();
                            Modifier modifierM24290c2 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str17, String str18) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a2 = OnRemeasuredModifierKt.m19773a(modifierM24290c2, (Function1) objMo14909L5);
                            int iM24056a2 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a2 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState4 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref3 = new Ref();
                                ref3.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref3);
                                obj = ref3;
                            }
                            final Ref ref4 = (Ref) obj;
                            final String str17 = str9;
                            final boolean z8 = z4;
                            final int i22 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str16, 257, iM24056a2, modifierM19773a2, mutableState4, ref4, invalidationStrategyM24089a2, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i23) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i23, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState4.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a2.getOnObservedStateChange() == null && ref4.getValue() == CompositionSource.Unknown) {
                                        ref4.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i24 = 0; i24 < i4; i24++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i24) - i3;
                                        final boolean z9 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str18 = str17;
                                        boolean z10 = z8;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i25 = i24;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i26) {
                                                if ((i26 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i26, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z9) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str18 + i25, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i26 = i22;
                                        MotionCarouselKt.m24137a(i24, str18, z10, composableLambdaM16516e, composer2, ((i26 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i26 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        } else {
                            composerMo14944y.mo14930k();
                            str13 = str6;
                            z5 = z3;
                            str12 = str4;
                            str11 = str5;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final boolean z9 = z5;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24153b(Composer composer2, int i23) {
                                    MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z9, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24153b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i7 |= 24576;
                    str5 = str2;
                    i13 = 32 & i6;
                    if (i13 != 0) {
                        i7 |= 196608;
                        str6 = str3;
                    } else {
                        str6 = str3;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(str6)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i7 |= i14;
                        }
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        i7 |= 1572864;
                        z3 = z2;
                    } else {
                        z3 = z2;
                        if ((i5 & 1572864) == 0) {
                            if (composerMo14944y.mo14938s(z3)) {
                                i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                    }
                    if ((128 & i6) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i7 |= i17;
                    }
                    i18 = i7;
                    if ((4793491 & i18) == 4793490) {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str18 = (String) mutableState2.getValue();
                            Modifier modifierM24290c3 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str19, String str110) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a3 = OnRemeasuredModifierKt.m19773a(modifierM24290c3, (Function1) objMo14909L5);
                            int iM24056a3 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a3 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState5 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref5 = new Ref();
                                ref5.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref5);
                                obj = ref5;
                            }
                            final Ref ref6 = (Ref) obj;
                            final String str19 = str9;
                            final boolean z10 = z4;
                            final int i23 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str18, 257, iM24056a3, modifierM19773a3, mutableState5, ref6, invalidationStrategyM24089a3, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i24) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i24, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState5.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a3.getOnObservedStateChange() == null && ref6.getValue() == CompositionSource.Unknown) {
                                        ref6.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i25 = 0; i25 < i4; i25++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i25) - i3;
                                        final boolean z11 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str110 = str19;
                                        boolean z12 = z10;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i26 = i25;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i27) {
                                                if ((i27 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i27, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z11) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str110 + i26, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i27 = i23;
                                        MotionCarouselKt.m24137a(i25, str110, z12, composableLambdaM16516e, composer2, ((i27 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i27 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str110 = (String) mutableState2.getValue();
                        Modifier modifierM24290c4 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111, String str112) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a4 = OnRemeasuredModifierKt.m19773a(modifierM24290c4, (Function1) objMo14909L5);
                        int iM24056a4 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a4 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState6 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref7 = new Ref();
                            ref7.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref7);
                            obj = ref7;
                        }
                        final Ref ref8 = (Ref) obj;
                        final String str111 = str9;
                        final boolean z11 = z4;
                        final int i24 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str110, 257, iM24056a4, modifierM19773a4, mutableState6, ref8, invalidationStrategyM24089a4, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i25) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i25, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState6.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a4.getOnObservedStateChange() == null && ref8.getValue() == CompositionSource.Unknown) {
                                    ref8.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i26 = 0; i26 < i4; i26++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i26) - i3;
                                    final boolean z12 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str112 = str111;
                                    boolean z13 = z11;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i27 = i26;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i28) {
                                            if ((i28 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i28, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z12) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str112 + i27, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i28 = i24;
                                    MotionCarouselKt.m24137a(i26, str112, z13, composableLambdaM16516e, composer2, ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i28 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    } else {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str112 = (String) mutableState2.getValue();
                            Modifier modifierM24290c5 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str113, String str114) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a5 = OnRemeasuredModifierKt.m19773a(modifierM24290c5, (Function1) objMo14909L5);
                            int iM24056a5 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a5 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState7 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref9 = new Ref();
                                ref9.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref9);
                                obj = ref9;
                            }
                            final Ref ref10 = (Ref) obj;
                            final String str113 = str9;
                            final boolean z12 = z4;
                            final int i25 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str112, 257, iM24056a5, modifierM19773a5, mutableState7, ref10, invalidationStrategyM24089a5, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i26) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i26, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState7.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a5.getOnObservedStateChange() == null && ref10.getValue() == CompositionSource.Unknown) {
                                        ref10.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i27 = 0; i27 < i4; i27++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i27) - i3;
                                        final boolean z13 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str114 = str113;
                                        boolean z14 = z12;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i28 = i27;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i29) {
                                                if ((i29 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i29, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z13) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str114 + i28, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i29 = i25;
                                        MotionCarouselKt.m24137a(i27, str114, z14, composableLambdaM16516e, composer2, ((i29 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i29 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str114 = (String) mutableState2.getValue();
                        Modifier modifierM24290c6 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str115, String str116) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a6 = OnRemeasuredModifierKt.m19773a(modifierM24290c6, (Function1) objMo14909L5);
                        int iM24056a6 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a6 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState8 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref11 = new Ref();
                            ref11.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref11);
                            obj = ref11;
                        }
                        final Ref ref12 = (Ref) obj;
                        final String str115 = str9;
                        final boolean z13 = z4;
                        final int i26 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str114, 257, iM24056a6, modifierM19773a6, mutableState8, ref12, invalidationStrategyM24089a6, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i27) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i27, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState8.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a6.getOnObservedStateChange() == null && ref12.getValue() == CompositionSource.Unknown) {
                                    ref12.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i28 = 0; i28 < i4; i28++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i28) - i3;
                                    final boolean z14 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str116 = str115;
                                    boolean z15 = z13;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i29 = i28;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i210) {
                                            if ((i210 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i210, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z14) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str116 + i29, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i210 = i26;
                                    MotionCarouselKt.m24137a(i28, str116, z15, composableLambdaM16516e, composer2, ((i210 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i210 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final boolean z14 = z5;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24153b(Composer composer2, int i27) {
                                MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z14, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m24153b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 3072;
                str4 = str;
                i11 = 16 & i6;
                if (i11 != 0) {
                    if ((i5 & 24576) == 0) {
                        str5 = str2;
                        if (composerMo14944y.mo14935p(str5)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i7 |= i12;
                    }
                    i13 = 32 & i6;
                    if (i13 != 0) {
                        i7 |= 196608;
                        str6 = str3;
                    } else {
                        str6 = str3;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(str6)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i7 |= i14;
                        }
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        i7 |= 1572864;
                        z3 = z2;
                    } else {
                        z3 = z2;
                        if ((i5 & 1572864) == 0) {
                            if (composerMo14944y.mo14938s(z3)) {
                                i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                    }
                    if ((128 & i6) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i7 |= i17;
                    }
                    i18 = i7;
                    if ((4793491 & i18) == 4793490) {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str116 = (String) mutableState2.getValue();
                            Modifier modifierM24290c7 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str117, String str118) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a7 = OnRemeasuredModifierKt.m19773a(modifierM24290c7, (Function1) objMo14909L5);
                            int iM24056a7 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a7 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState9 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref13 = new Ref();
                                ref13.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref13);
                                obj = ref13;
                            }
                            final Ref ref14 = (Ref) obj;
                            final String str117 = str9;
                            final boolean z15 = z4;
                            final int i27 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str116, 257, iM24056a7, modifierM19773a7, mutableState9, ref14, invalidationStrategyM24089a7, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i28) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i28, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState9.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a7.getOnObservedStateChange() == null && ref14.getValue() == CompositionSource.Unknown) {
                                        ref14.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i29 = 0; i29 < i4; i29++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i29) - i3;
                                        final boolean z16 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str118 = str117;
                                        boolean z17 = z15;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i210 = i29;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i211) {
                                                if ((i211 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i211, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z16) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str118 + i210, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i211 = i27;
                                        MotionCarouselKt.m24137a(i29, str118, z17, composableLambdaM16516e, composer2, ((i211 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str118 = (String) mutableState2.getValue();
                        Modifier modifierM24290c8 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str119, String str1110) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a8 = OnRemeasuredModifierKt.m19773a(modifierM24290c8, (Function1) objMo14909L5);
                        int iM24056a8 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a8 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState10 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref15 = new Ref();
                            ref15.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref15);
                            obj = ref15;
                        }
                        final Ref ref16 = (Ref) obj;
                        final String str119 = str9;
                        final boolean z16 = z4;
                        final int i28 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str118, 257, iM24056a8, modifierM19773a8, mutableState10, ref16, invalidationStrategyM24089a8, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i29) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i29, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState10.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a8.getOnObservedStateChange() == null && ref16.getValue() == CompositionSource.Unknown) {
                                    ref16.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i210 = 0; i210 < i4; i210++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i210) - i3;
                                    final boolean z17 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str1110 = str119;
                                    boolean z18 = z16;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i211 = i210;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i212) {
                                            if ((i212 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i212, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z17) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1110 + i211, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i212 = i28;
                                    MotionCarouselKt.m24137a(i210, str1110, z18, composableLambdaM16516e, composer2, ((i212 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i212 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    } else {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str1110 = (String) mutableState2.getValue();
                            Modifier modifierM24290c9 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str1111, String str1112) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a9 = OnRemeasuredModifierKt.m19773a(modifierM24290c9, (Function1) objMo14909L5);
                            int iM24056a9 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a9 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState11 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref17 = new Ref();
                                ref17.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref17);
                                obj = ref17;
                            }
                            final Ref ref18 = (Ref) obj;
                            final String str1111 = str9;
                            final boolean z17 = z4;
                            final int i29 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str1110, 257, iM24056a9, modifierM19773a9, mutableState11, ref18, invalidationStrategyM24089a9, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i210) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i210, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState11.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a9.getOnObservedStateChange() == null && ref18.getValue() == CompositionSource.Unknown) {
                                        ref18.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i211 = 0; i211 < i4; i211++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211) - i3;
                                        final boolean z18 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str1112 = str1111;
                                        boolean z19 = z17;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i212 = i211;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i213) {
                                                if ((i213 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i213, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z18) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1112 + i212, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i213 = i29;
                                        MotionCarouselKt.m24137a(i211, str1112, z19, composableLambdaM16516e, composer2, ((i213 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i213 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str1112 = (String) mutableState2.getValue();
                        Modifier modifierM24290c10 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str1113, String str1114) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a10 = OnRemeasuredModifierKt.m19773a(modifierM24290c10, (Function1) objMo14909L5);
                        int iM24056a10 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a10 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState12 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref19 = new Ref();
                            ref19.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref19);
                            obj = ref19;
                        }
                        final Ref ref110 = (Ref) obj;
                        final String str1113 = str9;
                        final boolean z18 = z4;
                        final int i210 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str1112, 257, iM24056a10, modifierM19773a10, mutableState12, ref110, invalidationStrategyM24089a10, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i211, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState12.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a10.getOnObservedStateChange() == null && ref110.getValue() == CompositionSource.Unknown) {
                                    ref110.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i212 = 0; i212 < i4; i212++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i212) - i3;
                                    final boolean z19 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str1114 = str1113;
                                    boolean z110 = z18;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i213 = i212;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i214) {
                                            if ((i214 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i214, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z19) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1114 + i213, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i214 = i210;
                                    MotionCarouselKt.m24137a(i212, str1114, z110, composableLambdaM16516e, composer2, ((i214 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i214 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final boolean z19 = z5;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24153b(Composer composer2, int i211) {
                                MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z19, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m24153b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                str5 = str2;
                i13 = 32 & i6;
                if (i13 != 0) {
                    i7 |= 196608;
                    str6 = str3;
                } else {
                    str6 = str3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(str6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                }
                if ((128 & i6) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                i18 = i7;
                if ((4793491 & i18) == 4793490) {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str1114 = (String) mutableState2.getValue();
                        Modifier modifierM24290c11 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str1115, String str1116) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a11 = OnRemeasuredModifierKt.m19773a(modifierM24290c11, (Function1) objMo14909L5);
                        int iM24056a11 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a11 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState13 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref111 = new Ref();
                            ref111.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref111);
                            obj = ref111;
                        }
                        final Ref ref112 = (Ref) obj;
                        final String str1115 = str9;
                        final boolean z110 = z4;
                        final int i211 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str1114, 257, iM24056a11, modifierM19773a11, mutableState13, ref112, invalidationStrategyM24089a11, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i212) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i212, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState13.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a11.getOnObservedStateChange() == null && ref112.getValue() == CompositionSource.Unknown) {
                                    ref112.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i213 = 0; i213 < i4; i213++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i213) - i3;
                                    final boolean z111 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str1116 = str1115;
                                    boolean z112 = z110;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i214 = i213;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i215) {
                                            if ((i215 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i215, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z111) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1116 + i214, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i215 = i211;
                                    MotionCarouselKt.m24137a(i213, str1116, z112, composableLambdaM16516e, composer2, ((i215 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i215 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1116 = (String) mutableState2.getValue();
                    Modifier modifierM24290c12 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1117, String str1118) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a12 = OnRemeasuredModifierKt.m19773a(modifierM24290c12, (Function1) objMo14909L5);
                    int iM24056a12 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a12 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState14 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref113 = new Ref();
                        ref113.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref113);
                        obj = ref113;
                    }
                    final Ref ref114 = (Ref) obj;
                    final String str1117 = str9;
                    final boolean z111 = z4;
                    final int i212 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1116, 257, iM24056a12, modifierM19773a12, mutableState14, ref114, invalidationStrategyM24089a12, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i213) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i213, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState14.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a12.getOnObservedStateChange() == null && ref114.getValue() == CompositionSource.Unknown) {
                                ref114.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i214 = 0; i214 < i4; i214++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i214) - i3;
                                final boolean z112 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1118 = str1117;
                                boolean z113 = z111;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i215 = i214;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i216) {
                                        if ((i216 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i216, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z112) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1118 + i215, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i216 = i212;
                                MotionCarouselKt.m24137a(i214, str1118, z113, composableLambdaM16516e, composer2, ((i216 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i216 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                } else {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str1118 = (String) mutableState2.getValue();
                        Modifier modifierM24290c13 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str1119, String str11110) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a13 = OnRemeasuredModifierKt.m19773a(modifierM24290c13, (Function1) objMo14909L5);
                        int iM24056a13 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a13 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState15 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref115 = new Ref();
                            ref115.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref115);
                            obj = ref115;
                        }
                        final Ref ref116 = (Ref) obj;
                        final String str1119 = str9;
                        final boolean z112 = z4;
                        final int i213 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str1118, 257, iM24056a13, modifierM19773a13, mutableState15, ref116, invalidationStrategyM24089a13, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i214) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i214, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState15.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a13.getOnObservedStateChange() == null && ref116.getValue() == CompositionSource.Unknown) {
                                    ref116.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i215 = 0; i215 < i4; i215++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i215) - i3;
                                    final boolean z113 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str11110 = str1119;
                                    boolean z114 = z112;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i216 = i215;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i217) {
                                            if ((i217 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i217, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z113) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11110 + i216, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i217 = i213;
                                    MotionCarouselKt.m24137a(i215, str11110, z114, composableLambdaM16516e, composer2, ((i217 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i217 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str11110 = (String) mutableState2.getValue();
                    Modifier modifierM24290c14 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str11111, String str11112) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a14 = OnRemeasuredModifierKt.m19773a(modifierM24290c14, (Function1) objMo14909L5);
                    int iM24056a14 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a14 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState16 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref117 = new Ref();
                        ref117.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref117);
                        obj = ref117;
                    }
                    final Ref ref118 = (Ref) obj;
                    final String str11111 = str9;
                    final boolean z113 = z4;
                    final int i214 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str11110, 257, iM24056a14, modifierM19773a14, mutableState16, ref118, invalidationStrategyM24089a14, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i215) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i215, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState16.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a14.getOnObservedStateChange() == null && ref118.getValue() == CompositionSource.Unknown) {
                                ref118.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i216 = 0; i216 < i4; i216++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i216) - i3;
                                final boolean z114 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str11112 = str11111;
                                boolean z115 = z113;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i217 = i216;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i218) {
                                        if ((i218 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i218, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z114) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11112 + i217, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i218 = i214;
                                MotionCarouselKt.m24137a(i216, str11112, z115, composableLambdaM16516e, composer2, ((i218 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i218 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final boolean z114 = z5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24153b(Composer composer2, int i215) {
                            MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z114, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m24153b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 384;
            i9 = i6 & 8;
            if (i9 != 0) {
                if ((i5 & 3072) == 0) {
                    str4 = str;
                    if (composerMo14944y.mo14935p(str4)) {
                        i10 = C13781a.f101803n;
                    } else {
                        i10 = 1024;
                    }
                    i7 |= i10;
                }
                i11 = 16 & i6;
                if (i11 != 0) {
                    if ((i5 & 24576) == 0) {
                        str5 = str2;
                        if (composerMo14944y.mo14935p(str5)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i7 |= i12;
                    }
                    i13 = 32 & i6;
                    if (i13 != 0) {
                        i7 |= 196608;
                        str6 = str3;
                    } else {
                        str6 = str3;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(str6)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i7 |= i14;
                        }
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        i7 |= 1572864;
                        z3 = z2;
                    } else {
                        z3 = z2;
                        if ((i5 & 1572864) == 0) {
                            if (composerMo14944y.mo14938s(z3)) {
                                i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                    }
                    if ((128 & i6) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i7 |= i17;
                    }
                    i18 = i7;
                    if ((4793491 & i18) == 4793490) {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str11112 = (String) mutableState2.getValue();
                            Modifier modifierM24290c15 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str11113, String str11114) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a15 = OnRemeasuredModifierKt.m19773a(modifierM24290c15, (Function1) objMo14909L5);
                            int iM24056a15 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a15 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState17 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref119 = new Ref();
                                ref119.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref119);
                                obj = ref119;
                            }
                            final Ref ref1110 = (Ref) obj;
                            final String str11113 = str9;
                            final boolean z115 = z4;
                            final int i215 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str11112, 257, iM24056a15, modifierM19773a15, mutableState17, ref1110, invalidationStrategyM24089a15, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i216) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i216, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState17.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a15.getOnObservedStateChange() == null && ref1110.getValue() == CompositionSource.Unknown) {
                                        ref1110.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i217 = 0; i217 < i4; i217++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i217) - i3;
                                        final boolean z116 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str11114 = str11113;
                                        boolean z117 = z115;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i218 = i217;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i219) {
                                                if ((i219 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i219, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z116) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11114 + i218, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i219 = i215;
                                        MotionCarouselKt.m24137a(i217, str11114, z117, composableLambdaM16516e, composer2, ((i219 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i219 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str11114 = (String) mutableState2.getValue();
                        Modifier modifierM24290c16 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str11115, String str11116) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a16 = OnRemeasuredModifierKt.m19773a(modifierM24290c16, (Function1) objMo14909L5);
                        int iM24056a16 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a16 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState18 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1111 = new Ref();
                            ref1111.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1111);
                            obj = ref1111;
                        }
                        final Ref ref1112 = (Ref) obj;
                        final String str11115 = str9;
                        final boolean z116 = z4;
                        final int i216 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str11114, 257, iM24056a16, modifierM19773a16, mutableState18, ref1112, invalidationStrategyM24089a16, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i217) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i217, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState18.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a16.getOnObservedStateChange() == null && ref1112.getValue() == CompositionSource.Unknown) {
                                    ref1112.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i218 = 0; i218 < i4; i218++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i218) - i3;
                                    final boolean z117 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str11116 = str11115;
                                    boolean z118 = z116;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i219 = i218;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2110) {
                                            if ((i2110 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2110, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z117) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11116 + i219, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2110 = i216;
                                    MotionCarouselKt.m24137a(i218, str11116, z118, composableLambdaM16516e, composer2, ((i2110 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2110 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    } else {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str11116 = (String) mutableState2.getValue();
                            Modifier modifierM24290c17 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str11117, String str11118) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a17 = OnRemeasuredModifierKt.m19773a(modifierM24290c17, (Function1) objMo14909L5);
                            int iM24056a17 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a17 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState19 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref1113 = new Ref();
                                ref1113.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref1113);
                                obj = ref1113;
                            }
                            final Ref ref1114 = (Ref) obj;
                            final String str11117 = str9;
                            final boolean z117 = z4;
                            final int i217 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str11116, 257, iM24056a17, modifierM19773a17, mutableState19, ref1114, invalidationStrategyM24089a17, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i218) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i218, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState19.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a17.getOnObservedStateChange() == null && ref1114.getValue() == CompositionSource.Unknown) {
                                        ref1114.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i219 = 0; i219 < i4; i219++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i219) - i3;
                                        final boolean z118 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str11118 = str11117;
                                        boolean z119 = z117;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i2110 = i219;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i2111) {
                                                if ((i2111 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i2111, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z118) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11118 + i2110, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i2111 = i217;
                                        MotionCarouselKt.m24137a(i219, str11118, z119, composableLambdaM16516e, composer2, ((i2111 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str11118 = (String) mutableState2.getValue();
                        Modifier modifierM24290c18 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str11119, String str111110) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a18 = OnRemeasuredModifierKt.m19773a(modifierM24290c18, (Function1) objMo14909L5);
                        int iM24056a18 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a18 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState110 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1115 = new Ref();
                            ref1115.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1115);
                            obj = ref1115;
                        }
                        final Ref ref1116 = (Ref) obj;
                        final String str11119 = str9;
                        final boolean z118 = z4;
                        final int i218 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str11118, 257, iM24056a18, modifierM19773a18, mutableState110, ref1116, invalidationStrategyM24089a18, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i219) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i219, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState110.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a18.getOnObservedStateChange() == null && ref1116.getValue() == CompositionSource.Unknown) {
                                    ref1116.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i2110 = 0; i2110 < i4; i2110++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2110) - i3;
                                    final boolean z119 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str111110 = str11119;
                                    boolean z1110 = z118;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i2111 = i2110;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2112) {
                                            if ((i2112 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2112, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z119) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111110 + i2111, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2112 = i218;
                                    MotionCarouselKt.m24137a(i2110, str111110, z1110, composableLambdaM16516e, composer2, ((i2112 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2112 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final boolean z119 = z5;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24153b(Composer composer2, int i219) {
                                MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z119, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m24153b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                str5 = str2;
                i13 = 32 & i6;
                if (i13 != 0) {
                    i7 |= 196608;
                    str6 = str3;
                } else {
                    str6 = str3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(str6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                }
                if ((128 & i6) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                i18 = i7;
                if ((4793491 & i18) == 4793490) {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str111110 = (String) mutableState2.getValue();
                        Modifier modifierM24290c19 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111111, String str111112) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a19 = OnRemeasuredModifierKt.m19773a(modifierM24290c19, (Function1) objMo14909L5);
                        int iM24056a19 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a19 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState111 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1117 = new Ref();
                            ref1117.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1117);
                            obj = ref1117;
                        }
                        final Ref ref1118 = (Ref) obj;
                        final String str111111 = str9;
                        final boolean z1110 = z4;
                        final int i219 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str111110, 257, iM24056a19, modifierM19773a19, mutableState111, ref1118, invalidationStrategyM24089a19, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2110) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i2110, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState111.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a19.getOnObservedStateChange() == null && ref1118.getValue() == CompositionSource.Unknown) {
                                    ref1118.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i2111 = 0; i2111 < i4; i2111++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111) - i3;
                                    final boolean z1111 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str111112 = str111111;
                                    boolean z1112 = z1110;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i2112 = i2111;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2113) {
                                            if ((i2113 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2113, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z1111) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111112 + i2112, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2113 = i219;
                                    MotionCarouselKt.m24137a(i2111, str111112, z1112, composableLambdaM16516e, composer2, ((i2113 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2113 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str111112 = (String) mutableState2.getValue();
                    Modifier modifierM24290c110 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str111113, String str111114) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a110 = OnRemeasuredModifierKt.m19773a(modifierM24290c110, (Function1) objMo14909L5);
                    int iM24056a110 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a110 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState112 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref1119 = new Ref();
                        ref1119.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref1119);
                        obj = ref1119;
                    }
                    final Ref ref11110 = (Ref) obj;
                    final String str111113 = str9;
                    final boolean z1111 = z4;
                    final int i2110 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str111112, 257, iM24056a110, modifierM19773a110, mutableState112, ref11110, invalidationStrategyM24089a110, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2111, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState112.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a110.getOnObservedStateChange() == null && ref11110.getValue() == CompositionSource.Unknown) {
                                ref11110.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2112 = 0; i2112 < i4; i2112++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2112) - i3;
                                final boolean z1112 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str111114 = str111113;
                                boolean z1113 = z1111;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2113 = i2112;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2114) {
                                        if ((i2114 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2114, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1112) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111114 + i2113, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2114 = i2110;
                                MotionCarouselKt.m24137a(i2112, str111114, z1113, composableLambdaM16516e, composer2, ((i2114 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2114 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                } else {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str111114 = (String) mutableState2.getValue();
                        Modifier modifierM24290c111 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111115, String str111116) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a111 = OnRemeasuredModifierKt.m19773a(modifierM24290c111, (Function1) objMo14909L5);
                        int iM24056a111 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a111 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState113 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref11111 = new Ref();
                            ref11111.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref11111);
                            obj = ref11111;
                        }
                        final Ref ref11112 = (Ref) obj;
                        final String str111115 = str9;
                        final boolean z1112 = z4;
                        final int i2111 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str111114, 257, iM24056a111, modifierM19773a111, mutableState113, ref11112, invalidationStrategyM24089a111, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2112) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i2112, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState113.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a111.getOnObservedStateChange() == null && ref11112.getValue() == CompositionSource.Unknown) {
                                    ref11112.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i2113 = 0; i2113 < i4; i2113++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2113) - i3;
                                    final boolean z1113 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str111116 = str111115;
                                    boolean z1114 = z1112;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i2114 = i2113;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2115) {
                                            if ((i2115 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2115, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z1113) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111116 + i2114, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2115 = i2111;
                                    MotionCarouselKt.m24137a(i2113, str111116, z1114, composableLambdaM16516e, composer2, ((i2115 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2115 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str111116 = (String) mutableState2.getValue();
                    Modifier modifierM24290c112 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str111117, String str111118) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a112 = OnRemeasuredModifierKt.m19773a(modifierM24290c112, (Function1) objMo14909L5);
                    int iM24056a112 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a112 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState114 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11113 = new Ref();
                        ref11113.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11113);
                        obj = ref11113;
                    }
                    final Ref ref11114 = (Ref) obj;
                    final String str111117 = str9;
                    final boolean z1113 = z4;
                    final int i2112 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str111116, 257, iM24056a112, modifierM19773a112, mutableState114, ref11114, invalidationStrategyM24089a112, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2113) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2113, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState114.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a112.getOnObservedStateChange() == null && ref11114.getValue() == CompositionSource.Unknown) {
                                ref11114.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2114 = 0; i2114 < i4; i2114++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2114) - i3;
                                final boolean z1114 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str111118 = str111117;
                                boolean z1115 = z1113;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2115 = i2114;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2116) {
                                        if ((i2116 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2116, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1114) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111118 + i2115, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2116 = i2112;
                                MotionCarouselKt.m24137a(i2114, str111118, z1115, composableLambdaM16516e, composer2, ((i2116 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2116 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final boolean z1114 = z5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24153b(Composer composer2, int i2113) {
                            MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z1114, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m24153b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            str4 = str;
            i11 = 16 & i6;
            if (i11 != 0) {
                if ((i5 & 24576) == 0) {
                    str5 = str2;
                    if (composerMo14944y.mo14935p(str5)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i7 |= i12;
                }
                i13 = 32 & i6;
                if (i13 != 0) {
                    i7 |= 196608;
                    str6 = str3;
                } else {
                    str6 = str3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(str6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                }
                if ((128 & i6) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                i18 = i7;
                if ((4793491 & i18) == 4793490) {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str111118 = (String) mutableState2.getValue();
                        Modifier modifierM24290c113 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111119, String str1111110) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a113 = OnRemeasuredModifierKt.m19773a(modifierM24290c113, (Function1) objMo14909L5);
                        int iM24056a113 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a113 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState115 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref11115 = new Ref();
                            ref11115.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref11115);
                            obj = ref11115;
                        }
                        final Ref ref11116 = (Ref) obj;
                        final String str111119 = str9;
                        final boolean z1115 = z4;
                        final int i2113 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str111118, 257, iM24056a113, modifierM19773a113, mutableState115, ref11116, invalidationStrategyM24089a113, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2114) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i2114, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState115.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a113.getOnObservedStateChange() == null && ref11116.getValue() == CompositionSource.Unknown) {
                                    ref11116.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i2115 = 0; i2115 < i4; i2115++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2115) - i3;
                                    final boolean z1116 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str1111110 = str111119;
                                    boolean z1117 = z1115;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i2116 = i2115;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2117) {
                                            if ((i2117 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2117, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z1116) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111110 + i2116, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2117 = i2113;
                                    MotionCarouselKt.m24137a(i2115, str1111110, z1117, composableLambdaM16516e, composer2, ((i2117 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2117 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111110 = (String) mutableState2.getValue();
                    Modifier modifierM24290c114 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111111, String str1111112) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a114 = OnRemeasuredModifierKt.m19773a(modifierM24290c114, (Function1) objMo14909L5);
                    int iM24056a114 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a114 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState116 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11117 = new Ref();
                        ref11117.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11117);
                        obj = ref11117;
                    }
                    final Ref ref11118 = (Ref) obj;
                    final String str1111111 = str9;
                    final boolean z1116 = z4;
                    final int i2114 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111110, 257, iM24056a114, modifierM19773a114, mutableState116, ref11118, invalidationStrategyM24089a114, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2115) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2115, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState116.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a114.getOnObservedStateChange() == null && ref11118.getValue() == CompositionSource.Unknown) {
                                ref11118.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2116 = 0; i2116 < i4; i2116++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2116) - i3;
                                final boolean z1117 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111112 = str1111111;
                                boolean z1118 = z1116;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2117 = i2116;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2118) {
                                        if ((i2118 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2118, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1117) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111112 + i2117, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2118 = i2114;
                                MotionCarouselKt.m24137a(i2116, str1111112, z1118, composableLambdaM16516e, composer2, ((i2118 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2118 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                } else {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str1111112 = (String) mutableState2.getValue();
                        Modifier modifierM24290c115 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str1111113, String str1111114) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a115 = OnRemeasuredModifierKt.m19773a(modifierM24290c115, (Function1) objMo14909L5);
                        int iM24056a115 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a115 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState117 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref11119 = new Ref();
                            ref11119.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref11119);
                            obj = ref11119;
                        }
                        final Ref ref111110 = (Ref) obj;
                        final String str1111113 = str9;
                        final boolean z1117 = z4;
                        final int i2115 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111112, 257, iM24056a115, modifierM19773a115, mutableState117, ref111110, invalidationStrategyM24089a115, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2116) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i2116, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState117.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a115.getOnObservedStateChange() == null && ref111110.getValue() == CompositionSource.Unknown) {
                                    ref111110.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i2117 = 0; i2117 < i4; i2117++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2117) - i3;
                                    final boolean z1118 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str1111114 = str1111113;
                                    boolean z1119 = z1117;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i2118 = i2117;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2119) {
                                            if ((i2119 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2119, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z1118) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111114 + i2118, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2119 = i2115;
                                    MotionCarouselKt.m24137a(i2117, str1111114, z1119, composableLambdaM16516e, composer2, ((i2119 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2119 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111114 = (String) mutableState2.getValue();
                    Modifier modifierM24290c116 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111115, String str1111116) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a116 = OnRemeasuredModifierKt.m19773a(modifierM24290c116, (Function1) objMo14909L5);
                    int iM24056a116 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a116 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState118 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref111111 = new Ref();
                        ref111111.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref111111);
                        obj = ref111111;
                    }
                    final Ref ref111112 = (Ref) obj;
                    final String str1111115 = str9;
                    final boolean z1118 = z4;
                    final int i2116 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111114, 257, iM24056a116, modifierM19773a116, mutableState118, ref111112, invalidationStrategyM24089a116, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2117) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2117, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState118.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a116.getOnObservedStateChange() == null && ref111112.getValue() == CompositionSource.Unknown) {
                                ref111112.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2118 = 0; i2118 < i4; i2118++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2118) - i3;
                                final boolean z1119 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111116 = str1111115;
                                boolean z11110 = z1118;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2119 = i2118;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i21110) {
                                        if ((i21110 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i21110, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1119) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111116 + i2119, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i21110 = i2116;
                                MotionCarouselKt.m24137a(i2118, str1111116, z11110, composableLambdaM16516e, composer2, ((i21110 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21110 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final boolean z1119 = z5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24153b(Composer composer2, int i2117) {
                            MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z1119, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m24153b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            str5 = str2;
            i13 = 32 & i6;
            if (i13 != 0) {
                i7 |= 196608;
                str6 = str3;
            } else {
                str6 = str3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(str6)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
            }
            if ((128 & i6) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
            i18 = i7;
            if ((4793491 & i18) == 4793490) {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111116 = (String) mutableState2.getValue();
                    Modifier modifierM24290c117 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111117, String str1111118) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a117 = OnRemeasuredModifierKt.m19773a(modifierM24290c117, (Function1) objMo14909L5);
                    int iM24056a117 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a117 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState119 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref111113 = new Ref();
                        ref111113.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref111113);
                        obj = ref111113;
                    }
                    final Ref ref111114 = (Ref) obj;
                    final String str1111117 = str9;
                    final boolean z11110 = z4;
                    final int i2117 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111116, 257, iM24056a117, modifierM19773a117, mutableState119, ref111114, invalidationStrategyM24089a117, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2118) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2118, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState119.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a117.getOnObservedStateChange() == null && ref111114.getValue() == CompositionSource.Unknown) {
                                ref111114.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2119 = 0; i2119 < i4; i2119++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2119) - i3;
                                final boolean z11111 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111118 = str1111117;
                                boolean z11112 = z11110;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i21110 = i2119;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i21111) {
                                        if ((i21111 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i21111, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z11111) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111118 + i21110, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i21111 = i2117;
                                MotionCarouselKt.m24137a(i2119, str1111118, z11112, composableLambdaM16516e, composer2, ((i21111 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str1111118 = (String) mutableState2.getValue();
                Modifier modifierM24290c118 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str1111119, String str11111110) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a118 = OnRemeasuredModifierKt.m19773a(modifierM24290c118, (Function1) objMo14909L5);
                int iM24056a118 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a118 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState1110 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref111115 = new Ref();
                    ref111115.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref111115);
                    obj = ref111115;
                }
                final Ref ref111116 = (Ref) obj;
                final String str1111119 = str9;
                final boolean z11111 = z4;
                final int i2118 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111118, 257, iM24056a118, modifierM19773a118, mutableState1110, ref111116, invalidationStrategyM24089a118, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2119) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i2119, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState1110.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a118.getOnObservedStateChange() == null && ref111116.getValue() == CompositionSource.Unknown) {
                            ref111116.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i21110 = 0; i21110 < i4; i21110++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21110) - i3;
                            final boolean z11112 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str11111110 = str1111119;
                            boolean z11113 = z11111;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i21111 = i21110;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i21112) {
                                    if ((i21112 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i21112, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z11112) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111110 + i21111, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i21112 = i2118;
                            MotionCarouselKt.m24137a(i21110, str11111110, z11113, composableLambdaM16516e, composer2, ((i21112 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21112 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            } else {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str11111110 = (String) mutableState2.getValue();
                    Modifier modifierM24290c119 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str11111111, String str11111112) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a119 = OnRemeasuredModifierKt.m19773a(modifierM24290c119, (Function1) objMo14909L5);
                    int iM24056a119 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a119 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState1111 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref111117 = new Ref();
                        ref111117.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref111117);
                        obj = ref111117;
                    }
                    final Ref ref111118 = (Ref) obj;
                    final String str11111111 = str9;
                    final boolean z11112 = z4;
                    final int i2119 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111110, 257, iM24056a119, modifierM19773a119, mutableState1111, ref111118, invalidationStrategyM24089a119, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21110) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i21110, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState1111.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a119.getOnObservedStateChange() == null && ref111118.getValue() == CompositionSource.Unknown) {
                                ref111118.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i21111 = 0; i21111 < i4; i21111++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21111) - i3;
                                final boolean z11113 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str11111112 = str11111111;
                                boolean z11114 = z11112;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i21112 = i21111;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i21113) {
                                        if ((i21113 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i21113, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z11113) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111112 + i21112, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i21113 = i2119;
                                MotionCarouselKt.m24137a(i21111, str11111112, z11114, composableLambdaM16516e, composer2, ((i21113 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21113 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str11111112 = (String) mutableState2.getValue();
                Modifier modifierM24290c1110 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str11111113, String str11111114) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a1110 = OnRemeasuredModifierKt.m19773a(modifierM24290c1110, (Function1) objMo14909L5);
                int iM24056a1110 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a1110 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState1112 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref111119 = new Ref();
                    ref111119.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref111119);
                    obj = ref111119;
                }
                final Ref ref1111110 = (Ref) obj;
                final String str11111113 = str9;
                final boolean z11113 = z4;
                final int i21110 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111112, 257, iM24056a1110, modifierM19773a1110, mutableState1112, ref1111110, invalidationStrategyM24089a1110, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21111) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i21111, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState1112.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a1110.getOnObservedStateChange() == null && ref1111110.getValue() == CompositionSource.Unknown) {
                            ref1111110.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i21112 = 0; i21112 < i4; i21112++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21112) - i3;
                            final boolean z11114 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str11111114 = str11111113;
                            boolean z11115 = z11113;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i21113 = i21112;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i21114) {
                                    if ((i21114 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i21114, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z11114) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111114 + i21113, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i21114 = i21110;
                            MotionCarouselKt.m24137a(i21112, str11111114, z11115, composableLambdaM16516e, composer2, ((i21114 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21114 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final boolean z11114 = z5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24153b(Composer composer2, int i21111) {
                        MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z11114, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m24153b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 48;
        if ((4 & i6) != 0) {
            if ((i5 & 384) == 0) {
                if (composerMo14944y.mo14940u(i4)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i7 |= i8;
            }
            i9 = i6 & 8;
            if (i9 != 0) {
                if ((i5 & 3072) == 0) {
                    str4 = str;
                    if (composerMo14944y.mo14935p(str4)) {
                        i10 = C13781a.f101803n;
                    } else {
                        i10 = 1024;
                    }
                    i7 |= i10;
                }
                i11 = 16 & i6;
                if (i11 != 0) {
                    if ((i5 & 24576) == 0) {
                        str5 = str2;
                        if (composerMo14944y.mo14935p(str5)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i12 = Segment.SIZE;
                        }
                        i7 |= i12;
                    }
                    i13 = 32 & i6;
                    if (i13 != 0) {
                        i7 |= 196608;
                        str6 = str3;
                    } else {
                        str6 = str3;
                        if ((i5 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(str6)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i7 |= i14;
                        }
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        i7 |= 1572864;
                        z3 = z2;
                    } else {
                        z3 = z2;
                        if ((i5 & 1572864) == 0) {
                            if (composerMo14944y.mo14938s(z3)) {
                                i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i16 = 524288;
                            }
                            i7 |= i16;
                        }
                    }
                    if ((128 & i6) != 0) {
                        i7 |= 12582912;
                    } else if ((i5 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i7 |= i17;
                    }
                    i18 = i7;
                    if ((4793491 & i18) == 4793490) {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str11111114 = (String) mutableState2.getValue();
                            Modifier modifierM24290c1111 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str11111115, String str11111116) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a1111 = OnRemeasuredModifierKt.m19773a(modifierM24290c1111, (Function1) objMo14909L5);
                            int iM24056a1111 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a1111 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState1113 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref1111111 = new Ref();
                                ref1111111.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref1111111);
                                obj = ref1111111;
                            }
                            final Ref ref1111112 = (Ref) obj;
                            final String str11111115 = str9;
                            final boolean z11115 = z4;
                            final int i21111 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111114, 257, iM24056a1111, modifierM19773a1111, mutableState1113, ref1111112, invalidationStrategyM24089a1111, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21112) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i21112, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState1113.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a1111.getOnObservedStateChange() == null && ref1111112.getValue() == CompositionSource.Unknown) {
                                        ref1111112.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i21113 = 0; i21113 < i4; i21113++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21113) - i3;
                                        final boolean z11116 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str11111116 = str11111115;
                                        boolean z11117 = z11115;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i21114 = i21113;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i21115) {
                                                if ((i21115 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i21115, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z11116) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111116 + i21114, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i21115 = i21111;
                                        MotionCarouselKt.m24137a(i21113, str11111116, z11117, composableLambdaM16516e, composer2, ((i21115 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21115 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str11111116 = (String) mutableState2.getValue();
                        Modifier modifierM24290c1112 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str11111117, String str11111118) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a1112 = OnRemeasuredModifierKt.m19773a(modifierM24290c1112, (Function1) objMo14909L5);
                        int iM24056a1112 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a1112 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState1114 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1111113 = new Ref();
                            ref1111113.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1111113);
                            obj = ref1111113;
                        }
                        final Ref ref1111114 = (Ref) obj;
                        final String str11111117 = str9;
                        final boolean z11116 = z4;
                        final int i21112 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111116, 257, iM24056a1112, modifierM19773a1112, mutableState1114, ref1111114, invalidationStrategyM24089a1112, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21113) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i21113, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState1114.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a1112.getOnObservedStateChange() == null && ref1111114.getValue() == CompositionSource.Unknown) {
                                    ref1111114.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i21114 = 0; i21114 < i4; i21114++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21114) - i3;
                                    final boolean z11117 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str11111118 = str11111117;
                                    boolean z11118 = z11116;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i21115 = i21114;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i21116) {
                                            if ((i21116 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i21116, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z11117) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111118 + i21115, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i21116 = i21112;
                                    MotionCarouselKt.m24137a(i21114, str11111118, z11118, composableLambdaM16516e, composer2, ((i21116 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21116 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    } else {
                        if (i9 != 0) {
                            str7 = ToolBar.BACKWARD;
                        } else {
                            str7 = str4;
                        }
                        if (i11 != 0) {
                            str8 = ToolBar.FORWARD;
                        } else {
                            str8 = str5;
                        }
                        if (i13 != 0) {
                            str9 = "slot";
                        } else {
                            str9 = str6;
                        }
                        if (i15 != 0) {
                            z3 = false;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                        }
                        stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableFloatState = (MutableFloatState) objMo14909L;
                        carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                        fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        mutableState = (MutableState) objMo14909L2;
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == companion.m14946a()) {
                            objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableIntState = (MutableIntState) objMo14909L3;
                        if (m24142f(mutableIntState) == 0) {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            z6 = true;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        } else {
                            str10 = "start";
                            i19 = i18;
                            z4 = z3;
                            r2 = 1;
                            z6 = true;
                            if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                            } else {
                                str9 = str9;
                                i20 = 2;
                                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                            }
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            mutableState2 = (MutableState) objMo14909L4;
                            if (fMo15227c < 0.0f) {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            } else {
                                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                                mutableState2.setValue(str8);
                            }
                            composerMo14944y.mo14936q(1162062662);
                            if (!carouselSwipeableStateM24295h.m24339x()) {
                                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    } else {
                                        composerMo14944y.mo14936q(1665103342);
                                        composerMo14944y.mo14933n();
                                    }
                                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                                m24143g(mutableIntState, m24141e(mutableState).getIndex());
                            }
                            composerMo14944y.mo14933n();
                            String str11111118 = (String) mutableState2.getValue();
                            Modifier modifierM24290c1113 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                                @Override // kotlin.jvm.functions.Function2
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final ThresholdConfig invoke(String str11111119, String str111111110) {
                                    return new FractionalThreshold(0.3f);
                                }
                            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == companion.m14946a()) {
                                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24151b(long j3) {
                                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m24151b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            Modifier modifierM19773a1113 = OnRemeasuredModifierKt.m19773a(modifierM24290c1113, (Function1) objMo14909L5);
                            int iM24056a1113 = DebugFlags.INSTANCE.m24056a();
                            final InvalidationStrategy invalidationStrategyM24089a1113 = InvalidationStrategy.INSTANCE.m24089a();
                            objMo14909L6 = composerMo14944y.mo14909L();
                            if (objMo14909L6 == companion.m14946a()) {
                                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                                composerMo14944y.mo14902E(objMo14909L6);
                            }
                            final MutableState mutableState1115 = (MutableState) objMo14909L6;
                            objMo14909L7 = composerMo14944y.mo14909L();
                            obj = objMo14909L7;
                            if (objMo14909L7 == companion.m14946a()) {
                                Ref ref1111115 = new Ref();
                                ref1111115.m20724b(CompositionSource.Unknown);
                                composerMo14944y.mo14902E(ref1111115);
                                obj = ref1111115;
                            }
                            final Ref ref1111116 = (Ref) obj;
                            final String str11111119 = str9;
                            final boolean z11117 = z4;
                            final int i21113 = i19;
                            MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111118, 257, iM24056a1113, modifierM19773a1113, mutableState1115, ref1111116, invalidationStrategyM24089a1113, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21114) {
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-23317463, i21114, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                    }
                                    mutableState1115.setValue(Unit.f175455a);
                                    if (invalidationStrategyM24089a1113.getOnObservedStateChange() == null && ref1111116.getValue() == CompositionSource.Unknown) {
                                        ref1111116.m20724b(CompositionSource.Content);
                                    }
                                    composer2.mo14936q(-1854403913);
                                    composer2.mo14936q(1187106508);
                                    for (int i21115 = 0; i21115 < i4; i21115++) {
                                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21115) - i3;
                                        final boolean z11118 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                        final String str111111110 = str11111119;
                                        boolean z11119 = z11117;
                                        final androidx.compose.runtime.State state = stateM24147k;
                                        final int i21116 = i21115;
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m24152b(Composer composer3, int i21117) {
                                                if ((i21117 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-2020349941, i21117, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                                }
                                                if (z11118) {
                                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                        composer3.mo14936q(-2023112919);
                                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111110 + i21116, composer3, 0)).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    } else {
                                                        composer3.mo14936q(-2022913031);
                                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                        composer3.mo14933n();
                                                    }
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        int i21117 = i21113;
                                        MotionCarouselKt.m24137a(i21115, str111111110, z11119, composableLambdaM16516e, composer2, ((i21117 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21117 >> 12) & 896));
                                    }
                                    composer2.mo14933n();
                                    composer2.mo14933n();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z5 = z4;
                            str11 = str8;
                            str12 = str7;
                            str13 = str9;
                        }
                        i20 = 2;
                        r2 = z6;
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str111111110 = (String) mutableState2.getValue();
                        Modifier modifierM24290c1114 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111111111, String str111111112) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a1114 = OnRemeasuredModifierKt.m19773a(modifierM24290c1114, (Function1) objMo14909L5);
                        int iM24056a1114 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a1114 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState1116 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1111117 = new Ref();
                            ref1111117.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1111117);
                            obj = ref1111117;
                        }
                        final Ref ref1111118 = (Ref) obj;
                        final String str111111111 = str9;
                        final boolean z11118 = z4;
                        final int i21114 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111110, 257, iM24056a1114, modifierM19773a1114, mutableState1116, ref1111118, invalidationStrategyM24089a1114, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21115) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i21115, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState1116.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a1114.getOnObservedStateChange() == null && ref1111118.getValue() == CompositionSource.Unknown) {
                                    ref1111118.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i21116 = 0; i21116 < i4; i21116++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21116) - i3;
                                    final boolean z11119 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str111111112 = str111111111;
                                    boolean z111110 = z11118;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i21117 = i21116;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i21118) {
                                            if ((i21118 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i21118, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z11119) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111112 + i21117, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i21118 = i21114;
                                    MotionCarouselKt.m24137a(i21116, str111111112, z111110, composableLambdaM16516e, composer2, ((i21118 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21118 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final boolean z11119 = z5;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24153b(Composer composer2, int i21115) {
                                MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z11119, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m24153b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i7 |= 24576;
                str5 = str2;
                i13 = 32 & i6;
                if (i13 != 0) {
                    i7 |= 196608;
                    str6 = str3;
                } else {
                    str6 = str3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(str6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                }
                if ((128 & i6) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                i18 = i7;
                if ((4793491 & i18) == 4793490) {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str111111112 = (String) mutableState2.getValue();
                        Modifier modifierM24290c1115 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111111113, String str111111114) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a1115 = OnRemeasuredModifierKt.m19773a(modifierM24290c1115, (Function1) objMo14909L5);
                        int iM24056a1115 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a1115 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState1117 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1111119 = new Ref();
                            ref1111119.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1111119);
                            obj = ref1111119;
                        }
                        final Ref ref11111110 = (Ref) obj;
                        final String str111111113 = str9;
                        final boolean z111110 = z4;
                        final int i21115 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111112, 257, iM24056a1115, modifierM19773a1115, mutableState1117, ref11111110, invalidationStrategyM24089a1115, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21116) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i21116, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState1117.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a1115.getOnObservedStateChange() == null && ref11111110.getValue() == CompositionSource.Unknown) {
                                    ref11111110.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i21117 = 0; i21117 < i4; i21117++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21117) - i3;
                                    final boolean z111111 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str111111114 = str111111113;
                                    boolean z111112 = z111110;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i21118 = i21117;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i21119) {
                                            if ((i21119 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i21119, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z111111) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111114 + i21118, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i21119 = i21115;
                                    MotionCarouselKt.m24137a(i21117, str111111114, z111112, composableLambdaM16516e, composer2, ((i21119 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21119 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str111111114 = (String) mutableState2.getValue();
                    Modifier modifierM24290c1116 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str111111115, String str111111116) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a1116 = OnRemeasuredModifierKt.m19773a(modifierM24290c1116, (Function1) objMo14909L5);
                    int iM24056a1116 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a1116 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState1118 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11111111 = new Ref();
                        ref11111111.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11111111);
                        obj = ref11111111;
                    }
                    final Ref ref11111112 = (Ref) obj;
                    final String str111111115 = str9;
                    final boolean z111111 = z4;
                    final int i21116 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111114, 257, iM24056a1116, modifierM19773a1116, mutableState1118, ref11111112, invalidationStrategyM24089a1116, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21117) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i21117, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState1118.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a1116.getOnObservedStateChange() == null && ref11111112.getValue() == CompositionSource.Unknown) {
                                ref11111112.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i21118 = 0; i21118 < i4; i21118++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21118) - i3;
                                final boolean z111112 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str111111116 = str111111115;
                                boolean z111113 = z111111;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i21119 = i21118;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i211110) {
                                        if ((i211110 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i211110, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z111112) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111116 + i21119, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i211110 = i21116;
                                MotionCarouselKt.m24137a(i21118, str111111116, z111113, composableLambdaM16516e, composer2, ((i211110 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211110 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                } else {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str111111116 = (String) mutableState2.getValue();
                        Modifier modifierM24290c1117 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111111117, String str111111118) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a1117 = OnRemeasuredModifierKt.m19773a(modifierM24290c1117, (Function1) objMo14909L5);
                        int iM24056a1117 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a1117 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState1119 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref11111113 = new Ref();
                            ref11111113.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref11111113);
                            obj = ref11111113;
                        }
                        final Ref ref11111114 = (Ref) obj;
                        final String str111111117 = str9;
                        final boolean z111112 = z4;
                        final int i21117 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111116, 257, iM24056a1117, modifierM19773a1117, mutableState1119, ref11111114, invalidationStrategyM24089a1117, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21118) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i21118, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState1119.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a1117.getOnObservedStateChange() == null && ref11111114.getValue() == CompositionSource.Unknown) {
                                    ref11111114.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i21119 = 0; i21119 < i4; i21119++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21119) - i3;
                                    final boolean z111113 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str111111118 = str111111117;
                                    boolean z111114 = z111112;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i211110 = i21119;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i211111) {
                                            if ((i211111 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i211111, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z111113) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111118 + i211110, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i211111 = i21117;
                                    MotionCarouselKt.m24137a(i21119, str111111118, z111114, composableLambdaM16516e, composer2, ((i211111 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211111 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str111111118 = (String) mutableState2.getValue();
                    Modifier modifierM24290c1118 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str111111119, String str1111111110) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a1118 = OnRemeasuredModifierKt.m19773a(modifierM24290c1118, (Function1) objMo14909L5);
                    int iM24056a1118 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a1118 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState11110 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11111115 = new Ref();
                        ref11111115.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11111115);
                        obj = ref11111115;
                    }
                    final Ref ref11111116 = (Ref) obj;
                    final String str111111119 = str9;
                    final boolean z111113 = z4;
                    final int i21118 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111118, 257, iM24056a1118, modifierM19773a1118, mutableState11110, ref11111116, invalidationStrategyM24089a1118, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21119) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i21119, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState11110.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a1118.getOnObservedStateChange() == null && ref11111116.getValue() == CompositionSource.Unknown) {
                                ref11111116.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i211110 = 0; i211110 < i4; i211110++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211110) - i3;
                                final boolean z111114 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111111110 = str111111119;
                                boolean z111115 = z111113;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i211111 = i211110;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i211112) {
                                        if ((i211112 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i211112, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z111114) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111110 + i211111, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i211112 = i21118;
                                MotionCarouselKt.m24137a(i211110, str1111111110, z111115, composableLambdaM16516e, composer2, ((i211112 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211112 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final boolean z111114 = z5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24153b(Composer composer2, int i21119) {
                            MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z111114, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m24153b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 3072;
            str4 = str;
            i11 = 16 & i6;
            if (i11 != 0) {
                if ((i5 & 24576) == 0) {
                    str5 = str2;
                    if (composerMo14944y.mo14935p(str5)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i7 |= i12;
                }
                i13 = 32 & i6;
                if (i13 != 0) {
                    i7 |= 196608;
                    str6 = str3;
                } else {
                    str6 = str3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(str6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                }
                if ((128 & i6) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                i18 = i7;
                if ((4793491 & i18) == 4793490) {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str1111111110 = (String) mutableState2.getValue();
                        Modifier modifierM24290c1119 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str1111111111, String str1111111112) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a1119 = OnRemeasuredModifierKt.m19773a(modifierM24290c1119, (Function1) objMo14909L5);
                        int iM24056a1119 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a1119 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState11111 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref11111117 = new Ref();
                            ref11111117.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref11111117);
                            obj = ref11111117;
                        }
                        final Ref ref11111118 = (Ref) obj;
                        final String str1111111111 = str9;
                        final boolean z111115 = z4;
                        final int i21119 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111110, 257, iM24056a1119, modifierM19773a1119, mutableState11111, ref11111118, invalidationStrategyM24089a1119, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211110) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i211110, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState11111.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a1119.getOnObservedStateChange() == null && ref11111118.getValue() == CompositionSource.Unknown) {
                                    ref11111118.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i211111 = 0; i211111 < i4; i211111++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211111) - i3;
                                    final boolean z111116 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str1111111112 = str1111111111;
                                    boolean z111117 = z111115;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i211112 = i211111;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i211113) {
                                            if ((i211113 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i211113, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z111116) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111112 + i211112, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i211113 = i21119;
                                    MotionCarouselKt.m24137a(i211111, str1111111112, z111117, composableLambdaM16516e, composer2, ((i211113 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211113 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111111112 = (String) mutableState2.getValue();
                    Modifier modifierM24290c11110 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111111113, String str1111111114) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a11110 = OnRemeasuredModifierKt.m19773a(modifierM24290c11110, (Function1) objMo14909L5);
                    int iM24056a11110 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a11110 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState11112 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11111119 = new Ref();
                        ref11111119.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11111119);
                        obj = ref11111119;
                    }
                    final Ref ref111111110 = (Ref) obj;
                    final String str1111111113 = str9;
                    final boolean z111116 = z4;
                    final int i211110 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111112, 257, iM24056a11110, modifierM19773a11110, mutableState11112, ref111111110, invalidationStrategyM24089a11110, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211111) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i211111, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState11112.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a11110.getOnObservedStateChange() == null && ref111111110.getValue() == CompositionSource.Unknown) {
                                ref111111110.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i211112 = 0; i211112 < i4; i211112++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211112) - i3;
                                final boolean z111117 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111111114 = str1111111113;
                                boolean z111118 = z111116;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i211113 = i211112;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i211114) {
                                        if ((i211114 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i211114, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z111117) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111114 + i211113, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i211114 = i211110;
                                MotionCarouselKt.m24137a(i211112, str1111111114, z111118, composableLambdaM16516e, composer2, ((i211114 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211114 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                } else {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str1111111114 = (String) mutableState2.getValue();
                        Modifier modifierM24290c11111 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str1111111115, String str1111111116) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a11111 = OnRemeasuredModifierKt.m19773a(modifierM24290c11111, (Function1) objMo14909L5);
                        int iM24056a11111 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a11111 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState11113 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref111111111 = new Ref();
                            ref111111111.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref111111111);
                            obj = ref111111111;
                        }
                        final Ref ref111111112 = (Ref) obj;
                        final String str1111111115 = str9;
                        final boolean z111117 = z4;
                        final int i211111 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111114, 257, iM24056a11111, modifierM19773a11111, mutableState11113, ref111111112, invalidationStrategyM24089a11111, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211112) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i211112, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState11113.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a11111.getOnObservedStateChange() == null && ref111111112.getValue() == CompositionSource.Unknown) {
                                    ref111111112.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i211113 = 0; i211113 < i4; i211113++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211113) - i3;
                                    final boolean z111118 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str1111111116 = str1111111115;
                                    boolean z111119 = z111117;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i211114 = i211113;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i211115) {
                                            if ((i211115 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i211115, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z111118) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111116 + i211114, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i211115 = i211111;
                                    MotionCarouselKt.m24137a(i211113, str1111111116, z111119, composableLambdaM16516e, composer2, ((i211115 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211115 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111111116 = (String) mutableState2.getValue();
                    Modifier modifierM24290c11112 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111111117, String str1111111118) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a11112 = OnRemeasuredModifierKt.m19773a(modifierM24290c11112, (Function1) objMo14909L5);
                    int iM24056a11112 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a11112 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState11114 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref111111113 = new Ref();
                        ref111111113.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref111111113);
                        obj = ref111111113;
                    }
                    final Ref ref111111114 = (Ref) obj;
                    final String str1111111117 = str9;
                    final boolean z111118 = z4;
                    final int i211112 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111116, 257, iM24056a11112, modifierM19773a11112, mutableState11114, ref111111114, invalidationStrategyM24089a11112, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211113) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i211113, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState11114.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a11112.getOnObservedStateChange() == null && ref111111114.getValue() == CompositionSource.Unknown) {
                                ref111111114.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i211114 = 0; i211114 < i4; i211114++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211114) - i3;
                                final boolean z111119 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111111118 = str1111111117;
                                boolean z1111110 = z111118;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i211115 = i211114;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i211116) {
                                        if ((i211116 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i211116, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z111119) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111118 + i211115, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i211116 = i211112;
                                MotionCarouselKt.m24137a(i211114, str1111111118, z1111110, composableLambdaM16516e, composer2, ((i211116 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211116 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final boolean z111119 = z5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24153b(Composer composer2, int i211113) {
                            MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z111119, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m24153b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            str5 = str2;
            i13 = 32 & i6;
            if (i13 != 0) {
                i7 |= 196608;
                str6 = str3;
            } else {
                str6 = str3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(str6)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
            }
            if ((128 & i6) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
            i18 = i7;
            if ((4793491 & i18) == 4793490) {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111111118 = (String) mutableState2.getValue();
                    Modifier modifierM24290c11113 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111111119, String str11111111110) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a11113 = OnRemeasuredModifierKt.m19773a(modifierM24290c11113, (Function1) objMo14909L5);
                    int iM24056a11113 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a11113 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState11115 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref111111115 = new Ref();
                        ref111111115.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref111111115);
                        obj = ref111111115;
                    }
                    final Ref ref111111116 = (Ref) obj;
                    final String str1111111119 = str9;
                    final boolean z1111110 = z4;
                    final int i211113 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111118, 257, iM24056a11113, modifierM19773a11113, mutableState11115, ref111111116, invalidationStrategyM24089a11113, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211114) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i211114, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState11115.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a11113.getOnObservedStateChange() == null && ref111111116.getValue() == CompositionSource.Unknown) {
                                ref111111116.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i211115 = 0; i211115 < i4; i211115++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211115) - i3;
                                final boolean z1111111 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str11111111110 = str1111111119;
                                boolean z1111112 = z1111110;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i211116 = i211115;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i211117) {
                                        if ((i211117 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i211117, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1111111) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111110 + i211116, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i211117 = i211113;
                                MotionCarouselKt.m24137a(i211115, str11111111110, z1111112, composableLambdaM16516e, composer2, ((i211117 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211117 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str11111111110 = (String) mutableState2.getValue();
                Modifier modifierM24290c11114 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str11111111111, String str11111111112) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a11114 = OnRemeasuredModifierKt.m19773a(modifierM24290c11114, (Function1) objMo14909L5);
                int iM24056a11114 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a11114 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState11116 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref111111117 = new Ref();
                    ref111111117.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref111111117);
                    obj = ref111111117;
                }
                final Ref ref111111118 = (Ref) obj;
                final String str11111111111 = str9;
                final boolean z1111111 = z4;
                final int i211114 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111110, 257, iM24056a11114, modifierM19773a11114, mutableState11116, ref111111118, invalidationStrategyM24089a11114, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211115) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i211115, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState11116.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a11114.getOnObservedStateChange() == null && ref111111118.getValue() == CompositionSource.Unknown) {
                            ref111111118.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i211116 = 0; i211116 < i4; i211116++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211116) - i3;
                            final boolean z1111112 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str11111111112 = str11111111111;
                            boolean z1111113 = z1111111;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i211117 = i211116;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i211118) {
                                    if ((i211118 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i211118, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z1111112) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111112 + i211117, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i211118 = i211114;
                            MotionCarouselKt.m24137a(i211116, str11111111112, z1111113, composableLambdaM16516e, composer2, ((i211118 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211118 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            } else {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str11111111112 = (String) mutableState2.getValue();
                    Modifier modifierM24290c11115 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str11111111113, String str11111111114) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a11115 = OnRemeasuredModifierKt.m19773a(modifierM24290c11115, (Function1) objMo14909L5);
                    int iM24056a11115 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a11115 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState11117 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref111111119 = new Ref();
                        ref111111119.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref111111119);
                        obj = ref111111119;
                    }
                    final Ref ref1111111110 = (Ref) obj;
                    final String str11111111113 = str9;
                    final boolean z1111112 = z4;
                    final int i211115 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111112, 257, iM24056a11115, modifierM19773a11115, mutableState11117, ref1111111110, invalidationStrategyM24089a11115, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211116) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i211116, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState11117.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a11115.getOnObservedStateChange() == null && ref1111111110.getValue() == CompositionSource.Unknown) {
                                ref1111111110.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i211117 = 0; i211117 < i4; i211117++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211117) - i3;
                                final boolean z1111113 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str11111111114 = str11111111113;
                                boolean z1111114 = z1111112;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i211118 = i211117;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i211119) {
                                        if ((i211119 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i211119, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1111113) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111114 + i211118, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i211119 = i211115;
                                MotionCarouselKt.m24137a(i211117, str11111111114, z1111114, composableLambdaM16516e, composer2, ((i211119 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i211119 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str11111111114 = (String) mutableState2.getValue();
                Modifier modifierM24290c11116 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str11111111115, String str11111111116) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a11116 = OnRemeasuredModifierKt.m19773a(modifierM24290c11116, (Function1) objMo14909L5);
                int iM24056a11116 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a11116 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState11118 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref1111111111 = new Ref();
                    ref1111111111.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref1111111111);
                    obj = ref1111111111;
                }
                final Ref ref1111111112 = (Ref) obj;
                final String str11111111115 = str9;
                final boolean z1111113 = z4;
                final int i211116 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111114, 257, iM24056a11116, modifierM19773a11116, mutableState11118, ref1111111112, invalidationStrategyM24089a11116, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211117) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i211117, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState11118.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a11116.getOnObservedStateChange() == null && ref1111111112.getValue() == CompositionSource.Unknown) {
                            ref1111111112.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i211118 = 0; i211118 < i4; i211118++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211118) - i3;
                            final boolean z1111114 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str11111111116 = str11111111115;
                            boolean z1111115 = z1111113;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i211119 = i211118;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i2111110) {
                                    if ((i2111110 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i2111110, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z1111114) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111116 + i211119, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i2111110 = i211116;
                            MotionCarouselKt.m24137a(i211118, str11111111116, z1111115, composableLambdaM16516e, composer2, ((i2111110 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111110 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final boolean z1111114 = z5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24153b(Composer composer2, int i211117) {
                        MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z1111114, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m24153b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        i9 = i6 & 8;
        if (i9 != 0) {
            if ((i5 & 3072) == 0) {
                str4 = str;
                if (composerMo14944y.mo14935p(str4)) {
                    i10 = C13781a.f101803n;
                } else {
                    i10 = 1024;
                }
                i7 |= i10;
            }
            i11 = 16 & i6;
            if (i11 != 0) {
                if ((i5 & 24576) == 0) {
                    str5 = str2;
                    if (composerMo14944y.mo14935p(str5)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i12 = Segment.SIZE;
                    }
                    i7 |= i12;
                }
                i13 = 32 & i6;
                if (i13 != 0) {
                    i7 |= 196608;
                    str6 = str3;
                } else {
                    str6 = str3;
                    if ((i5 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(str6)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    z3 = z2;
                } else {
                    z3 = z2;
                    if ((i5 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z3)) {
                            i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i16 = 524288;
                        }
                        i7 |= i16;
                    }
                }
                if ((128 & i6) != 0) {
                    i7 |= 12582912;
                } else if ((i5 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i7 |= i17;
                }
                i18 = i7;
                if ((4793491 & i18) == 4793490) {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str11111111116 = (String) mutableState2.getValue();
                        Modifier modifierM24290c11117 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str11111111117, String str11111111118) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a11117 = OnRemeasuredModifierKt.m19773a(modifierM24290c11117, (Function1) objMo14909L5);
                        int iM24056a11117 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a11117 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState11119 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1111111113 = new Ref();
                            ref1111111113.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1111111113);
                            obj = ref1111111113;
                        }
                        final Ref ref1111111114 = (Ref) obj;
                        final String str11111111117 = str9;
                        final boolean z1111115 = z4;
                        final int i211117 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111116, 257, iM24056a11117, modifierM19773a11117, mutableState11119, ref1111111114, invalidationStrategyM24089a11117, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211118) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i211118, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState11119.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a11117.getOnObservedStateChange() == null && ref1111111114.getValue() == CompositionSource.Unknown) {
                                    ref1111111114.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i211119 = 0; i211119 < i4; i211119++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i211119) - i3;
                                    final boolean z1111116 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str11111111118 = str11111111117;
                                    boolean z1111117 = z1111115;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i2111110 = i211119;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2111111) {
                                            if ((i2111111 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2111111, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z1111116) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111118 + i2111110, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2111111 = i211117;
                                    MotionCarouselKt.m24137a(i211119, str11111111118, z1111117, composableLambdaM16516e, composer2, ((i2111111 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111111 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str11111111118 = (String) mutableState2.getValue();
                    Modifier modifierM24290c11118 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str11111111119, String str111111111110) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a11118 = OnRemeasuredModifierKt.m19773a(modifierM24290c11118, (Function1) objMo14909L5);
                    int iM24056a11118 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a11118 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState111110 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref1111111115 = new Ref();
                        ref1111111115.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref1111111115);
                        obj = ref1111111115;
                    }
                    final Ref ref1111111116 = (Ref) obj;
                    final String str11111111119 = str9;
                    final boolean z1111116 = z4;
                    final int i211118 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111118, 257, iM24056a11118, modifierM19773a11118, mutableState111110, ref1111111116, invalidationStrategyM24089a11118, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i211119) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i211119, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState111110.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a11118.getOnObservedStateChange() == null && ref1111111116.getValue() == CompositionSource.Unknown) {
                                ref1111111116.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2111110 = 0; i2111110 < i4; i2111110++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111110) - i3;
                                final boolean z1111117 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str111111111110 = str11111111119;
                                boolean z1111118 = z1111116;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2111111 = i2111110;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2111112) {
                                        if ((i2111112 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2111112, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1111117) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111111110 + i2111111, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2111112 = i211118;
                                MotionCarouselKt.m24137a(i2111110, str111111111110, z1111118, composableLambdaM16516e, composer2, ((i2111112 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111112 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                } else {
                    if (i9 != 0) {
                        str7 = ToolBar.BACKWARD;
                    } else {
                        str7 = str4;
                    }
                    if (i11 != 0) {
                        str8 = ToolBar.FORWARD;
                    } else {
                        str8 = str5;
                    }
                    if (i13 != 0) {
                        str9 = "slot";
                    } else {
                        str9 = str6;
                    }
                    if (i15 != 0) {
                        z3 = false;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                    }
                    stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableFloatState = (MutableFloatState) objMo14909L;
                    carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                    fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    mutableState = (MutableState) objMo14909L2;
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableIntState = (MutableIntState) objMo14909L3;
                    if (m24142f(mutableIntState) == 0) {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        z6 = true;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    } else {
                        str10 = "start";
                        i19 = i18;
                        z4 = z3;
                        r2 = 1;
                        z6 = true;
                        if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                        } else {
                            str9 = str9;
                            i20 = 2;
                            mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                        }
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (objMo14909L4 == companion.m14946a()) {
                            objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        mutableState2 = (MutableState) objMo14909L4;
                        if (fMo15227c < 0.0f) {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        } else {
                            m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                            mutableState2.setValue(str8);
                        }
                        composerMo14944y.mo14936q(1162062662);
                        if (!carouselSwipeableStateM24295h.m24339x()) {
                            if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                                if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                } else {
                                    composerMo14944y.mo14936q(1665103342);
                                    composerMo14944y.mo14933n();
                                }
                            } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                            m24143g(mutableIntState, m24141e(mutableState).getIndex());
                        }
                        composerMo14944y.mo14933n();
                        String str111111111110 = (String) mutableState2.getValue();
                        Modifier modifierM24290c11119 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ThresholdConfig invoke(String str111111111111, String str111111111112) {
                                return new FractionalThreshold(0.3f);
                            }
                        }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == companion.m14946a()) {
                            objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24151b(long j3) {
                                    MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m24151b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        Modifier modifierM19773a11119 = OnRemeasuredModifierKt.m19773a(modifierM24290c11119, (Function1) objMo14909L5);
                        int iM24056a11119 = DebugFlags.INSTANCE.m24056a();
                        final InvalidationStrategy invalidationStrategyM24089a11119 = InvalidationStrategy.INSTANCE.m24089a();
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == companion.m14946a()) {
                            objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        final MutableState mutableState111111 = (MutableState) objMo14909L6;
                        objMo14909L7 = composerMo14944y.mo14909L();
                        obj = objMo14909L7;
                        if (objMo14909L7 == companion.m14946a()) {
                            Ref ref1111111117 = new Ref();
                            ref1111111117.m20724b(CompositionSource.Unknown);
                            composerMo14944y.mo14902E(ref1111111117);
                            obj = ref1111111117;
                        }
                        final Ref ref1111111118 = (Ref) obj;
                        final String str111111111111 = str9;
                        final boolean z1111117 = z4;
                        final int i211119 = i19;
                        MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111111110, 257, iM24056a11119, modifierM19773a11119, mutableState111111, ref1111111118, invalidationStrategyM24089a11119, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111110) {
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-23317463, i2111110, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                                }
                                mutableState111111.setValue(Unit.f175455a);
                                if (invalidationStrategyM24089a11119.getOnObservedStateChange() == null && ref1111111118.getValue() == CompositionSource.Unknown) {
                                    ref1111111118.m20724b(CompositionSource.Content);
                                }
                                composer2.mo14936q(-1854403913);
                                composer2.mo14936q(1187106508);
                                for (int i2111111 = 0; i2111111 < i4; i2111111++) {
                                    final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111111) - i3;
                                    final boolean z1111118 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                    final String str111111111112 = str111111111111;
                                    boolean z1111119 = z1111117;
                                    final androidx.compose.runtime.State state = stateM24147k;
                                    final int i2111112 = i2111111;
                                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m24152b(Composer composer3, int i2111113) {
                                            if ((i2111113 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-2020349941, i2111113, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                            }
                                            if (z1111118) {
                                                if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                    composer3.mo14936q(-2023112919);
                                                    ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111111112 + i2111112, composer3, 0)).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                } else {
                                                    composer3.mo14936q(-2022913031);
                                                    ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                    composer3.mo14933n();
                                                }
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                            m24152b((Composer) obj2, ((Number) obj3).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    int i2111113 = i211119;
                                    MotionCarouselKt.m24137a(i2111111, str111111111112, z1111119, composableLambdaM16516e, composer2, ((i2111113 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111113 >> 12) & 896));
                                }
                                composer2.mo14933n();
                                composer2.mo14933n();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                                m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z5 = z4;
                        str11 = str8;
                        str12 = str7;
                        str13 = str9;
                    }
                    i20 = 2;
                    r2 = z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str111111111112 = (String) mutableState2.getValue();
                    Modifier modifierM24290c111110 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str111111111113, String str111111111114) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a111110 = OnRemeasuredModifierKt.m19773a(modifierM24290c111110, (Function1) objMo14909L5);
                    int iM24056a111110 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a111110 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState111112 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref1111111119 = new Ref();
                        ref1111111119.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref1111111119);
                        obj = ref1111111119;
                    }
                    final Ref ref11111111110 = (Ref) obj;
                    final String str111111111113 = str9;
                    final boolean z1111118 = z4;
                    final int i2111110 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111111112, 257, iM24056a111110, modifierM19773a111110, mutableState111112, ref11111111110, invalidationStrategyM24089a111110, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111111) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2111111, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState111112.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a111110.getOnObservedStateChange() == null && ref11111111110.getValue() == CompositionSource.Unknown) {
                                ref11111111110.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2111112 = 0; i2111112 < i4; i2111112++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111112) - i3;
                                final boolean z1111119 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str111111111114 = str111111111113;
                                boolean z11111110 = z1111118;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2111113 = i2111112;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2111114) {
                                        if ((i2111114 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2111114, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z1111119) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111111114 + i2111113, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2111114 = i2111110;
                                MotionCarouselKt.m24137a(i2111112, str111111111114, z11111110, composableLambdaM16516e, composer2, ((i2111114 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111114 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final boolean z1111119 = z5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24153b(Composer composer2, int i2111111) {
                            MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z1111119, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m24153b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 24576;
            str5 = str2;
            i13 = 32 & i6;
            if (i13 != 0) {
                i7 |= 196608;
                str6 = str3;
            } else {
                str6 = str3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(str6)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
            }
            if ((128 & i6) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
            i18 = i7;
            if ((4793491 & i18) == 4793490) {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str111111111114 = (String) mutableState2.getValue();
                    Modifier modifierM24290c111111 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str111111111115, String str111111111116) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a111111 = OnRemeasuredModifierKt.m19773a(modifierM24290c111111, (Function1) objMo14909L5);
                    int iM24056a111111 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a111111 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState111113 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11111111111 = new Ref();
                        ref11111111111.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11111111111);
                        obj = ref11111111111;
                    }
                    final Ref ref11111111112 = (Ref) obj;
                    final String str111111111115 = str9;
                    final boolean z11111110 = z4;
                    final int i2111111 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111111114, 257, iM24056a111111, modifierM19773a111111, mutableState111113, ref11111111112, invalidationStrategyM24089a111111, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111112) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2111112, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState111113.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a111111.getOnObservedStateChange() == null && ref11111111112.getValue() == CompositionSource.Unknown) {
                                ref11111111112.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2111113 = 0; i2111113 < i4; i2111113++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111113) - i3;
                                final boolean z11111111 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str111111111116 = str111111111115;
                                boolean z11111112 = z11111110;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2111114 = i2111113;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2111115) {
                                        if ((i2111115 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2111115, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z11111111) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111111116 + i2111114, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2111115 = i2111111;
                                MotionCarouselKt.m24137a(i2111113, str111111111116, z11111112, composableLambdaM16516e, composer2, ((i2111115 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111115 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str111111111116 = (String) mutableState2.getValue();
                Modifier modifierM24290c111112 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str111111111117, String str111111111118) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a111112 = OnRemeasuredModifierKt.m19773a(modifierM24290c111112, (Function1) objMo14909L5);
                int iM24056a111112 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a111112 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState111114 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref11111111113 = new Ref();
                    ref11111111113.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref11111111113);
                    obj = ref11111111113;
                }
                final Ref ref11111111114 = (Ref) obj;
                final String str111111111117 = str9;
                final boolean z11111111 = z4;
                final int i2111112 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111111116, 257, iM24056a111112, modifierM19773a111112, mutableState111114, ref11111111114, invalidationStrategyM24089a111112, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111113) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i2111113, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState111114.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a111112.getOnObservedStateChange() == null && ref11111111114.getValue() == CompositionSource.Unknown) {
                            ref11111111114.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i2111114 = 0; i2111114 < i4; i2111114++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111114) - i3;
                            final boolean z11111112 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str111111111118 = str111111111117;
                            boolean z11111113 = z11111111;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i2111115 = i2111114;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i2111116) {
                                    if ((i2111116 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i2111116, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z11111112) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str111111111118 + i2111115, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i2111116 = i2111112;
                            MotionCarouselKt.m24137a(i2111114, str111111111118, z11111113, composableLambdaM16516e, composer2, ((i2111116 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111116 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            } else {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str111111111118 = (String) mutableState2.getValue();
                    Modifier modifierM24290c111113 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str111111111119, String str1111111111110) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a111113 = OnRemeasuredModifierKt.m19773a(modifierM24290c111113, (Function1) objMo14909L5);
                    int iM24056a111113 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a111113 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState111115 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11111111115 = new Ref();
                        ref11111111115.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11111111115);
                        obj = ref11111111115;
                    }
                    final Ref ref11111111116 = (Ref) obj;
                    final String str111111111119 = str9;
                    final boolean z11111112 = z4;
                    final int i2111113 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str111111111118, 257, iM24056a111113, modifierM19773a111113, mutableState111115, ref11111111116, invalidationStrategyM24089a111113, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111114) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2111114, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState111115.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a111113.getOnObservedStateChange() == null && ref11111111116.getValue() == CompositionSource.Unknown) {
                                ref11111111116.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2111115 = 0; i2111115 < i4; i2111115++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111115) - i3;
                                final boolean z11111113 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111111111110 = str111111111119;
                                boolean z11111114 = z11111112;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2111116 = i2111115;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2111117) {
                                        if ((i2111117 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2111117, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z11111113) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111111110 + i2111116, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2111117 = i2111113;
                                MotionCarouselKt.m24137a(i2111115, str1111111111110, z11111114, composableLambdaM16516e, composer2, ((i2111117 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111117 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str1111111111110 = (String) mutableState2.getValue();
                Modifier modifierM24290c111114 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str1111111111111, String str1111111111112) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a111114 = OnRemeasuredModifierKt.m19773a(modifierM24290c111114, (Function1) objMo14909L5);
                int iM24056a111114 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a111114 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState111116 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref11111111117 = new Ref();
                    ref11111111117.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref11111111117);
                    obj = ref11111111117;
                }
                final Ref ref11111111118 = (Ref) obj;
                final String str1111111111111 = str9;
                final boolean z11111113 = z4;
                final int i2111114 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111111110, 257, iM24056a111114, modifierM19773a111114, mutableState111116, ref11111111118, invalidationStrategyM24089a111114, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111115) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i2111115, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState111116.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a111114.getOnObservedStateChange() == null && ref11111111118.getValue() == CompositionSource.Unknown) {
                            ref11111111118.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i2111116 = 0; i2111116 < i4; i2111116++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111116) - i3;
                            final boolean z11111114 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str1111111111112 = str1111111111111;
                            boolean z11111115 = z11111113;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i2111117 = i2111116;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i2111118) {
                                    if ((i2111118 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i2111118, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z11111114) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111111112 + i2111117, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i2111118 = i2111114;
                            MotionCarouselKt.m24137a(i2111116, str1111111111112, z11111115, composableLambdaM16516e, composer2, ((i2111118 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111118 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final boolean z11111114 = z5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24153b(Composer composer2, int i2111115) {
                        MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z11111114, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m24153b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 3072;
        str4 = str;
        i11 = 16 & i6;
        if (i11 != 0) {
            if ((i5 & 24576) == 0) {
                str5 = str2;
                if (composerMo14944y.mo14935p(str5)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i12 = Segment.SIZE;
                }
                i7 |= i12;
            }
            i13 = 32 & i6;
            if (i13 != 0) {
                i7 |= 196608;
                str6 = str3;
            } else {
                str6 = str3;
                if ((i5 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(str6)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i5 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i16 = 524288;
                    }
                    i7 |= i16;
                }
            }
            if ((128 & i6) != 0) {
                i7 |= 12582912;
            } else if ((i5 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i7 |= i17;
            }
            i18 = i7;
            if ((4793491 & i18) == 4793490) {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111111111112 = (String) mutableState2.getValue();
                    Modifier modifierM24290c111115 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111111111113, String str1111111111114) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a111115 = OnRemeasuredModifierKt.m19773a(modifierM24290c111115, (Function1) objMo14909L5);
                    int iM24056a111115 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a111115 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState111117 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref11111111119 = new Ref();
                        ref11111111119.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref11111111119);
                        obj = ref11111111119;
                    }
                    final Ref ref111111111110 = (Ref) obj;
                    final String str1111111111113 = str9;
                    final boolean z11111115 = z4;
                    final int i2111115 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111111112, 257, iM24056a111115, modifierM19773a111115, mutableState111117, ref111111111110, invalidationStrategyM24089a111115, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111116) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2111116, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState111117.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a111115.getOnObservedStateChange() == null && ref111111111110.getValue() == CompositionSource.Unknown) {
                                ref111111111110.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2111117 = 0; i2111117 < i4; i2111117++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111117) - i3;
                                final boolean z11111116 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111111111114 = str1111111111113;
                                boolean z11111117 = z11111115;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i2111118 = i2111117;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i2111119) {
                                        if ((i2111119 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i2111119, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z11111116) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111111114 + i2111118, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i2111119 = i2111115;
                                MotionCarouselKt.m24137a(i2111117, str1111111111114, z11111117, composableLambdaM16516e, composer2, ((i2111119 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i2111119 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str1111111111114 = (String) mutableState2.getValue();
                Modifier modifierM24290c111116 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str1111111111115, String str1111111111116) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a111116 = OnRemeasuredModifierKt.m19773a(modifierM24290c111116, (Function1) objMo14909L5);
                int iM24056a111116 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a111116 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState111118 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref111111111111 = new Ref();
                    ref111111111111.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref111111111111);
                    obj = ref111111111111;
                }
                final Ref ref111111111112 = (Ref) obj;
                final String str1111111111115 = str9;
                final boolean z11111116 = z4;
                final int i2111116 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111111114, 257, iM24056a111116, modifierM19773a111116, mutableState111118, ref111111111112, invalidationStrategyM24089a111116, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111117) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i2111117, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState111118.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a111116.getOnObservedStateChange() == null && ref111111111112.getValue() == CompositionSource.Unknown) {
                            ref111111111112.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i2111118 = 0; i2111118 < i4; i2111118++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111118) - i3;
                            final boolean z11111117 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str1111111111116 = str1111111111115;
                            boolean z11111118 = z11111116;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i2111119 = i2111118;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i21111110) {
                                    if ((i21111110 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i21111110, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z11111117) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111111116 + i2111119, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i21111110 = i2111116;
                            MotionCarouselKt.m24137a(i2111118, str1111111111116, z11111118, composableLambdaM16516e, composer2, ((i21111110 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111110 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            } else {
                if (i9 != 0) {
                    str7 = ToolBar.BACKWARD;
                } else {
                    str7 = str4;
                }
                if (i11 != 0) {
                    str8 = ToolBar.FORWARD;
                } else {
                    str8 = str5;
                }
                if (i13 != 0) {
                    str9 = "slot";
                } else {
                    str9 = str6;
                }
                if (i15 != 0) {
                    z3 = false;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
                }
                stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
                fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableState = (MutableState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableIntState = (MutableIntState) objMo14909L3;
                if (m24142f(mutableIntState) == 0) {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    z6 = true;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                } else {
                    str10 = "start";
                    i19 = i18;
                    z4 = z3;
                    r2 = 1;
                    z6 = true;
                    if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                    } else {
                        str9 = str9;
                        i20 = 2;
                        mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                    }
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    mutableState2 = (MutableState) objMo14909L4;
                    if (fMo15227c < 0.0f) {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    } else {
                        m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                        mutableState2.setValue(str8);
                    }
                    composerMo14944y.mo14936q(1162062662);
                    if (!carouselSwipeableStateM24295h.m24339x()) {
                        if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                            if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(1665103342);
                                composerMo14944y.mo14933n();
                            }
                        } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                        m24143g(mutableIntState, m24141e(mutableState).getIndex());
                    }
                    composerMo14944y.mo14933n();
                    String str1111111111116 = (String) mutableState2.getValue();
                    Modifier modifierM24290c111117 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ThresholdConfig invoke(String str1111111111117, String str1111111111118) {
                            return new FractionalThreshold(0.3f);
                        }
                    }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24151b(long j3) {
                                MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m24151b(((IntSize) obj2).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    Modifier modifierM19773a111117 = OnRemeasuredModifierKt.m19773a(modifierM24290c111117, (Function1) objMo14909L5);
                    int iM24056a111117 = DebugFlags.INSTANCE.m24056a();
                    final InvalidationStrategy invalidationStrategyM24089a111117 = InvalidationStrategy.INSTANCE.m24089a();
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    final MutableState mutableState111119 = (MutableState) objMo14909L6;
                    objMo14909L7 = composerMo14944y.mo14909L();
                    obj = objMo14909L7;
                    if (objMo14909L7 == companion.m14946a()) {
                        Ref ref111111111113 = new Ref();
                        ref111111111113.m20724b(CompositionSource.Unknown);
                        composerMo14944y.mo14902E(ref111111111113);
                        obj = ref111111111113;
                    }
                    final Ref ref111111111114 = (Ref) obj;
                    final String str1111111111117 = str9;
                    final boolean z11111117 = z4;
                    final int i2111117 = i19;
                    MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111111116, 257, iM24056a111117, modifierM19773a111117, mutableState111119, ref111111111114, invalidationStrategyM24089a111117, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111118) {
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-23317463, i2111118, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                            }
                            mutableState111119.setValue(Unit.f175455a);
                            if (invalidationStrategyM24089a111117.getOnObservedStateChange() == null && ref111111111114.getValue() == CompositionSource.Unknown) {
                                ref111111111114.m20724b(CompositionSource.Content);
                            }
                            composer2.mo14936q(-1854403913);
                            composer2.mo14936q(1187106508);
                            for (int i2111119 = 0; i2111119 < i4; i2111119++) {
                                final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i2111119) - i3;
                                final boolean z11111118 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                                final String str1111111111118 = str1111111111117;
                                boolean z11111119 = z11111117;
                                final androidx.compose.runtime.State state = stateM24147k;
                                final int i21111110 = i2111119;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m24152b(Composer composer3, int i21111111) {
                                        if ((i21111111 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-2020349941, i21111111, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                        }
                                        if (z11111118) {
                                            if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                                composer3.mo14936q(-2023112919);
                                                ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str1111111111118 + i21111110, composer3, 0)).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-2022913031);
                                                ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                                composer3.mo14933n();
                                            }
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m24152b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                int i21111111 = i2111117;
                                MotionCarouselKt.m24137a(i2111119, str1111111111118, z11111119, composableLambdaM16516e, composer2, ((i21111111 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111111 >> 12) & 896));
                            }
                            composer2.mo14933n();
                            composer2.mo14933n();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z5 = z4;
                    str11 = str8;
                    str12 = str7;
                    str13 = str9;
                }
                i20 = 2;
                r2 = z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str1111111111118 = (String) mutableState2.getValue();
                Modifier modifierM24290c111118 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str1111111111119, String str11111111111110) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a111118 = OnRemeasuredModifierKt.m19773a(modifierM24290c111118, (Function1) objMo14909L5);
                int iM24056a111118 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a111118 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState1111110 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref111111111115 = new Ref();
                    ref111111111115.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref111111111115);
                    obj = ref111111111115;
                }
                final Ref ref111111111116 = (Ref) obj;
                final String str1111111111119 = str9;
                final boolean z11111118 = z4;
                final int i2111118 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str1111111111118, 257, iM24056a111118, modifierM19773a111118, mutableState1111110, ref111111111116, invalidationStrategyM24089a111118, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i2111119) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i2111119, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState1111110.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a111118.getOnObservedStateChange() == null && ref111111111116.getValue() == CompositionSource.Unknown) {
                            ref111111111116.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i21111110 = 0; i21111110 < i4; i21111110++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21111110) - i3;
                            final boolean z11111119 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str11111111111110 = str1111111111119;
                            boolean z111111110 = z11111118;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i21111111 = i21111110;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i21111112) {
                                    if ((i21111112 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i21111112, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z11111119) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111111110 + i21111111, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i21111112 = i2111118;
                            MotionCarouselKt.m24137a(i21111110, str11111111111110, z111111110, composableLambdaM16516e, composer2, ((i21111112 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111112 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final boolean z11111119 = z5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24153b(Composer composer2, int i2111119) {
                        MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z11111119, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m24153b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 24576;
        str5 = str2;
        i13 = 32 & i6;
        if (i13 != 0) {
            i7 |= 196608;
            str6 = str3;
        } else {
            str6 = str3;
            if ((i5 & 196608) == 0) {
                if (composerMo14944y.mo14935p(str6)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i7 |= i14;
            }
        }
        i15 = i6 & 64;
        if (i15 != 0) {
            i7 |= 1572864;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i5 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i16 = 524288;
                }
                i7 |= i16;
            }
        }
        if ((128 & i6) != 0) {
            i7 |= 12582912;
        } else if ((i5 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i7 |= i17;
        }
        i18 = i7;
        if ((4793491 & i18) == 4793490) {
            if (i9 != 0) {
                str7 = ToolBar.BACKWARD;
            } else {
                str7 = str4;
            }
            if (i11 != 0) {
                str8 = ToolBar.FORWARD;
            } else {
                str8 = str5;
            }
            if (i13 != 0) {
                str9 = "slot";
            } else {
                str9 = str6;
            }
            if (i15 != 0) {
                z3 = false;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
            }
            stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableFloatState = (MutableFloatState) objMo14909L;
            carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
            fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableState = (MutableState) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableIntState = (MutableIntState) objMo14909L3;
            if (m24142f(mutableIntState) == 0) {
                str10 = "start";
                i19 = i18;
                z4 = z3;
                z6 = true;
                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
            } else {
                str10 = "start";
                i19 = i18;
                z4 = z3;
                r2 = 1;
                z6 = true;
                if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                } else {
                    str9 = str9;
                    i20 = 2;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str11111111111110 = (String) mutableState2.getValue();
                Modifier modifierM24290c111119 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str11111111111111, String str11111111111112) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a111119 = OnRemeasuredModifierKt.m19773a(modifierM24290c111119, (Function1) objMo14909L5);
                int iM24056a111119 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a111119 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState1111111 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref111111111117 = new Ref();
                    ref111111111117.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref111111111117);
                    obj = ref111111111117;
                }
                final Ref ref111111111118 = (Ref) obj;
                final String str11111111111111 = str9;
                final boolean z111111110 = z4;
                final int i2111119 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111111110, 257, iM24056a111119, modifierM19773a111119, mutableState1111111, ref111111111118, invalidationStrategyM24089a111119, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21111110) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i21111110, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState1111111.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a111119.getOnObservedStateChange() == null && ref111111111118.getValue() == CompositionSource.Unknown) {
                            ref111111111118.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i21111111 = 0; i21111111 < i4; i21111111++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21111111) - i3;
                            final boolean z111111111 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str11111111111112 = str11111111111111;
                            boolean z111111112 = z111111110;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i21111112 = i21111111;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i21111113) {
                                    if ((i21111113 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i21111113, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z111111111) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111111112 + i21111112, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i21111113 = i2111119;
                            MotionCarouselKt.m24137a(i21111111, str11111111111112, z111111112, composableLambdaM16516e, composer2, ((i21111113 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111113 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            }
            i20 = 2;
            r2 = z6;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            mutableState2 = (MutableState) objMo14909L4;
            if (fMo15227c < 0.0f) {
                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                mutableState2.setValue(str8);
            } else {
                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                mutableState2.setValue(str8);
            }
            composerMo14944y.mo14936q(1162062662);
            if (!carouselSwipeableStateM24295h.m24339x()) {
                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                    composerMo14944y.mo14936q(1665103342);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1665103342);
                    composerMo14944y.mo14933n();
                }
                m24143g(mutableIntState, m24141e(mutableState).getIndex());
            }
            composerMo14944y.mo14933n();
            String str11111111111112 = (String) mutableState2.getValue();
            Modifier modifierM24290c1111110 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ThresholdConfig invoke(String str11111111111113, String str11111111111114) {
                    return new FractionalThreshold(0.3f);
                }
            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24151b(long j3) {
                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m24151b(((IntSize) obj2).getPackedValue());
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L5);
            }
            Modifier modifierM19773a1111110 = OnRemeasuredModifierKt.m19773a(modifierM24290c1111110, (Function1) objMo14909L5);
            int iM24056a1111110 = DebugFlags.INSTANCE.m24056a();
            final InvalidationStrategy invalidationStrategyM24089a1111110 = InvalidationStrategy.INSTANCE.m24089a();
            objMo14909L6 = composerMo14944y.mo14909L();
            if (objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                composerMo14944y.mo14902E(objMo14909L6);
            }
            final MutableState mutableState1111112 = (MutableState) objMo14909L6;
            objMo14909L7 = composerMo14944y.mo14909L();
            obj = objMo14909L7;
            if (objMo14909L7 == companion.m14946a()) {
                Ref ref111111111119 = new Ref();
                ref111111111119.m20724b(CompositionSource.Unknown);
                composerMo14944y.mo14902E(ref111111111119);
                obj = ref111111111119;
            }
            final Ref ref1111111111110 = (Ref) obj;
            final String str11111111111113 = str9;
            final boolean z111111111 = z4;
            final int i21111110 = i19;
            MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111111112, 257, iM24056a1111110, modifierM19773a1111110, mutableState1111112, ref1111111111110, invalidationStrategyM24089a1111110, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21111111) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-23317463, i21111111, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                    }
                    mutableState1111112.setValue(Unit.f175455a);
                    if (invalidationStrategyM24089a1111110.getOnObservedStateChange() == null && ref1111111111110.getValue() == CompositionSource.Unknown) {
                        ref1111111111110.m20724b(CompositionSource.Content);
                    }
                    composer2.mo14936q(-1854403913);
                    composer2.mo14936q(1187106508);
                    for (int i21111112 = 0; i21111112 < i4; i21111112++) {
                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21111112) - i3;
                        final boolean z111111112 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                        final String str11111111111114 = str11111111111113;
                        boolean z111111113 = z111111111;
                        final androidx.compose.runtime.State state = stateM24147k;
                        final int i21111113 = i21111112;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24152b(Composer composer3, int i21111114) {
                                if ((i21111114 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2020349941, i21111114, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                }
                                if (z111111112) {
                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                        composer3.mo14936q(-2023112919);
                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111111114 + i21111113, composer3, 0)).invoke(composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-2022913031);
                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                        composer3.mo14933n();
                                    }
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        int i21111114 = i21111110;
                        MotionCarouselKt.m24137a(i21111112, str11111111111114, z111111113, composableLambdaM16516e, composer2, ((i21111114 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111114 >> 12) & 896));
                    }
                    composer2.mo14933n();
                    composer2.mo14933n();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z4;
            str11 = str8;
            str12 = str7;
            str13 = str9;
        } else {
            if (i9 != 0) {
                str7 = ToolBar.BACKWARD;
            } else {
                str7 = str4;
            }
            if (i11 != 0) {
                str8 = ToolBar.FORWARD;
            } else {
                str8 = str5;
            }
            if (i13 != 0) {
                str9 = "slot";
            } else {
                str9 = str6;
            }
            if (i15 != 0) {
                z3 = false;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1035994944, i18, -1, "androidx.constraintlayout.compose.MotionCarousel (MotionCarousel.kt:147)");
            }
            stateM24147k = m24147k(function1, composerMo14944y, (i18 >> 21) & 14);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = PrimitiveSnapshotStateKt.m15370a(1000.0f);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableFloatState = (MutableFloatState) objMo14909L;
            carouselSwipeableStateM24295h = CarouselSwipeableKt.m24295h("start", null, null, composerMo14944y, 6, 6);
            fMo15227c = carouselSwipeableStateM24295h.m24335t().mo15227c() / m24139c(mutableFloatState);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(new CarouselState(MotionCarouselDirection.FORWARD, 0, 0, false, false), null, 2, null);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableState = (MutableState) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableIntState = (MutableIntState) objMo14909L3;
            if (m24142f(mutableIntState) == 0) {
                str10 = "start";
                i19 = i18;
                z4 = z3;
                z6 = true;
                mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
            } else {
                str10 = "start";
                i19 = i18;
                z4 = z3;
                r2 = 1;
                z6 = true;
                if (m24142f(mutableIntState) == ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount() - 1) {
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10));
                } else {
                    str9 = str9;
                    i20 = 2;
                    mapO = MapsKt.m151210o(TuplesKt.m150704a(Float.valueOf(-m24139c(mutableFloatState)), "previous"), TuplesKt.m150704a(Float.valueOf(0.0f), str10), TuplesKt.m150704a(Float.valueOf(m24139c(mutableFloatState)), "next"));
                }
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableState2 = (MutableState) objMo14909L4;
                if (fMo15227c < 0.0f) {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                } else {
                    m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                    mutableState2.setValue(str8);
                }
                composerMo14944y.mo14936q(1162062662);
                if (!carouselSwipeableStateM24295h.m24339x()) {
                    if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                        if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(1665103342);
                            composerMo14944y.mo14933n();
                        }
                    } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                    m24143g(mutableIntState, m24141e(mutableState).getIndex());
                }
                composerMo14944y.mo14933n();
                String str11111111111114 = (String) mutableState2.getValue();
                Modifier modifierM24290c1111111 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final ThresholdConfig invoke(String str11111111111115, String str11111111111116) {
                        return new FractionalThreshold(0.3f);
                    }
                }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m24151b(long j3) {
                            MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m24151b(((IntSize) obj2).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19773a1111111 = OnRemeasuredModifierKt.m19773a(modifierM24290c1111111, (Function1) objMo14909L5);
                int iM24056a1111111 = DebugFlags.INSTANCE.m24056a();
                final InvalidationStrategy invalidationStrategyM24089a1111111 = InvalidationStrategy.INSTANCE.m24089a();
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                final MutableState mutableState1111113 = (MutableState) objMo14909L6;
                objMo14909L7 = composerMo14944y.mo14909L();
                obj = objMo14909L7;
                if (objMo14909L7 == companion.m14946a()) {
                    Ref ref1111111111111 = new Ref();
                    ref1111111111111.m20724b(CompositionSource.Unknown);
                    composerMo14944y.mo14902E(ref1111111111111);
                    obj = ref1111111111111;
                }
                final Ref ref1111111111112 = (Ref) obj;
                final String str11111111111115 = str9;
                final boolean z111111112 = z4;
                final int i21111111 = i19;
                MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111111114, 257, iM24056a1111111, modifierM19773a1111111, mutableState1111113, ref1111111111112, invalidationStrategyM24089a1111111, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21111112) {
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-23317463, i21111112, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                        }
                        mutableState1111113.setValue(Unit.f175455a);
                        if (invalidationStrategyM24089a1111111.getOnObservedStateChange() == null && ref1111111111112.getValue() == CompositionSource.Unknown) {
                            ref1111111111112.m20724b(CompositionSource.Content);
                        }
                        composer2.mo14936q(-1854403913);
                        composer2.mo14936q(1187106508);
                        for (int i21111113 = 0; i21111113 < i4; i21111113++) {
                            final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21111113) - i3;
                            final boolean z111111113 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                            final String str11111111111116 = str11111111111115;
                            boolean z111111114 = z111111112;
                            final androidx.compose.runtime.State state = stateM24147k;
                            final int i21111114 = i21111113;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m24152b(Composer composer3, int i21111115) {
                                    if ((i21111115 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-2020349941, i21111115, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                    }
                                    if (z111111113) {
                                        if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                            composer3.mo14936q(-2023112919);
                                            ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111111116 + i21111114, composer3, 0)).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-2022913031);
                                            ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                            composer3.mo14933n();
                                        }
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m24152b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            int i21111115 = i21111111;
                            MotionCarouselKt.m24137a(i21111113, str11111111111116, z111111114, composableLambdaM16516e, composer2, ((i21111115 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111115 >> 12) & 896));
                        }
                        composer2.mo14933n();
                        composer2.mo14933n();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z5 = z4;
                str11 = str8;
                str12 = str7;
                str13 = str9;
            }
            i20 = 2;
            r2 = z6;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = SnapshotStateKt__SnapshotStateKt.m15856e(str8, null, i20, null);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            mutableState2 = (MutableState) objMo14909L4;
            if (fMo15227c < 0.0f) {
                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                mutableState2.setValue(str8);
            } else {
                m24141e(mutableState).m23958c(MotionCarouselDirection.FORWARD);
                mutableState2.setValue(str8);
            }
            composerMo14944y.mo14936q(1162062662);
            if (!carouselSwipeableStateM24295h.m24339x()) {
                if (m24141e(mutableState).getDirection() != MotionCarouselDirection.FORWARD) {
                    if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(1665103342);
                        composerMo14944y.mo14933n();
                    }
                } else if (m24141e(mutableState).getDirection() == MotionCarouselDirection.BACKWARD) {
                    composerMo14944y.mo14936q(1665103342);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1665103342);
                    composerMo14944y.mo14933n();
                }
                m24143g(mutableIntState, m24141e(mutableState).getIndex());
            }
            composerMo14944y.mo14933n();
            String str11111111111116 = (String) mutableState2.getValue();
            Modifier modifierM24290c1111112 = CarouselSwipeableKt.m24290c(BackgroundKt.m3852b(SizeKt.m5460f(Modifier.INSTANCE, 0.0f, r2, null), Color.INSTANCE.m17843g(), null, 2, null), carouselSwipeableStateM24295h, mapO, Orientation.Horizontal, (424 & 8) != 0, (424 & 16) != 0 ? false : true, (424 & 32) != 0 ? null : null, (424 & 64) != 0 ? CarouselSwipeableKt$carouselSwipeable$1.f31665g : new Function2<String, String, ThresholdConfig>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$3
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ThresholdConfig invoke(String str11111111111117, String str11111111111118) {
                    return new FractionalThreshold(0.3f);
                }
            }, (424 & 128) != 0 ? SwipeableDefaults.m24357d(SwipeableDefaults.f31783a, mapO.keySet(), 0.0f, 0.0f, 6, null) : null, (424 & 256) != 0 ? SwipeableDefaults.f31783a.m24359b() : 0.0f);
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new Function1<IntSize, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$4$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m24151b(long j3) {
                        MotionCarouselKt.m24140d(mutableFloatState, IntSize.m23637g(j3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m24151b(((IntSize) obj2).getPackedValue());
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L5);
            }
            Modifier modifierM19773a1111112 = OnRemeasuredModifierKt.m19773a(modifierM24290c1111112, (Function1) objMo14909L5);
            int iM24056a1111112 = DebugFlags.INSTANCE.m24056a();
            final InvalidationStrategy invalidationStrategyM24089a1111112 = InvalidationStrategy.INSTANCE.m24089a();
            objMo14909L6 = composerMo14944y.mo14909L();
            if (objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = SnapshotStateKt.m15826i(Unit.f175455a, SnapshotStateKt.m15828k());
                composerMo14944y.mo14902E(objMo14909L6);
            }
            final MutableState mutableState1111114 = (MutableState) objMo14909L6;
            objMo14909L7 = composerMo14944y.mo14909L();
            obj = objMo14909L7;
            if (objMo14909L7 == companion.m14946a()) {
                Ref ref1111111111113 = new Ref();
                ref1111111111113.m20724b(CompositionSource.Unknown);
                composerMo14944y.mo14902E(ref1111111111113);
                obj = ref1111111111113;
            }
            final Ref ref1111111111114 = (Ref) obj;
            final String str11111111111117 = str9;
            final boolean z111111113 = z4;
            final int i21111112 = i19;
            MotionLayoutKt.m24185b(motionScene, fMo15227c, str11111111111116, 257, iM24056a1111112, modifierM19773a1111112, mutableState1111114, ref1111111111114, invalidationStrategyM24089a1111112, ComposableLambdaKt.m16516e(-23317463, r2, new Function3<MotionLayoutScope, Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$$inlined$MotionLayout-6oYECBM$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m24149b(final MotionLayoutScope motionLayoutScope, Composer composer2, int i21111113) {
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-23317463, i21111113, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:262)");
                    }
                    mutableState1111114.setValue(Unit.f175455a);
                    if (invalidationStrategyM24089a1111112.getOnObservedStateChange() == null && ref1111111111114.getValue() == CompositionSource.Unknown) {
                        ref1111111111114.m20724b(CompositionSource.Content);
                    }
                    composer2.mo14936q(-1854403913);
                    composer2.mo14936q(1187106508);
                    for (int i21111114 = 0; i21111114 < i4; i21111114++) {
                        final int iM24142f = (MotionCarouselKt.m24142f(mutableIntState) + i21111114) - i3;
                        final boolean z111111114 = iM24142f >= 0 && iM24142f < ((MotionItemsProvider) stateM24147k.getValue()).getItemsCount();
                        final String str11111111111118 = str11111111111117;
                        boolean z111111115 = z111111113;
                        final androidx.compose.runtime.State state = stateM24147k;
                        final int i21111115 = i21111114;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2020349941, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m24152b(Composer composer3, int i21111116) {
                                if ((i21111116 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2020349941, i21111116, -1, "androidx.constraintlayout.compose.MotionCarousel.<anonymous>.<anonymous> (MotionCarousel.kt:236)");
                                }
                                if (z111111114) {
                                    if (((MotionItemsProvider) state.getValue()).mo24158b()) {
                                        composer3.mo14936q(-2023112919);
                                        ((MotionItemsProvider) state.getValue()).mo24159c(iM24142f, motionLayoutScope.m24219b(str11111111111118 + i21111115, composer3, 0)).invoke(composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-2022913031);
                                        ((MotionItemsProvider) state.getValue()).mo24160d(iM24142f).invoke(composer3, 0);
                                        composer3.mo14933n();
                                    }
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m24152b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        int i21111116 = i21111112;
                        MotionCarouselKt.m24137a(i21111114, str11111111111118, z111111115, composableLambdaM16516e, composer2, ((i21111116 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 3072 | ((i21111116 >> 12) & 896));
                    }
                    composer2.mo14933n();
                    composer2.mo14933n();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    m24149b((MotionLayoutScope) obj2, (Composer) obj3, ((Number) obj4).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 806879232 | (i19 & 14) | (Ref.f28659b << 21));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z5 = z4;
            str11 = str8;
            str12 = str7;
            str13 = str9;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final boolean z111111114 = z5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$MotionCarousel$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m24153b(Composer composer2, int i21111113) {
                    MotionCarouselKt.m24138b(motionScene, i3, i4, str12, str11, str13, z111111114, function1, composer2, RecomposeScopeImplKt.m15433a(i5 | 1), i6);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m24153b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final float m24139c(MutableFloatState mutableFloatState) {
        return mutableFloatState.mo15227c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m24140d(MutableFloatState mutableFloatState, float f3) {
        mutableFloatState.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final CarouselState m24141e(MutableState mutableState) {
        return (CarouselState) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final int m24142f(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: renamed from: g */
    private static final void m24143g(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: renamed from: k */
    private static final androidx.compose.runtime.State m24147k(Function1 function1, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1507876322, i3, -1, "androidx.constraintlayout.compose.rememberStateOfItemsProvider (MotionCarousel.kt:307)");
        }
        final androidx.compose.runtime.State stateM15832o = SnapshotStateKt.m15832o(function1, composer, i3 & 14);
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapshotStateKt.m15822e(new Function0<MotionCarouselScopeImpl>() { // from class: androidx.constraintlayout.compose.MotionCarouselKt$rememberStateOfItemsProvider$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final MotionCarouselScopeImpl invoke() {
                    MotionCarouselScopeImpl motionCarouselScopeImpl = new MotionCarouselScopeImpl();
                    ((Function1) stateM15832o.getValue()).invoke(motionCarouselScopeImpl);
                    return motionCarouselScopeImpl;
                }
            });
            composer.mo14902E(objMo14909L);
        }
        androidx.compose.runtime.State state = (androidx.compose.runtime.State) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return state;
    }
}
