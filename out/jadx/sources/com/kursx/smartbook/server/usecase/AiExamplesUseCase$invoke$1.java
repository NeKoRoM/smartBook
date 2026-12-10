package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiExamplesUseCase", m151441f = "AiExamplesUseCase.kt", m151442l = {20}, m151443m = "invoke-BWLJW6A")
final class AiExamplesUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115087l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiExamplesUseCase f115088m;

    /* JADX INFO: renamed from: n */
    int f115089n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiExamplesUseCase$invoke$1(AiExamplesUseCase aiExamplesUseCase, Continuation continuation) {
        super(continuation);
        this.f115088m = aiExamplesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115087l = obj;
        this.f115089n |= Integer.MIN_VALUE;
        return this.f115088m.mo2346z(null, null, null, this);
    }
}
