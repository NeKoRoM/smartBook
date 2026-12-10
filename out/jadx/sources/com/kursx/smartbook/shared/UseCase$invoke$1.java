package com.kursx.smartbook.shared;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.UseCase", m151441f = "UseCase.kt", m151442l = {13, 19}, m151443m = "invoke")
final class UseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f118031l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ UseCase f118032m;

    /* JADX INFO: renamed from: n */
    int f118033n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UseCase$invoke$1(UseCase useCase, Continuation continuation) {
        super(continuation);
        this.f118032m = useCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118031l = obj;
        this.f118033n |= Integer.MIN_VALUE;
        return this.f118032m.m108575b(null, this);
    }
}
