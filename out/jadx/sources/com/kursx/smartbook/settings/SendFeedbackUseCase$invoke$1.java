package com.kursx.smartbook.settings;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.SendFeedbackUseCase", m151441f = "SendFeedbackUseCase.kt", m151442l = {20}, m151443m = "invoke-gIAlu-s")
final class SendFeedbackUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f115467l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f115468m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SendFeedbackUseCase f115469n;

    /* JADX INFO: renamed from: o */
    int f115470o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SendFeedbackUseCase$invoke$1(SendFeedbackUseCase sendFeedbackUseCase, Continuation continuation) {
        super(continuation);
        this.f115469n = sendFeedbackUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115468m = obj;
        this.f115470o |= Integer.MIN_VALUE;
        Object objM106710a = this.f115469n.m106710a(null, this);
        return objM106710a == IntrinsicsKt.m151432f() ? objM106710a : Result.m150684a(objM106710a);
    }
}
