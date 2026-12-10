package com.kursx.smartbook.navigation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.navigation.AppRouter", m151441f = "AppRouter.kt", m151442l = {376}, m151443m = "calculateBookConfig")
final class AppRouter$calculateBookConfig$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f111244l;

    /* JADX INFO: renamed from: m */
    Object f111245m;

    /* JADX INFO: renamed from: n */
    Object f111246n;

    /* JADX INFO: renamed from: o */
    Object f111247o;

    /* JADX INFO: renamed from: p */
    Object f111248p;

    /* JADX INFO: renamed from: q */
    Object f111249q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f111250r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ AppRouter f111251s;

    /* JADX INFO: renamed from: t */
    int f111252t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppRouter$calculateBookConfig$1(AppRouter appRouter, Continuation continuation) {
        super(continuation);
        this.f111251s = appRouter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f111250r = obj;
        this.f111252t |= Integer.MIN_VALUE;
        return this.f111251s.m104103q(null, null, null, null, this);
    }
}
