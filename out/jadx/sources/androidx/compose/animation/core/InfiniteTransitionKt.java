package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0007*\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"", "label", "Landroidx/compose/animation/core/InfiniteTransition;", "c", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/InfiniteTransition;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationVector;", "V", "initialValue", "targetValue", "Landroidx/compose/animation/core/TwoWayConverter;", "typeConverter", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "animationSpec", "Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "", "a", "(Landroidx/compose/animation/core/InfiniteTransition;FFLandroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InfiniteTransitionKt {
    /* JADX INFO: renamed from: a */
    public static final State m3397a(InfiniteTransition infiniteTransition, float f3, float f4, InfiniteRepeatableSpec infiniteRepeatableSpec, String str, Composer composer, int i3, int i4) {
        String str2 = (i4 & 8) != 0 ? "FloatAnimation" : str;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-644770905, i3, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:316)");
        }
        int i5 = i3 << 3;
        State stateM3398b = m3398b(infiniteTransition, Float.valueOf(f3), Float.valueOf(f4), VectorConvertersKt.m3696i(FloatCompanionObject.f175956a), infiniteRepeatableSpec, str2, composer, (i3 & 1022) | (57344 & i5) | (i5 & 458752), 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3398b;
    }

    /* JADX INFO: renamed from: b */
    public static final State m3398b(final InfiniteTransition infiniteTransition, final Object obj, final Object obj2, TwoWayConverter twoWayConverter, final InfiniteRepeatableSpec infiniteRepeatableSpec, String str, Composer composer, int i3, int i4) {
        if ((i4 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1062847727, i3, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:260)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = infiniteTransition.new TransitionAnimationState(obj, obj2, twoWayConverter, infiniteRepeatableSpec, str2);
            composer.mo14902E(objMo14909L);
        }
        final InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) objMo14909L;
        boolean z2 = true;
        boolean z3 = ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14911N(obj)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14911N(obj2)) || (i3 & 384) == 256);
        if ((((57344 & i3) ^ 24576) <= 16384 || !composer.mo14911N(infiniteRepeatableSpec)) && (i3 & 24576) != 16384) {
            z2 = false;
        }
        boolean z4 = z3 | z2;
        Object objMo14909L2 = composer.mo14909L();
        if (z4 || objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168106invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168106invoke() {
                    if (Intrinsics.m151739e(obj, transitionAnimationState.getInitialValue()) && Intrinsics.m151739e(obj2, transitionAnimationState.getTargetValue())) {
                        return;
                    }
                    transitionAnimationState.m3392u(obj, obj2, infiniteRepeatableSpec);
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15222g((Function0) objMo14909L2, composer, 0);
        boolean zMo14911N = composer.mo14911N(infiniteTransition);
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14911N || objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    infiniteTransition.m3382f(transitionAnimationState);
                    final InfiniteTransition infiniteTransition2 = infiniteTransition;
                    final InfiniteTransition.TransitionAnimationState transitionAnimationState2 = transitionAnimationState;
                    return new DisposableEffectResult() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            infiniteTransition2.m3383j(transitionAnimationState2);
                        }
                    };
                }
            };
            composer.mo14902E(objMo14909L3);
        }
        EffectsKt.m15217b(transitionAnimationState, (Function1) objMo14909L3, composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return transitionAnimationState;
    }

    /* JADX INFO: renamed from: c */
    public static final InfiniteTransition m3399c(String str, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1013651573, i3, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new InfiniteTransition(str);
            composer.mo14902E(objMo14909L);
        }
        InfiniteTransition infiniteTransition = (InfiniteTransition) objMo14909L;
        infiniteTransition.m3384k(composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return infiniteTransition;
    }
}
