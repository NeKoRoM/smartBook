package com.kursx.smartbook.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.LoginViewModel", m151441f = "LoginViewModel.kt", m151442l = {27}, m151443m = "resetPassword-gIAlu-s")
final class LoginViewModel$resetPassword$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f105774l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoginViewModel f105775m;

    /* JADX INFO: renamed from: n */
    int f105776n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginViewModel$resetPassword$1(LoginViewModel loginViewModel, Continuation continuation) {
        super(continuation);
        this.f105775m = loginViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f105774l = obj;
        this.f105776n |= Integer.MIN_VALUE;
        Object objM100137i = this.f105775m.m100137i(null, this);
        return objM100137i == IntrinsicsKt.m151432f() ? objM100137i : Result.m150684a(objM100137i);
    }
}
