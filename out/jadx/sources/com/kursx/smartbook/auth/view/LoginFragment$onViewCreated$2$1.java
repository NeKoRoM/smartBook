package com.kursx.smartbook.auth.view;

import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.auth.LoginViewModel;
import com.unity3d.services.UnityAdsConstants;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.view.LoginFragment$onViewCreated$2$1", m151441f = "LoginFragment.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS}, m151443m = "invokeSuspend")
final class LoginFragment$onViewCreated$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105973l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoginFragment f105974m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f105975n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f105976o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginFragment$onViewCreated$2$1(LoginFragment loginFragment, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f105974m = loginFragment;
        this.f105975n = str;
        this.f105976o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoginFragment$onViewCreated$2$1(this.f105974m, this.f105975n, this.f105976o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LoginFragment$onViewCreated$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM100136h;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105973l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            LoginViewModel loginViewModelM100237j0 = this.f105974m.m100237j0();
            String str = this.f105975n;
            String str2 = this.f105976o;
            this.f105973l = 1;
            objM100136h = loginViewModelM100237j0.m100136h(str, str2, this);
            if (objM100136h == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM100136h = ((Result) obj).getValue();
        }
        LoginFragment loginFragment = this.f105974m;
        if (Result.m150691i(objM100136h)) {
            Fragment parentFragment = loginFragment.getParentFragment();
            BottomSheetDialogFragment bottomSheetDialogFragment = parentFragment instanceof BottomSheetDialogFragment ? (BottomSheetDialogFragment) parentFragment : null;
            if (bottomSheetDialogFragment != null) {
                bottomSheetDialogFragment.dismiss();
            }
        }
        LoginFragment loginFragment2 = this.f105974m;
        Throwable thM150688e = Result.m150688e(objM100136h);
        if (thM150688e != null) {
            loginFragment2.m100239m0(thM150688e, MapsKt.m151210o(TuplesKt.m150704a(Boxing.m151437e(533), "Unknown error"), TuplesKt.m150704a(Boxing.m151437e(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE), "Internal Server Error"), TuplesKt.m150704a(Boxing.m151437e(404), "User not found"), TuplesKt.m150704a(Boxing.m151437e(403), "Wrong password")));
        }
        this.f105974m.m100236f0().f105844f.setEnabled(true);
        return Unit.f175455a;
    }
}
