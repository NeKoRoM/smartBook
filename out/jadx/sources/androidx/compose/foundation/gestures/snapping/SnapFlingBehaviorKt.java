package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.json.C13832nb;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001ag\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b\u0019\u0010\u001a\u001am\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b\u001e\u0010\u001f\u001au\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\u00020\u0003*\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010&\u001a*\u0010+\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b+\u0010,\"\u001a\u00102\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063"}, m150671d2 = {"Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "snapLayoutInfoProvider", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "decayAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "snapAnimationSpec", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "o", "(Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", C13832nb.f102296q, "(Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "Landroidx/compose/foundation/gestures/ScrollScope;", "initialTargetOffset", "initialVelocity", "Landroidx/compose/foundation/gestures/snapping/ApproachAnimation;", "Landroidx/compose/animation/core/AnimationVector1D;", "animation", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "onAnimationStep", "Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "i", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLandroidx/compose/foundation/gestures/snapping/ApproachAnimation;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetOffset", "Landroidx/compose/animation/core/AnimationState;", "animationState", "f", "(Landroidx/compose/foundation/gestures/ScrollScope;FLandroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOffset", "animationSpec", "h", "(Landroidx/compose/foundation/gestures/ScrollScope;FFLandroidx/compose/animation/core/AnimationState;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "target", "l", "(FF)F", "Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem;", "snappingOffset", "lowerBound", "upperBound", "j", "(IFF)F", "Landroidx/compose/ui/unit/Dp;", "a", "F", "m", "()F", "MinFlingVelocityDp", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SnapFlingBehaviorKt {

    /* JADX INFO: renamed from: a */
    private static final float f7140a = C1840Dp.m23553h(CommonGatewayClient.CODE_400);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m4940f(final ScrollScope scrollScope, final float f3, AnimationState animationState, DecayAnimationSpec decayAnimationSpec, final Function1 function1, Continuation continuation) {
        SnapFlingBehaviorKt$animateDecay$1 snapFlingBehaviorKt$animateDecay$1;
        Ref.FloatRef floatRef;
        if (continuation instanceof SnapFlingBehaviorKt$animateDecay$1) {
            snapFlingBehaviorKt$animateDecay$1 = (SnapFlingBehaviorKt$animateDecay$1) continuation;
            int i3 = snapFlingBehaviorKt$animateDecay$1.f7145p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateDecay$1.f7145p = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuation);
            }
        } else {
            snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuation);
        }
        Object obj = snapFlingBehaviorKt$animateDecay$1.f7144o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = snapFlingBehaviorKt$animateDecay$1.f7145p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            boolean z2 = ((Number) animationState.m3262m()).floatValue() == 0.0f;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function2 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4950b(AnimationScope animationScope) {
                    if (Math.abs(((Number) animationScope.m3235e()).floatValue()) < Math.abs(f3)) {
                        SnapFlingBehaviorKt.m4941g(animationScope, scrollScope, function1, ((Number) animationScope.m3235e()).floatValue() - floatRef2.f175966b);
                        floatRef2.f175966b = ((Number) animationScope.m3235e()).floatValue();
                        return;
                    }
                    float fM4946l = SnapFlingBehaviorKt.m4946l(((Number) animationScope.m3235e()).floatValue(), f3);
                    SnapFlingBehaviorKt.m4941g(animationScope, scrollScope, function1, fM4946l - floatRef2.f175966b);
                    animationScope.m3231a();
                    floatRef2.f175966b = fM4946l;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4950b((AnimationScope) obj2);
                    return Unit.f175455a;
                }
            };
            snapFlingBehaviorKt$animateDecay$1.f7142m = animationState;
            snapFlingBehaviorKt$animateDecay$1.f7143n = floatRef2;
            snapFlingBehaviorKt$animateDecay$1.f7141l = f3;
            snapFlingBehaviorKt$animateDecay$1.f7145p = 1;
            if (SuspendAnimationKt.m3553h(animationState, decayAnimationSpec, !z2, function2, snapFlingBehaviorKt$animateDecay$1) == objF) {
                return objF;
            }
            floatRef = floatRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = snapFlingBehaviorKt$animateDecay$1.f7141l;
            floatRef = (Ref.FloatRef) snapFlingBehaviorKt$animateDecay$1.f7143n;
            animationState = (AnimationState) snapFlingBehaviorKt$animateDecay$1.f7142m;
            ResultKt.m150695b(obj);
        }
        return new AnimationResult(Boxing.m151436d(f3 - floatRef.f175966b), animationState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m4941g(AnimationScope animationScope, ScrollScope scrollScope, Function1 function1, float f3) {
        float fMo4568a = scrollScope.mo4568a(f3);
        function1.invoke(Float.valueOf(fMo4568a));
        if (Math.abs(f3 - fMo4568a) > 0.5f) {
            animationScope.m3231a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: h */
    public static final Object m4942h(final ScrollScope scrollScope, float f3, final float f4, AnimationState animationState, AnimationSpec animationSpec, final Function1 function1, Continuation continuation) {
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$1;
        float f5;
        Ref.FloatRef floatRef;
        float f6;
        AnimationState animationState2;
        if (continuation instanceof SnapFlingBehaviorKt$animateWithTarget$1) {
            snapFlingBehaviorKt$animateWithTarget$1 = (SnapFlingBehaviorKt$animateWithTarget$1) continuation;
            int i3 = snapFlingBehaviorKt$animateWithTarget$1.f7155q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateWithTarget$1.f7155q = i3 - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuation);
            }
        } else {
            snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuation);
        }
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$2 = snapFlingBehaviorKt$animateWithTarget$1;
        Object obj = snapFlingBehaviorKt$animateWithTarget$2.f7154p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = snapFlingBehaviorKt$animateWithTarget$2.f7155q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            float fFloatValue = ((Number) animationState.m3262m()).floatValue();
            Float fM151436d = Boxing.m151436d(f3);
            boolean z2 = ((Number) animationState.m3262m()).floatValue() == 0.0f;
            Function1<AnimationScope<Float, AnimationVector1D>, Unit> function2 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateWithTarget$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4951b(AnimationScope animationScope) {
                    float fM4946l = SnapFlingBehaviorKt.m4946l(((Number) animationScope.m3235e()).floatValue(), f4);
                    float f7 = fM4946l - floatRef2.f175966b;
                    float fMo4568a = scrollScope.mo4568a(f7);
                    function1.invoke(Float.valueOf(fMo4568a));
                    if (Math.abs(f7 - fMo4568a) > 0.5f || fM4946l != ((Number) animationScope.m3235e()).floatValue()) {
                        animationScope.m3231a();
                    }
                    floatRef2.f175966b += fMo4568a;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4951b((AnimationScope) obj2);
                    return Unit.f175455a;
                }
            };
            snapFlingBehaviorKt$animateWithTarget$2.f7152n = animationState;
            snapFlingBehaviorKt$animateWithTarget$2.f7153o = floatRef2;
            f5 = f3;
            snapFlingBehaviorKt$animateWithTarget$2.f7150l = f5;
            snapFlingBehaviorKt$animateWithTarget$2.f7151m = fFloatValue;
            snapFlingBehaviorKt$animateWithTarget$2.f7155q = 1;
            if (SuspendAnimationKt.m3555j(animationState, fM151436d, animationSpec, !z2, function2, snapFlingBehaviorKt$animateWithTarget$2) == objF) {
                return objF;
            }
            floatRef = floatRef2;
            f6 = fFloatValue;
            animationState2 = animationState;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f6 = snapFlingBehaviorKt$animateWithTarget$2.f7151m;
            float f7 = snapFlingBehaviorKt$animateWithTarget$2.f7150l;
            floatRef = (Ref.FloatRef) snapFlingBehaviorKt$animateWithTarget$2.f7153o;
            AnimationState animationState3 = (AnimationState) snapFlingBehaviorKt$animateWithTarget$2.f7152n;
            ResultKt.m150695b(obj);
            f5 = f7;
            animationState2 = animationState3;
        }
        return new AnimationResult(Boxing.m151436d(f5 - floatRef.f175966b), AnimationStateKt.m3276g(animationState2, 0.0f, m4946l(((Number) animationState2.m3262m()).floatValue(), f6), 0L, 0L, false, 29, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Object m4943i(ScrollScope scrollScope, float f3, float f4, ApproachAnimation approachAnimation, Function1 function1, Continuation continuation) {
        return approachAnimation.mo4887a(scrollScope, Boxing.m151436d(f3), Boxing.m151436d(f4), function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX INFO: renamed from: j */
    public static final float m4944j(int i3, float f3, float f4) {
        FinalSnappingItem.Companion companion = FinalSnappingItem.INSTANCE;
        if (FinalSnappingItem.m4894f(i3, companion.m4898a())) {
            if (Math.abs(f4) <= Math.abs(f3)) {
                f3 = f4;
            }
        } else if (FinalSnappingItem.m4894f(i3, companion.m4899b())) {
            f3 = f4;
        } else if (!FinalSnappingItem.m4894f(i3, companion.m4900c())) {
            f3 = 0.0f;
        }
        if (m4945k(f3)) {
            return f3;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: k */
    private static final boolean m4945k(float f3) {
        return (f3 == Float.POSITIVE_INFINITY || f3 == Float.NEGATIVE_INFINITY) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final float m4946l(float f3, float f4) {
        if (f4 == 0.0f) {
            return 0.0f;
        }
        return f4 > 0.0f ? RangesKt.m151906g(f3, f4) : RangesKt.m151902c(f3, f4);
    }

    /* JADX INFO: renamed from: m */
    public static final float m4947m() {
        return f7140a;
    }

    /* JADX INFO: renamed from: n */
    public static final TargetedFlingBehavior m4948n(SnapLayoutInfoProvider snapLayoutInfoProvider, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1921733134, i3, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (SnapFlingBehavior.kt:256)");
        }
        Object obj = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        DecayAnimationSpec decayAnimationSpecM3168b = SplineBasedFloatDecayAnimationSpec_androidKt.m3168b(composer, 0);
        boolean zMo14935p = composer.mo14935p(decayAnimationSpecM3168b) | ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(snapLayoutInfoProvider)) || (i3 & 6) == 4) | composer.mo14935p(obj);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = m4949o(snapLayoutInfoProvider, decayAnimationSpecM3168b, AnimationSpecKt.m3256l(0.0f, 400.0f, null, 5, null));
            composer.mo14902E(objMo14909L);
        }
        TargetedFlingBehavior targetedFlingBehavior = (TargetedFlingBehavior) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return targetedFlingBehavior;
    }

    /* JADX INFO: renamed from: o */
    public static final TargetedFlingBehavior m4949o(SnapLayoutInfoProvider snapLayoutInfoProvider, DecayAnimationSpec decayAnimationSpec, AnimationSpec animationSpec) {
        return new SnapFlingBehavior(snapLayoutInfoProvider, decayAnimationSpec, animationSpec);
    }
}
