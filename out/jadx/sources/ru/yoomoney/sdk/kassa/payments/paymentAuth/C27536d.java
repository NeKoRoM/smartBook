package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.d */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {170}, m151443m = "tokenIssueInit")
public final class C27536d extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f193231l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27530b f193232m;

    /* JADX INFO: renamed from: n */
    public int f193233n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27536d(C27530b c27530b, Continuation continuation) {
        super(continuation);
        this.f193232m = c27530b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f193231l = obj;
        this.f193233n |= Integer.MIN_VALUE;
        return this.f193232m.m167089h(this, null, false);
    }
}
