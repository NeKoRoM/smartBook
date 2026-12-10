package androidx.compose.animation.core;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aY\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aR\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0001\u001a\u00020\r2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0012*\u00020\u00112\u0006\u0010\u0001\u001a\u00028\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019\"\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019\"\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0019\"\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019\"\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006.²\u0006*\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0012*\u00020\u00118\nX\u008a\u0084\u0002²\u0006\"\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0012*\u00020\u00118\nX\u008a\u0084\u0002"}, m150671d2 = {"", "targetValue", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "visibilityThreshold", "", "label", "Lkotlin/Function1;", "", "finishedListener", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FLandroidx/compose/animation/core/AnimationSpec;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "Landroidx/compose/ui/unit/Dp;", "c", "(FLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/TwoWayConverter;", "typeConverter", "e", "(Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/AnimationSpec;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/SpringSpec;", "a", "Landroidx/compose/animation/core/SpringSpec;", "defaultAnimation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "dpDefaultSpring", "Landroidx/compose/ui/geometry/Size;", "sizeDefaultSpring", "Landroidx/compose/ui/geometry/Offset;", "offsetDefaultSpring", "Landroidx/compose/ui/geometry/Rect;", "rectDefaultSpring", "", "f", "intDefaultSpring", "Landroidx/compose/ui/unit/IntOffset;", "g", "intOffsetDefaultSpring", "Landroidx/compose/ui/unit/IntSize;", "h", "intSizeDefaultSpring", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "animSpec", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnimateAsStateKt {

    /* JADX INFO: renamed from: a */
    private static final SpringSpec f4803a = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: b */
    private static final SpringSpec f4804b = AnimationSpecKt.m3256l(0.0f, 0.0f, C1840Dp.m23551d(VisibilityThresholdsKt.m3745a(C1840Dp.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: c */
    private static final SpringSpec f4805c = AnimationSpecKt.m3256l(0.0f, 0.0f, Size.m17531c(VisibilityThresholdsKt.m3748d(Size.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: d */
    private static final SpringSpec f4806d = AnimationSpecKt.m3256l(0.0f, 0.0f, Offset.m17453d(VisibilityThresholdsKt.m3747c(Offset.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: e */
    private static final SpringSpec f4807e = AnimationSpecKt.m3256l(0.0f, 0.0f, VisibilityThresholdsKt.m3751g(Rect.INSTANCE), 3, null);

    /* JADX INFO: renamed from: f */
    private static final SpringSpec f4808f = AnimationSpecKt.m3256l(0.0f, 0.0f, Integer.valueOf(VisibilityThresholdsKt.m3746b(IntCompanionObject.f175958a)), 3, null);

    /* JADX INFO: renamed from: g */
    private static final SpringSpec f4809g = AnimationSpecKt.m3256l(0.0f, 0.0f, IntOffset.m23595b(VisibilityThresholdsKt.m3749e(IntOffset.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: h */
    private static final SpringSpec f4810h = AnimationSpecKt.m3256l(0.0f, 0.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: c */
    public static final State m3211c(float f3, AnimationSpec animationSpec, String str, Function1 function1, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            animationSpec = f4804b;
        }
        AnimationSpec animationSpec2 = animationSpec;
        if ((i4 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i4 & 8) != 0) {
            function1 = null;
        }
        Function1 function2 = function1;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1407150062, i3, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:113)");
        }
        int i5 = i3 << 6;
        State stateM3213e = m3213e(C1840Dp.m23551d(f3), VectorConvertersKt.m3692e(C1840Dp.INSTANCE), animationSpec2, null, str2, function2, composer, (i3 & 14) | ((i3 << 3) & 896) | (57344 & i5) | (i5 & 458752), 8);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3213e;
    }

    /* JADX INFO: renamed from: d */
    public static final State m3212d(float f3, AnimationSpec animationSpec, float f4, String str, Function1 function1, Composer composer, int i3, int i4) {
        AnimationSpec animationSpec2;
        AnimationSpec animationSpec3 = (i4 & 2) != 0 ? f4803a : animationSpec;
        float f5 = (i4 & 4) != 0 ? 0.01f : f4;
        String str2 = (i4 & 8) != 0 ? "FloatAnimation" : str;
        Function1 function2 = (i4 & 16) != 0 ? null : function1;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(668842840, i3, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:68)");
        }
        if (animationSpec3 == f4803a) {
            composer.mo14936q(1125598679);
            boolean z2 = (((i3 & 896) ^ 384) > 256 && composer.mo14939t(f5)) || (i3 & 384) == 256;
            Object objMo14909L = composer.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = AnimationSpecKt.m3256l(0.0f, 0.0f, Float.valueOf(f5), 3, null);
                composer.mo14902E(objMo14909L);
            }
            animationSpec2 = (SpringSpec) objMo14909L;
            composer.mo14933n();
        } else {
            composer.mo14936q(1125708605);
            composer.mo14933n();
            animationSpec2 = animationSpec3;
        }
        int i5 = i3 << 3;
        State stateM3213e = m3213e(Float.valueOf(f3), VectorConvertersKt.m3696i(FloatCompanionObject.f175956a), animationSpec2, Float.valueOf(f5), str2, function2, composer, (i3 & 14) | (i5 & 7168) | (57344 & i5) | (i5 & 458752), 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3213e;
    }

    /* JADX INFO: renamed from: e */
    public static final State m3213e(final Object obj, TwoWayConverter twoWayConverter, AnimationSpec animationSpec, Object obj2, String str, Function1 function1, Composer composer, int i3, int i4) {
        AnimationSpec animationSpecM3255k;
        if ((i4 & 4) != 0) {
            Object objMo14909L = composer.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
                composer.mo14902E(objMo14909L);
            }
            animationSpecM3255k = (SpringSpec) objMo14909L;
        } else {
            animationSpecM3255k = animationSpec;
        }
        Object obj3 = (i4 & 8) != 0 ? null : obj2;
        String str2 = (i4 & 16) != 0 ? "ValueAnimation" : str;
        Function1 function2 = (i4 & 32) != 0 ? null : function1;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1994373980, i3, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:397)");
        }
        Object objMo14909L2 = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);
            composer.mo14902E(objMo14909L2);
        }
        MutableState mutableState = (MutableState) objMo14909L2;
        Object objMo14909L3 = composer.mo14909L();
        if (objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new Animatable(obj, twoWayConverter, obj3, str2);
            composer.mo14902E(objMo14909L3);
        }
        Animatable animatable = (Animatable) objMo14909L3;
        State stateM15832o = SnapshotStateKt.m15832o(function2, composer, (i3 >> 15) & 14);
        if (obj3 != null && (animationSpecM3255k instanceof SpringSpec)) {
            SpringSpec springSpec = (SpringSpec) animationSpecM3255k;
            if (!Intrinsics.m151739e(springSpec.getVisibilityThreshold(), obj3)) {
                animationSpecM3255k = AnimationSpecKt.m3255k(springSpec.getDampingRatio(), springSpec.getStiffness(), obj3);
            }
        }
        State stateM15832o2 = SnapshotStateKt.m15832o(animationSpecM3255k, composer, 0);
        Object objMo14909L4 = composer.mo14909L();
        if (objMo14909L4 == companion.m14946a()) {
            objMo14909L4 = ChannelKt.m158891b(-1, null, null, 6, null);
            composer.mo14902E(objMo14909L4);
        }
        final Channel channel = (Channel) objMo14909L4;
        boolean zMo14911N = ((((i3 & 14) ^ 6) > 4 && composer.mo14911N(obj)) || (i3 & 6) == 4) | composer.mo14911N(channel);
        Object objMo14909L5 = composer.mo14909L();
        if (zMo14911N || objMo14909L5 == companion.m14946a()) {
            objMo14909L5 = new Function0<Unit>() { // from class: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168105invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168105invoke() {
                    channel.mo147629A(obj);
                }
            };
            composer.mo14902E(objMo14909L5);
        }
        EffectsKt.m15222g((Function0) objMo14909L5, composer, 0);
        boolean zMo14911N2 = composer.mo14911N(channel) | composer.mo14911N(animatable) | composer.mo14935p(stateM15832o2) | composer.mo14935p(stateM15832o);
        Object objMo14909L6 = composer.mo14909L();
        if (zMo14911N2 || objMo14909L6 == companion.m14946a()) {
            objMo14909L6 = new AnimateAsStateKt$animateValueAsState$3$1(channel, animatable, stateM15832o2, stateM15832o, null);
            composer.mo14902E(objMo14909L6);
        }
        EffectsKt.m15220e(channel, (Function2) objMo14909L6, composer, 0);
        State stateM3188g = (State) mutableState.getValue();
        if (stateM3188g == null) {
            stateM3188g = animatable.m3188g();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3188g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Function1 m3214f(State state) {
        return (Function1) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final AnimationSpec m3215g(State state) {
        return (AnimationSpec) state.getValue();
    }
}
