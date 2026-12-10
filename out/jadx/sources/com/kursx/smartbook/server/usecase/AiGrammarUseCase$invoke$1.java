package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiGrammarUseCase", m151441f = "AiGrammarUseCase.kt", m151442l = {19}, m151443m = "invoke-BWLJW6A")
final class AiGrammarUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115105l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiGrammarUseCase f115106m;

    /* JADX INFO: renamed from: n */
    int f115107n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiGrammarUseCase$invoke$1(AiGrammarUseCase aiGrammarUseCase, Continuation continuation) {
        super(continuation);
        this.f115106m = aiGrammarUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115105l = obj;
        this.f115107n |= Integer.MIN_VALUE;
        return this.f115106m.mo2346z(null, null, null, this);
    }
}
