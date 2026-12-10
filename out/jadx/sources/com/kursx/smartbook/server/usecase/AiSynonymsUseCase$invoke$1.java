package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiSynonymsUseCase", m151441f = "AiSynonymsUseCase.kt", m151442l = {20}, m151443m = "invoke-BWLJW6A")
final class AiSynonymsUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115121l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiSynonymsUseCase f115122m;

    /* JADX INFO: renamed from: n */
    int f115123n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiSynonymsUseCase$invoke$1(AiSynonymsUseCase aiSynonymsUseCase, Continuation continuation) {
        super(continuation);
        this.f115122m = aiSynonymsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115121l = obj;
        this.f115123n |= Integer.MIN_VALUE;
        return this.f115122m.mo2346z(null, null, null, this);
    }
}
