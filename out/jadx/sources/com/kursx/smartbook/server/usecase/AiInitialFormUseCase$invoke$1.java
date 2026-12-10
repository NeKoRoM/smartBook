package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.AiInitialFormUseCase", m151441f = "AiInitialFormUseCase.kt", m151442l = {21}, m151443m = "invoke-BWLJW6A")
final class AiInitialFormUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f115113l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AiInitialFormUseCase f115114m;

    /* JADX INFO: renamed from: n */
    int f115115n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AiInitialFormUseCase$invoke$1(AiInitialFormUseCase aiInitialFormUseCase, Continuation continuation) {
        super(continuation);
        this.f115114m = aiInitialFormUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115113l = obj;
        this.f115115n |= Integer.MIN_VALUE;
        return this.f115114m.mo2346z(null, null, null, this);
    }
}
