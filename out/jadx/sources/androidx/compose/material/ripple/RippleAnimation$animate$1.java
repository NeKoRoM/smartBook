package androidx.compose.material.ripple;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.ripple.RippleAnimation", m151441f = "RippleAnimation.kt", m151442l = {77, 79, 80}, m151443m = "animate")
final class RippleAnimation$animate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f15645l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f15646m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RippleAnimation f15647n;

    /* JADX INFO: renamed from: o */
    int f15648o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RippleAnimation$animate$1(RippleAnimation rippleAnimation, Continuation continuation) {
        super(continuation);
        this.f15647n = rippleAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f15646m = obj;
        this.f15648o |= Integer.MIN_VALUE;
        return this.f15647n.m10634d(this);
    }
}
