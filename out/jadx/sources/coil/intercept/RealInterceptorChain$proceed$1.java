package coil.intercept;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.RealInterceptorChain", m151441f = "RealInterceptorChain.kt", m151442l = {32}, m151443m = "proceed")
final class RealInterceptorChain$proceed$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f50173l;

    /* JADX INFO: renamed from: m */
    Object f50174m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f50175n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RealInterceptorChain f50176o;

    /* JADX INFO: renamed from: p */
    int f50177p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RealInterceptorChain$proceed$1(RealInterceptorChain realInterceptorChain, Continuation continuation) {
        super(continuation);
        this.f50176o = realInterceptorChain;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50175n = obj;
        this.f50177p |= Integer.MIN_VALUE;
        return this.f50176o.m43045g(null, this);
    }
}
