package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import com.google.protobuf.DescriptorProtos;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.o1 */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.RequestPaymentAuthUseCaseImpl", m151441f = "RequestPaymentAuthUseCaseImpl.kt", m151442l = {DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER}, m151443m = "startPaymentAuth")
public final class C27585o1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public C27588p1 f193361l;

    /* JADX INFO: renamed from: m */
    public boolean f193362m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f193363n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C27588p1 f193364o;

    /* JADX INFO: renamed from: p */
    public int f193365p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27585o1(C27588p1 c27588p1, Continuation continuation) {
        super(continuation);
        this.f193364o = c27588p1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f193363n = obj;
        this.f193365p |= Integer.MIN_VALUE;
        return this.f193364o.mo167097a(this, null, false);
    }
}
