package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.p005ui.unit.IntOffset;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", m151441f = "LazyLayoutItemAnimation.kt", m151442l = {151, 158}, m151443m = "invokeSuspend")
final class LazyLayoutItemAnimation$animatePlacementDelta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f8634l;

    /* JADX INFO: renamed from: m */
    int f8635m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LazyLayoutItemAnimation f8636n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FiniteAnimationSpec f8637o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ long f8638p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutItemAnimation$animatePlacementDelta$1(LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, long j3, Continuation continuation) {
        super(2, continuation);
        this.f8636n = lazyLayoutItemAnimation;
        this.f8637o = finiteAnimationSpec;
        this.f8638p = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animatePlacementDelta$1(this.f8636n, this.f8637o, this.f8638p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LazyLayoutItemAnimation$animatePlacementDelta$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a9 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FiniteAnimationSpec finiteAnimationSpec;
        FiniteAnimationSpec finiteAnimationSpec2;
        FiniteAnimationSpec finiteAnimationSpec3;
        Animatable animatable;
        IntOffset intOffsetM23595b;
        Function1<Animatable<IntOffset, AnimationVector2D>, Unit> function1;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f8635m;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    finiteAnimationSpec2 = (FiniteAnimationSpec) this.f8634l;
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                this.f8636n.m6169G(false);
                this.f8636n.isRunningMovingAwayAnimation = false;
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            if (this.f8636n.placementDeltaAnimation.m3195p()) {
                FiniteAnimationSpec finiteAnimationSpec4 = this.f8637o;
                finiteAnimationSpec = finiteAnimationSpec4 instanceof SpringSpec ? (SpringSpec) finiteAnimationSpec4 : LazyLayoutItemAnimationKt.f8649a;
            } else {
                finiteAnimationSpec = this.f8637o;
            }
            finiteAnimationSpec2 = finiteAnimationSpec;
            if (!this.f8636n.placementDeltaAnimation.m3195p()) {
                Animatable animatable2 = this.f8636n.placementDeltaAnimation;
                IntOffset intOffsetM23595b2 = IntOffset.m23595b(this.f8638p);
                this.f8634l = finiteAnimationSpec2;
                this.f8635m = 1;
                if (animatable2.m3196t(intOffsetM23595b2, this) == objF) {
                    return objF;
                }
            }
            finiteAnimationSpec3 = finiteAnimationSpec2;
            final long jM23604k = IntOffset.m23604k(((IntOffset) this.f8636n.placementDeltaAnimation.m3192m()).getPackedValue(), this.f8638p);
            animatable = this.f8636n.placementDeltaAnimation;
            intOffsetM23595b = IntOffset.m23595b(jM23604k);
            final LazyLayoutItemAnimation lazyLayoutItemAnimation = this.f8636n;
            function1 = new Function1<Animatable<IntOffset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m6206b(Animatable animatable3) {
                    lazyLayoutItemAnimation.m6170H(IntOffset.m23604k(((IntOffset) animatable3.m3192m()).getPackedValue(), jM23604k));
                    lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m6206b((Animatable) obj2);
                    return Unit.f175455a;
                }
            };
            this.f8634l = null;
            this.f8635m = 2;
            if (Animatable.m3181f(animatable, intOffsetM23595b, finiteAnimationSpec3, null, function1, this, 4, null) == objF) {
                return objF;
            }
            this.f8636n.m6169G(false);
            this.f8636n.isRunningMovingAwayAnimation = false;
            return Unit.f175455a;
            this.f8636n.onLayerPropertyChanged.invoke();
            finiteAnimationSpec3 = finiteAnimationSpec2;
            final long jM23604k2 = IntOffset.m23604k(((IntOffset) this.f8636n.placementDeltaAnimation.m3192m()).getPackedValue(), this.f8638p);
            animatable = this.f8636n.placementDeltaAnimation;
            intOffsetM23595b = IntOffset.m23595b(jM23604k2);
            final LazyLayoutItemAnimation lazyLayoutItemAnimation2 = this.f8636n;
            function1 = new Function1<Animatable<IntOffset, AnimationVector2D>, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m6206b(Animatable animatable3) {
                    lazyLayoutItemAnimation2.m6170H(IntOffset.m23604k(((IntOffset) animatable3.m3192m()).getPackedValue(), jM23604k2));
                    lazyLayoutItemAnimation2.onLayerPropertyChanged.invoke();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m6206b((Animatable) obj2);
                    return Unit.f175455a;
                }
            };
            this.f8634l = null;
            this.f8635m = 2;
            if (Animatable.m3181f(animatable, intOffsetM23595b, finiteAnimationSpec3, null, function1, this, 4, null) == objF) {
                return objF;
            }
            this.f8636n.m6169G(false);
            this.f8636n.isRunningMovingAwayAnimation = false;
        } catch (CancellationException unused) {
        }
        return Unit.f175455a;
    }
}
