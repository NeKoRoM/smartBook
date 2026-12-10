package com.kursx.smartbook.auth.view;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.kursx.smartbook.auth.LoginViewModel;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.view.LoginFragment$startGoogleAuth$1", m151441f = "LoginFragment.kt", m151442l = {172}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class LoginFragment$startGoogleAuth$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105979l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ LoginFragment f105980m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f105981n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LoginFragment$startGoogleAuth$1(LoginFragment loginFragment, String str, Continuation continuation) {
        super(2, continuation);
        this.f105980m = loginFragment;
        this.f105981n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoginFragment$startGoogleAuth$1(this.f105980m, this.f105981n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LoginFragment$startGoogleAuth$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM100135g;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105979l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            LoginViewModel loginViewModelM100237j0 = this.f105980m.m100237j0();
            String str = this.f105981n;
            this.f105979l = 1;
            objM100135g = loginViewModelM100237j0.m100135g(str, this);
            if (objM100135g == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM100135g = ((Result) obj).getValue();
        }
        LoginFragment loginFragment = this.f105980m;
        if (Result.m150691i(objM100135g)) {
            UserDto userDto = (UserDto) objM100135g;
            if (userDto.getHasPassword()) {
                Fragment parentFragment = loginFragment.getParentFragment();
                BottomSheetDialogFragment bottomSheetDialogFragment = parentFragment instanceof BottomSheetDialogFragment ? (BottomSheetDialogFragment) parentFragment : null;
                if (bottomSheetDialogFragment != null) {
                    bottomSheetDialogFragment.dismissAllowingStateLoss();
                }
            } else {
                FragmentManager parentFragmentManager = loginFragment.getParentFragmentManager();
                Intrinsics.m151743i(parentFragmentManager, "getParentFragmentManager(...)");
                FragmentTransaction fragmentTransactionM31024q = parentFragmentManager.m31024q();
                Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
                fragmentTransactionM31024q.m31132b(R.id.f117429m, RegistrationFragment.INSTANCE.m100284a(userDto.getEmail()));
                fragmentTransactionM31024q.mo30758j();
            }
        }
        LoginFragment loginFragment2 = this.f105980m;
        Throwable thM150688e = Result.m150688e(objM100135g);
        if (thM150688e != null) {
            loginFragment2.m100239m0(thM150688e, MapsKt.m151210o(TuplesKt.m150704a(Boxing.m151437e(533), "Unknown error"), TuplesKt.m150704a(Boxing.m151437e(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE), "Internal Server Error"), TuplesKt.m150704a(Boxing.m151437e(CommonGatewayClient.CODE_400), "Token Error"), TuplesKt.m150704a(Boxing.m151437e(401), "Token Authorization Error")));
        }
        ImageView google = this.f105980m.m100236f0().f105842d;
        Intrinsics.m151743i(google, "google");
        ViewExtensionsKt.m108797r(google);
        return Unit.f175455a;
    }
}
