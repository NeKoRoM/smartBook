package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiTranscriptionUseCase", m151441f = "AiTranscriptionUseCase.kt", m151442l = {20}, m151443m = "invoke-BWLJW6A")
final class AiTranscriptionUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115130l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiTranscriptionUseCase f115131m;

    /* JADX INFO: renamed from: n */
    int f115132n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiTranscriptionUseCase$invoke$1(AiTranscriptionUseCase aiTranscriptionUseCase, Continuation continuation) {
        super(continuation);
        this.f115131m = aiTranscriptionUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115130l = obj;
        this.f115132n |= Integer.MIN_VALUE;
        return this.f115131m.mo2346z(null, null, null, this);
    }
}
