package com.kursx.smartbook.auth;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.RegistrationViewModel", m151441f = "RegistrationViewModel.kt", m151442l = {14}, m151443m = "register-0E7RQCE")
final class RegistrationViewModel$register$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f105814l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ RegistrationViewModel f105815m;

    /* JADX INFO: renamed from: n */
    int f105816n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RegistrationViewModel$register$1(RegistrationViewModel registrationViewModel, Continuation continuation) {
        super(continuation);
        this.f105815m = registrationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f105814l = obj;
        this.f105816n |= Integer.MIN_VALUE;
        Object objM100140g = this.f105815m.m100140g(null, null, this);
        return objM100140g == IntrinsicsKt.m151432f() ? objM100140g : Result.m150684a(objM100140g);
    }
}
