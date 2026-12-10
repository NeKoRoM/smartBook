package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiDefinitionsUseCase", m151441f = "AiDefinitionsUseCase.kt", m151442l = {20}, m151443m = "invoke-yxL6bBk")
final class AiDefinitionsUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115071l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiDefinitionsUseCase f115072m;

    /* JADX INFO: renamed from: n */
    int f115073n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiDefinitionsUseCase$invoke$1(AiDefinitionsUseCase aiDefinitionsUseCase, Continuation continuation) {
        super(continuation);
        this.f115072m = aiDefinitionsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115071l = obj;
        this.f115073n |= Integer.MIN_VALUE;
        return this.f115072m.mo15299w(null, null, null, null, this);
    }
}
