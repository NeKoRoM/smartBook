package com.kursx.smartbook.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.LoginViewModel", m151441f = "LoginViewModel.kt", m151442l = {19}, m151443m = "login-0E7RQCE")
final class LoginViewModel$login$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f105771l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoginViewModel f105772m;

    /* JADX INFO: renamed from: n */
    int f105773n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginViewModel$login$1(LoginViewModel loginViewModel, Continuation continuation) {
        super(continuation);
        this.f105772m = loginViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f105771l = obj;
        this.f105773n |= Integer.MIN_VALUE;
        Object objM100136h = this.f105772m.m100136h(null, null, this);
        return objM100136h == IntrinsicsKt.m151432f() ? objM100136h : Result.m150684a(objM100136h);
    }
}
