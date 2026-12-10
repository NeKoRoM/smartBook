package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", m151441f = "Scrollable.kt", m151442l = {893}, m151443m = "invokeSuspend")
final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Float>, Object> {

    /* JADX INFO: renamed from: l */
    Object f6394l;

    /* JADX INFO: renamed from: m */
    Object f6395m;

    /* JADX INFO: renamed from: n */
    int f6396n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ float f6397o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DefaultFlingBehavior f6398p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ScrollScope f6399q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultFlingBehavior$performFling$2(float f3, DefaultFlingBehavior defaultFlingBehavior, ScrollScope scrollScope, Continuation continuation) {
        super(2, continuation);
        this.f6397o = f3;
        this.f6398p = defaultFlingBehavior;
        this.f6399q = scrollScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultFlingBehavior$performFling$2(this.f6397o, this.f6398p, this.f6399q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultFlingBehavior$performFling$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f3;
        Ref.FloatRef floatRef;
        AnimationState animationState;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6396n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (Math.abs(this.f6397o) > 1.0f) {
                final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                floatRef2.f175966b = this.f6397o;
                final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                AnimationState animationStateM3272c = AnimationStateKt.m3272c(0.0f, this.f6397o, 0L, 0L, false, 28, null);
                try {
                    DecayAnimationSpec flingDecay = this.f6398p.getFlingDecay();
                    final ScrollScope scrollScope = this.f6399q;
                    final DefaultFlingBehavior defaultFlingBehavior = this.f6398p;
                    Function1<AnimationScope<Float, AnimationVector1D>, Unit> function1 = new Function1<AnimationScope<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4560b(AnimationScope animationScope) {
                            float fFloatValue = ((Number) animationScope.m3235e()).floatValue() - floatRef3.f175966b;
                            float fMo4568a = scrollScope.mo4568a(fFloatValue);
                            floatRef3.f175966b = ((Number) animationScope.m3235e()).floatValue();
                            floatRef2.f175966b = ((Number) animationScope.m3236f()).floatValue();
                            if (Math.abs(fFloatValue - fMo4568a) > 0.5f) {
                                animationScope.m3231a();
                            }
                            DefaultFlingBehavior defaultFlingBehavior2 = defaultFlingBehavior;
                            defaultFlingBehavior2.m4559f(defaultFlingBehavior2.getLastAnimationCycleCount() + 1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m4560b((AnimationScope) obj2);
                            return Unit.f175455a;
                        }
                    };
                    this.f6394l = floatRef2;
                    this.f6395m = animationStateM3272c;
                    this.f6396n = 1;
                    if (SuspendAnimationKt.m3554i(animationStateM3272c, flingDecay, false, function1, this, 2, null) == objF) {
                        return objF;
                    }
                    floatRef = floatRef2;
                    f3 = floatRef.f175966b;
                } catch (CancellationException unused) {
                    floatRef = floatRef2;
                    animationState = animationStateM3272c;
                    floatRef.f175966b = ((Number) animationState.m3262m()).floatValue();
                }
            } else {
                f3 = this.f6397o;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            animationState = (AnimationState) this.f6395m;
            floatRef = (Ref.FloatRef) this.f6394l;
            try {
                ResultKt.m150695b(obj);
            } catch (CancellationException unused2) {
                floatRef.f175966b = ((Number) animationState.m3262m()).floatValue();
            }
            f3 = floatRef.f175966b;
        }
        return Boxing.m151436d(f3);
    }
}
