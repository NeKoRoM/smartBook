package com.kursx.smartbook.auth.view;

import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.kursx.smartbook.auth.RegistrationViewModel;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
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
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.auth.view.RegistrationFragment$onViewCreated$7$1", m151441f = "RegistrationFragment.kt", m151442l = {120}, m151443m = "invokeSuspend")
final class RegistrationFragment$onViewCreated$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105997l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ RegistrationFragment f105998m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RegistrationFragment$onViewCreated$7$1(RegistrationFragment registrationFragment, Continuation continuation) {
        super(2, continuation);
        this.f105998m = registrationFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RegistrationFragment$onViewCreated$7$1(this.f105998m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RegistrationFragment$onViewCreated$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM100140g;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105997l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            EditText email = this.f105998m.m100270e0().f105855c.f105865b;
            Intrinsics.m151743i(email, "email");
            String strM108775H = ViewExtensionsKt.m108775H(email);
            EditText password = this.f105998m.m100270e0().f105855c.f105867d;
            Intrinsics.m151743i(password, "password");
            String strM108775H2 = ViewExtensionsKt.m108775H(password);
            EditText repeatPassword = this.f105998m.m100270e0().f105859g;
            Intrinsics.m151743i(repeatPassword, "repeatPassword");
            if (!Intrinsics.m151739e(strM108775H2, ViewExtensionsKt.m108775H(repeatPassword))) {
                Toast.makeText(this.f105998m.requireContext(), "Passwords are different", 1).show();
                return Unit.f175455a;
            }
            if (!new Regex("^(?:[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*|\"(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21\\x23-\\x5b\\x5d-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])*\")@(?:(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?|\\[(?:(?:(2(5[0-5]|[0-4][0-9])|1[0-9][0-9]|[1-9]?[0-9]))\\.){3}(?:(2(5[0-5]|[0-4][0-9])|1[0-9][0-9]|[1-9]?[0-9])|[a-z0-9-]*[a-z0-9]:(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21-\\x5a\\x53-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])+)\\])$").m157911i(strM108775H)) {
                Toast.makeText(this.f105998m.requireContext(), "Wrong email", 1).show();
                return Unit.f175455a;
            }
            if (strM108775H2.length() < 8) {
                Toast.makeText(this.f105998m.requireContext(), "Password length at least 8 symbols", 1).show();
                return Unit.f175455a;
            }
            RegistrationViewModel registrationViewModelM100271j0 = this.f105998m.m100271j0();
            this.f105997l = 1;
            objM100140g = registrationViewModelM100271j0.m100140g(strM108775H, strM108775H2, this);
            if (objM100140g == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            objM100140g = ((Result) obj).getValue();
        }
        RegistrationFragment registrationFragment = this.f105998m;
        if (Result.m150691i(objM100140g)) {
            Fragment parentFragment = registrationFragment.getParentFragment();
            BottomSheetDialogFragment bottomSheetDialogFragment = parentFragment instanceof BottomSheetDialogFragment ? (BottomSheetDialogFragment) parentFragment : null;
            if (bottomSheetDialogFragment != null) {
                bottomSheetDialogFragment.dismissAllowingStateLoss();
            }
            Router.DefaultImpls.m108935d(registrationFragment.m100280h0(), Router.BottomSheet.EmailConfirmation.f118296a, null, 2, null);
        }
        RegistrationFragment registrationFragment2 = this.f105998m;
        Throwable thM150688e = Result.m150688e(objM100140g);
        if (thM150688e != null) {
            registrationFragment2.m100272l0(thM150688e, MapsKt.m151210o(TuplesKt.m150704a(Boxing.m151437e(533), "Unknown error"), TuplesKt.m150704a(Boxing.m151437e(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE), "Internal Server Error"), TuplesKt.m150704a(Boxing.m151437e(401), "User already exists")));
        }
        this.f105998m.m100270e0().f105857e.setEnabled(true);
        return Unit.f175455a;
    }
}
