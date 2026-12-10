package coil.intercept;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "coil.intercept.EngineInterceptor", m151441f = "EngineInterceptor.kt", m151442l = {75}, m151443m = "intercept")
final class EngineInterceptor$intercept$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f50141l;

    /* JADX INFO: renamed from: m */
    Object f50142m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f50143n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ EngineInterceptor f50144o;

    /* JADX INFO: renamed from: p */
    int f50145p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EngineInterceptor$intercept$1(EngineInterceptor engineInterceptor, Continuation continuation) {
        super(continuation);
        this.f50144o = engineInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50143n = obj;
        this.f50145p |= Integer.MIN_VALUE;
        return this.f50144o.mo43031a(null, this);
    }
}
