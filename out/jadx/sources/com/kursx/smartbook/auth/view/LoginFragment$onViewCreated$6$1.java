package com.kursx.smartbook.auth.view;

import android.widget.EditText;
import android.widget.Toast;
import com.kursx.smartbook.auth.LoginViewModel;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.view.LoginFragment$onViewCreated$6$1", m151441f = "LoginFragment.kt", m151442l = {151}, m151443m = "invokeSuspend")
final class LoginFragment$onViewCreated$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105977l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoginFragment f105978m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginFragment$onViewCreated$6$1(LoginFragment loginFragment, Continuation continuation) {
        super(2, continuation);
        this.f105978m = loginFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoginFragment$onViewCreated$6$1(this.f105978m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LoginFragment$onViewCreated$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM100137i;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105977l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            EditText email = this.f105978m.m100236f0().f105843e.f105865b;
            Intrinsics.m151743i(email, "email");
            String strM108775H = ViewExtensionsKt.m108775H(email);
            if (!new Regex("^(?!\\.)(?!.*\\.{2,})[\\w\\d!#$%&'*+\\-/=?^_`.{|}~]+@[\\w\\d\\-]+(\\.[\\w\\d\\-]+)*(\\.[\\w\\d\\-]{2,})$").m157911i(strM108775H)) {
                Toast.makeText(this.f105978m.requireContext(), "Wrong email", 1).show();
                return Unit.f175455a;
            }
            LoginViewModel loginViewModelM100237j0 = this.f105978m.m100237j0();
            this.f105977l = 1;
            objM100137i = loginViewModelM100237j0.m100137i(strM108775H, this);
            if (objM100137i == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM100137i = ((Result) obj).getValue();
        }
        LoginFragment loginFragment = this.f105978m;
        if (Result.m150691i(objM100137i)) {
            Toast.makeText(loginFragment.requireContext(), "Check your email", 1).show();
        }
        LoginFragment loginFragment2 = this.f105978m;
        Throwable thM150688e = Result.m150688e(objM100137i);
        if (thM150688e != null) {
            loginFragment2.m100239m0(thM150688e, MapsKt.m151196g(TuplesKt.m150704a(Boxing.m151437e(404), "User not found")));
        }
        return Unit.f175455a;
    }
}
