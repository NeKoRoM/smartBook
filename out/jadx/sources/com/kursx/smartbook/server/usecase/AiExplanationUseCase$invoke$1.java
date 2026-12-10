package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiExplanationUseCase", m151441f = "AiExplanationUseCase.kt", m151442l = {21}, m151443m = "invoke-BWLJW6A")
final class AiExplanationUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115096l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiExplanationUseCase f115097m;

    /* JADX INFO: renamed from: n */
    int f115098n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiExplanationUseCase$invoke$1(AiExplanationUseCase aiExplanationUseCase, Continuation continuation) {
        super(continuation);
        this.f115097m = aiExplanationUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115096l = obj;
        this.f115098n |= Integer.MIN_VALUE;
        return this.f115097m.mo2346z(null, null, null, this);
    }
}
