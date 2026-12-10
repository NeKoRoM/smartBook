package com.kursx.smartbook.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.LoginViewModel", m151441f = "LoginViewModel.kt", m151442l = {23}, m151443m = "google-gIAlu-s")
final class LoginViewModel$google$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f105768l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoginViewModel f105769m;

    /* JADX INFO: renamed from: n */
    int f105770n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginViewModel$google$1(LoginViewModel loginViewModel, Continuation continuation) {
        super(continuation);
        this.f105769m = loginViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f105768l = obj;
        this.f105770n |= Integer.MIN_VALUE;
        Object objM100135g = this.f105769m.m100135g(null, this);
        return objM100135g == IntrinsicsKt.m151432f() ? objM100135g : Result.m150684a(objM100135g);
    }
}
