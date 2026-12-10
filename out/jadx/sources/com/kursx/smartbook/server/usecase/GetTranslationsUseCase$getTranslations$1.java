package com.kursx.smartbook.server.usecase;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.usecase.GetTranslationsUseCase", m151441f = "GetTranslationsUseCase.kt", m151442l = {22, 29}, m151443m = "getTranslations-0E7RQCE")
final class GetTranslationsUseCase$getTranslations$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f115156l;

    /* JADX INFO: renamed from: m */
    Object f115157m;

    /* JADX INFO: renamed from: n */
    Object f115158n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f115159o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ GetTranslationsUseCase f115160p;

    /* JADX INFO: renamed from: q */
    int f115161q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetTranslationsUseCase$getTranslations$1(GetTranslationsUseCase getTranslationsUseCase, Continuation continuation) {
        super(continuation);
        this.f115160p = getTranslationsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f115159o = obj;
        this.f115161q |= Integer.MIN_VALUE;
        Object objM106575c = this.f115160p.m106575c(null, null, this);
        return objM106575c == IntrinsicsKt.m151432f() ? objM106575c : Result.m150684a(objM106575c);
    }
}
