package com.kursx.smartbook.auth.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.kursx.smartbook.auth.EmailClientLauncher;
import com.kursx.smartbook.auth.R;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.auth.databinding.FragmentConfirmationBinding;
import com.kursx.smartbook.auth.usecase.SendEmailConfirmationUseCase;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/auth/view/ConfirmationFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/auth/EmailClientLauncher;", "h", "Lcom/kursx/smartbook/auth/EmailClientLauncher;", "d0", "()Lcom/kursx/smartbook/auth/EmailClientLauncher;", "setEmailClientLauncher", "(Lcom/kursx/smartbook/auth/EmailClientLauncher;)V", "emailClientLauncher", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "i", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "e0", "()Lcom/kursx/smartbook/auth/UserEmailProvider;", "setEmailProvider", "(Lcom/kursx/smartbook/auth/UserEmailProvider;)V", "emailProvider", "Lcom/kursx/smartbook/auth/usecase/SendEmailConfirmationUseCase;", "j", "Lcom/kursx/smartbook/auth/usecase/SendEmailConfirmationUseCase;", "c0", "()Lcom/kursx/smartbook/auth/usecase/SendEmailConfirmationUseCase;", "setConfirmEmail", "(Lcom/kursx/smartbook/auth/usecase/SendEmailConfirmationUseCase;)V", "confirmEmail", "Lcom/kursx/smartbook/auth/databinding/FragmentConfirmationBinding;", CampaignEx.JSON_KEY_AD_K, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "b0", "()Lcom/kursx/smartbook/auth/databinding/FragmentConfirmationBinding;", "binding", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ConfirmationFragment extends Hilt_ConfirmationFragment {

    /* JADX INFO: renamed from: l */
    static final /* synthetic */ KProperty[] f105938l = {Reflection.m151775j(new PropertyReference1Impl(ConfirmationFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/auth/databinding/FragmentConfirmationBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public EmailClientLauncher emailClientLauncher;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public UserEmailProvider emailProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public SendEmailConfirmationUseCase confirmEmail;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    public ConfirmationFragment() {
        super(R.layout.f105809a);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<ConfirmationFragment, FragmentConfirmationBinding>() { // from class: com.kursx.smartbook.auth.view.ConfirmationFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentConfirmationBinding.m100156a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: b0 */
    private final FragmentConfirmationBinding m100204b0() {
        return (FragmentConfirmationBinding) this.binding.getValue(this, f105938l[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final void m100205f0(ConfirmationFragment confirmationFragment, View view) {
        String strM100153a = confirmationFragment.m100209e0().m100153a();
        if (strM100153a != null) {
            EmailClientLauncher emailClientLauncherM100208d0 = confirmationFragment.m100208d0();
            FragmentActivity fragmentActivityRequireActivity = confirmationFragment.requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
            emailClientLauncherM100208d0.m100127b(fragmentActivityRequireActivity, strM100153a);
        }
        confirmationFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final void m100206g0(ConfirmationFragment confirmationFragment, View view) {
        LifecycleOwner viewLifecycleOwner = confirmationFragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new ConfirmationFragment$onViewCreated$2$1(confirmationFragment, null), 3, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final SendEmailConfirmationUseCase m100207c0() {
        SendEmailConfirmationUseCase sendEmailConfirmationUseCase = this.confirmEmail;
        if (sendEmailConfirmationUseCase != null) {
            return sendEmailConfirmationUseCase;
        }
        Intrinsics.m151734B("confirmEmail");
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public final EmailClientLauncher m100208d0() {
        EmailClientLauncher emailClientLauncher = this.emailClientLauncher;
        if (emailClientLauncher != null) {
            return emailClientLauncher;
        }
        Intrinsics.m151734B("emailClientLauncher");
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public final UserEmailProvider m100209e0() {
        UserEmailProvider userEmailProvider = this.emailProvider;
        if (userEmailProvider != null) {
            return userEmailProvider;
        }
        Intrinsics.m151734B("emailProvider");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m100204b0().f105837b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConfirmationFragment.m100205f0(this.f105999b, view2);
            }
        });
        m100204b0().f105838c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConfirmationFragment.m100206g0(this.f106000b, view2);
            }
        });
    }
}
