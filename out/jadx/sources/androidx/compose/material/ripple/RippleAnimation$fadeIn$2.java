package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2", m151441f = "RippleAnimation.kt", m151442l = {}, m151443m = "invokeSuspend")
final class RippleAnimation$fadeIn$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {

    /* JADX INFO: renamed from: l */
    int f15649l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f15650m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RippleAnimation f15651n;

    /* JADX INFO: renamed from: androidx.compose.material.ripple.RippleAnimation$fadeIn$2$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$1", m151441f = "RippleAnimation.kt", m151442l = {86}, m151443m = "invokeSuspend")
    static final class C11371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f15652l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ RippleAnimation f15653m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11371(RippleAnimation rippleAnimation, Continuation continuation) {
            super(2, continuation);
            this.f15653m = rippleAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C11371(this.f15653m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C11371) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f15652l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Animatable animatable = this.f15653m.animatedAlpha;
                Float fM151436d = Boxing.m151436d(1.0f);
                TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(75, 0, EasingKt.m3363e(), 2, null);
                this.f15652l = 1;
                if (Animatable.m3181f(animatable, fM151436d, tweenSpecM3258n, null, null, this, 12, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.ripple.RippleAnimation$fadeIn$2$2 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$2", m151441f = "RippleAnimation.kt", m151442l = {92}, m151443m = "invokeSuspend")
    static final class C11382 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f15654l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ RippleAnimation f15655m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11382(RippleAnimation rippleAnimation, Continuation continuation) {
            super(2, continuation);
            this.f15655m = rippleAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C11382(this.f15655m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C11382) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f15654l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Animatable animatable = this.f15655m.animatedRadiusPercent;
                Float fM151436d = Boxing.m151436d(1.0f);
                TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(225, 0, EasingKt.m3362d(), 2, null);
                this.f15654l = 1;
                if (Animatable.m3181f(animatable, fM151436d, tweenSpecM3258n, null, null, this, 12, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.ripple.RippleAnimation$fadeIn$2$3 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.material.ripple.RippleAnimation$fadeIn$2$3", m151441f = "RippleAnimation.kt", m151442l = {98}, m151443m = "invokeSuspend")
    static final class C11393 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f15656l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ RippleAnimation f15657m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11393(RippleAnimation rippleAnimation, Continuation continuation) {
            super(2, continuation);
            this.f15657m = rippleAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C11393(this.f15657m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C11393) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f15656l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Animatable animatable = this.f15657m.animatedCenterPercent;
                Float fM151436d = Boxing.m151436d(1.0f);
                TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(225, 0, EasingKt.m3363e(), 2, null);
                this.f15656l = 1;
                if (Animatable.m3181f(animatable, fM151436d, tweenSpecM3258n, null, null, this, 12, null) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RippleAnimation$fadeIn$2(RippleAnimation rippleAnimation, Continuation continuation) {
        super(2, continuation);
        this.f15651n = rippleAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RippleAnimation$fadeIn$2 rippleAnimation$fadeIn$2 = new RippleAnimation$fadeIn$2(this.f15651n, continuation);
        rippleAnimation$fadeIn$2.f15650m = obj;
        return rippleAnimation$fadeIn$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RippleAnimation$fadeIn$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f15649l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f15650m;
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11371(this.f15651n, null), 3, null);
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11382(this.f15651n, null), 3, null);
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C11393(this.f15651n, null), 3, null);
    }
}
