package p000a;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.n */
/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentOrderUseCase", m151441f = "GetPaymentOrderUseCase.kt", m151442l = {88}, m151443m = "emitResponseWithHttpCode")
public final class C0135n extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public C0106k0 f747l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f748m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0106k0 f749n;

    /* JADX INFO: renamed from: o */
    public int f750o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0135n(C0106k0 c0106k0, Continuation continuation) {
        super(continuation);
        this.f749n = c0106k0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f748m = obj;
        this.f750o |= Integer.MIN_VALUE;
        return C0106k0.m107d(this.f749n, null, null, null, this);
    }
}
