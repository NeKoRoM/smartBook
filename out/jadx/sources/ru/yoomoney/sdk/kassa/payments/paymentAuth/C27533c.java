package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import com.google.android.gms.drive.MetadataChangeSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.c */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.ApiV3PaymentAuthRepository", m151441f = "ApiV3PaymentAuthRepository.kt", m151442l = {123, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "getPaymentAuthType")
public final class C27533c extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    public C27530b f193225l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f193226m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C27530b f193227n;

    /* JADX INFO: renamed from: o */
    public int f193228o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27533c(C27530b c27530b, Continuation continuation) {
        super(continuation);
        this.f193227n = c27530b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f193226m = obj;
        this.f193228o |= Integer.MIN_VALUE;
        return this.f193227n.mo167082a(this, null, false);
    }
}
