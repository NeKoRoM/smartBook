package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiEtymologyUseCase", m151441f = "AiEtymologyUseCase.kt", m151442l = {20}, m151443m = "invoke-yxL6bBk")
final class AiEtymologyUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115079l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiEtymologyUseCase f115080m;

    /* JADX INFO: renamed from: n */
    int f115081n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiEtymologyUseCase$invoke$1(AiEtymologyUseCase aiEtymologyUseCase, Continuation continuation) {
        super(continuation);
        this.f115080m = aiEtymologyUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115079l = obj;
        this.f115081n |= Integer.MIN_VALUE;
        return this.f115080m.mo15299w(null, null, null, null, this);
    }
}
