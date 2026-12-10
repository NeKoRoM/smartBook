package com.kursx.smartbook.store;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.SendPaymentTokenUseCase", m151441f = "SendPaymentToken.kt", m151442l = {29}, m151443m = "invoke-BWLJW6A")
final class SendPaymentTokenUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f119106l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SendPaymentTokenUseCase f119107m;

    /* JADX INFO: renamed from: n */
    int f119108n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SendPaymentTokenUseCase$invoke$1(SendPaymentTokenUseCase sendPaymentTokenUseCase, Continuation continuation) {
        super(continuation);
        this.f119107m = sendPaymentTokenUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f119106l = obj;
        this.f119108n |= Integer.MIN_VALUE;
        return this.f119107m.mo2346z(null, null, null, this);
    }
}
