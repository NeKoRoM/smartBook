package androidx.compose.animation.core;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u00020\u0005H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "V", "Landroidx/compose/animation/core/AnimationVector;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1", m151441f = "DeferredTargetAnimation.kt", m151442l = {77}, m151443m = "invokeSuspend")
final class DeferredTargetAnimation$updateTarget$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f4915l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Animatable f4916m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DeferredTargetAnimation f4917n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Object f4918o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ FiniteAnimationSpec f4919p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeferredTargetAnimation$updateTarget$1(Animatable animatable, DeferredTargetAnimation deferredTargetAnimation, Object obj, FiniteAnimationSpec finiteAnimationSpec, Continuation continuation) {
        super(2, continuation);
        this.f4916m = animatable;
        this.f4917n = deferredTargetAnimation;
        this.f4918o = obj;
        this.f4919p = finiteAnimationSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeferredTargetAnimation$updateTarget$1(this.f4916m, this.f4917n, this.f4918o, this.f4919p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DeferredTargetAnimation$updateTarget$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f4915l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (!Intrinsics.m151739e(this.f4916m.m3190k(), this.f4917n.m3346b())) {
                Animatable animatable = this.f4916m;
                Object obj2 = this.f4918o;
                FiniteAnimationSpec finiteAnimationSpec = this.f4919p;
                this.f4915l = 1;
                if (Animatable.m3181f(animatable, obj2, finiteAnimationSpec, null, null, this, 12, null) == objF) {
                    return objF;
                }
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
