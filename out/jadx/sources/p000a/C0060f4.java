package p000a;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: a.f4 */
/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetPaymentTokenWithPurchaseUseCase", m151441f = "GetPaymentTokenWithPurchaseUseCase.kt", m151442l = {102}, m151443m = "tryRetryWithoutBnpl")
public final class C0060f4 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f398l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0160p4 f399m;

    /* JADX INFO: renamed from: n */
    public int f400n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0060f4(C0160p4 c0160p4, Continuation continuation) {
        super(continuation);
        this.f399m = c0160p4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f398l = obj;
        this.f400n |= Integer.MIN_VALUE;
        return C0160p4.m129d(this.f399m, null, null, this);
    }
}
