package com.kursx.smartbook.auth.view;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.json.C13832nb;
import com.kursx.smartbook.auth.GoogleAuth;
import com.kursx.smartbook.auth.LoginViewModel;
import com.kursx.smartbook.auth.R;
import com.kursx.smartbook.auth.databinding.FragmentLoginBinding;
import com.kursx.smartbook.auth.databinding.IncludeLoginInputBinding;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\"\u0010P\u001a\u0010\u0012\f\u0012\n M*\u0004\u0018\u00010L0L0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006S"}, m150671d2 = {"Lcom/kursx/smartbook/auth/view/LoginFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "token", "Lkotlinx/coroutines/Job;", "s0", "(Ljava/lang/String;)Lkotlinx/coroutines/Job;", "", "e", "", "", "httpErrorsMap", "", "m0", "(Ljava/lang/Throwable;Ljava/util/Map;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/StringResource;", "h", "Lcom/kursx/smartbook/shared/StringResource;", "i0", "()Lcom/kursx/smartbook/shared/StringResource;", "setStringResource", "(Lcom/kursx/smartbook/shared/StringResource;)V", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "i", "Lcom/kursx/smartbook/shared/NetworkManager;", "g0", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "j", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "h0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "e0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/auth/LoginViewModel$Factory;", "l", "Lcom/kursx/smartbook/auth/LoginViewModel$Factory;", "k0", "()Lcom/kursx/smartbook/auth/LoginViewModel$Factory;", "setViewModelFactory", "(Lcom/kursx/smartbook/auth/LoginViewModel$Factory;)V", "viewModelFactory", "Lcom/kursx/smartbook/auth/LoginViewModel;", "m", "Lkotlin/Lazy;", "j0", "()Lcom/kursx/smartbook/auth/LoginViewModel;", "viewModel", "Lcom/kursx/smartbook/auth/databinding/FragmentLoginBinding;", C13832nb.f102296q, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "f0", "()Lcom/kursx/smartbook/auth/databinding/FragmentLoginBinding;", "binding", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/IntentSenderRequest;", "kotlin.jvm.PlatformType", "o", "Landroidx/activity/result/ActivityResultLauncher;", "googleAuthLauncher", TtmlNode.TAG_P, "Companion", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class LoginFragment extends Hilt_LoginFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public StringResource stringResource;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public LoginViewModel.Factory viewModelFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ActivityResultLauncher googleAuthLauncher;

    /* JADX INFO: renamed from: q */
    static final /* synthetic */ KProperty[] f105962q = {Reflection.m151775j(new PropertyReference1Impl(LoginFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/auth/databinding/FragmentLoginBinding;", 0))};

    public LoginFragment() {
        super(R.layout.f105810b);
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.auth.view.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoginFragment.m100246t0(this.f106001b);
            }
        });
        this.binding = FragmentViewBindings.m42712e(this, new Function1<LoginFragment, FragmentLoginBinding>() { // from class: com.kursx.smartbook.auth.view.LoginFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentLoginBinding.m100158a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.kursx.smartbook.auth.view.d
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                LoginFragment.m100238l0(this.f106002b, (ActivityResult) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.googleAuthLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final FragmentLoginBinding m100236f0() {
        return (FragmentLoginBinding) this.binding.getValue(this, f105962q[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final LoginViewModel m100237j0() {
        return (LoginViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final void m100238l0(LoginFragment loginFragment, ActivityResult activityResult) {
        if (activityResult.m410d() != -1) {
            ImageView google = loginFragment.m100236f0().f105842d;
            Intrinsics.m151743i(google, "google");
            ViewExtensionsKt.m108797r(google);
            return;
        }
        GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(loginFragment.requireContext());
        if (lastSignedInAccount == null) {
            Context contextRequireContext = loginFragment.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            ContextExtensionsKt.m101034f(contextRequireContext, "Google Account have not been signed id", 0, 2, null);
            ImageView google2 = loginFragment.m100236f0().f105842d;
            Intrinsics.m151743i(google2, "google");
            ViewExtensionsKt.m108797r(google2);
            return;
        }
        String idToken = lastSignedInAccount.getIdToken();
        if (idToken != null) {
            loginFragment.m100245s0(idToken);
            return;
        }
        Context contextRequireContext2 = loginFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
        ContextExtensionsKt.m101034f(contextRequireContext2, "Sign in token not found", 0, 2, null);
        ImageView google3 = loginFragment.m100236f0().f105842d;
        Intrinsics.m151743i(google3, "google");
        ViewExtensionsKt.m108797r(google3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final void m100239m0(Throwable e3, Map httpErrorsMap) {
        if (!(e3 instanceof HttpException)) {
            if (e3 instanceof IOException) {
                Toast.makeText(requireContext(), IOExtensionsKt.m106298u((IOException) e3, m100250i0(), m100248g0(), m100249h0()), 1).show();
                return;
            } else {
                if (e3 instanceof CancellationException) {
                    return;
                }
                LoggerKt.m108356c(e3, null, 2, null);
                return;
            }
        }
        HttpException httpException = (HttpException) e3;
        String str = (String) httpErrorsMap.get(Integer.valueOf(httpException.m165455a()));
        if (str == null) {
            LoggerKt.m108356c(e3, null, 2, null);
            str = httpException.m165455a() + " " + httpException.m165456c();
        }
        Toast.makeText(requireContext(), str, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Unit m100240n0(LoginFragment loginFragment, View it) {
        Intrinsics.m151744j(it, "it");
        Fragment parentFragment = loginFragment.getParentFragment();
        BottomSheetDialogFragment bottomSheetDialogFragment = parentFragment instanceof BottomSheetDialogFragment ? (BottomSheetDialogFragment) parentFragment : null;
        if (bottomSheetDialogFragment != null) {
            bottomSheetDialogFragment.dismiss();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final void m100241o0(LoginFragment loginFragment, View view) {
        EditText email = loginFragment.m100236f0().f105843e.f105865b;
        Intrinsics.m151743i(email, "email");
        String strM108775H = ViewExtensionsKt.m108775H(email);
        EditText password = loginFragment.m100236f0().f105843e.f105867d;
        Intrinsics.m151743i(password, "password");
        String strM108775H2 = ViewExtensionsKt.m108775H(password);
        if (!new Regex("^(?:[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*|\"(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21\\x23-\\x5b\\x5d-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])*\")@(?:(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?|\\[(?:(?:(2(5[0-5]|[0-4][0-9])|1[0-9][0-9]|[1-9]?[0-9]))\\.){3}(?:(2(5[0-5]|[0-4][0-9])|1[0-9][0-9]|[1-9]?[0-9])|[a-z0-9-]*[a-z0-9]:(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21-\\x5a\\x53-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])+)\\])$").m157911i(strM108775H)) {
            Toast.makeText(loginFragment.requireContext(), "Wrong email", 1).show();
            return;
        }
        loginFragment.m100236f0().f105844f.setEnabled(false);
        LifecycleOwner viewLifecycleOwner = loginFragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new LoginFragment$onViewCreated$2$1(loginFragment, strM108775H, strM108775H2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final void m100242p0(LoginFragment loginFragment, View view) {
        ImageView google = loginFragment.m100236f0().f105842d;
        Intrinsics.m151743i(google, "google");
        ViewExtensionsKt.m108796q(google);
        GoogleAuth googleAuth = GoogleAuth.f105764a;
        FragmentActivity fragmentActivityRequireActivity = loginFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        googleAuth.m100134e(fragmentActivityRequireActivity, loginFragment.googleAuthLauncher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final void m100243q0(LoginFragment loginFragment, View view) {
        FragmentManager parentFragmentManager = loginFragment.getParentFragmentManager();
        Intrinsics.m151743i(parentFragmentManager, "getParentFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = parentFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.m31132b(com.kursx.smartbook.shared.R.id.f117429m, RegistrationFragment.Companion.m100283b(RegistrationFragment.INSTANCE, null, 1, null));
        fragmentTransactionM31024q.mo30758j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final void m100244r0(LoginFragment loginFragment, View view) {
        LifecycleOwner viewLifecycleOwner = loginFragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new LoginFragment$onViewCreated$6$1(loginFragment, null), 3, null);
    }

    /* JADX INFO: renamed from: s0 */
    private final Job m100245s0(String token) {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new LoginFragment$startGoogleAuth$1(this, token, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final LoginViewModel m100246t0(LoginFragment loginFragment) {
        return loginFragment.m100251k0().mo99713a();
    }

    /* JADX INFO: renamed from: e0 */
    public final AnalyticsImpl m100247e0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final NetworkManager m100248g0() {
        NetworkManager networkManager = this.networkManager;
        if (networkManager != null) {
            return networkManager;
        }
        Intrinsics.m151734B("networkManager");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final FirebaseRemoteConfig m100249h0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final StringResource m100250i0() {
        StringResource stringResource = this.stringResource;
        if (stringResource != null) {
            return stringResource;
        }
        Intrinsics.m151734B("stringResource");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final LoginViewModel.Factory m100251k0() {
        LoginViewModel.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("REQUIREMENT")) {
            TextView title = m100236f0().f105852n;
            Intrinsics.m151743i(title, "title");
            ViewExtensionsKt.m108797r(title);
        }
        ViewExtensionsKt.m108799t(view, com.kursx.smartbook.shared.R.id.f117423g, new Function1() { // from class: com.kursx.smartbook.auth.view.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginFragment.m100240n0(this.f106003b, (View) obj);
            }
        });
        m100247e0().mo101015b("Login");
        m100236f0().f105844f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginFragment.m100241o0(this.f106004b, view2);
            }
        });
        EditText email = m100236f0().f105843e.f105865b;
        Intrinsics.m151743i(email, "email");
        email.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.auth.view.LoginFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                RelativeLayout logInForgotYourPasswordLayout = this.f105971b.m100236f0().f105845g;
                Intrinsics.m151743i(logInForgotYourPasswordLayout, "logInForgotYourPasswordLayout");
                EditText email2 = this.f105971b.m100236f0().f105843e.f105865b;
                Intrinsics.m151743i(email2, "email");
                boolean z2 = false;
                logInForgotYourPasswordLayout.setVisibility(new Regex("^(?!\\.)(?!.*\\.{2,})[\\w\\d!#$%&'*+\\-/=?^_`.{|}~]+@[\\w\\d\\-]+(\\.[\\w\\d\\-]+)*(\\.[\\w\\d\\-]{2,})$").m157911i(ViewExtensionsKt.m108775H(email2)) ? 0 : 8);
                Button button = this.f105971b.m100236f0().f105844f;
                IncludeLoginInputBinding includeLoginInputBinding = this.f105971b.m100236f0().f105843e;
                EditText email3 = includeLoginInputBinding.f105865b;
                Intrinsics.m151743i(email3, "email");
                if (ViewExtensionsKt.m108775H(email3).length() > 0) {
                    EditText password = includeLoginInputBinding.f105867d;
                    Intrinsics.m151743i(password, "password");
                    if (ViewExtensionsKt.m108775H(password).length() > 0) {
                        z2 = true;
                    }
                }
                button.setEnabled(z2);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m100236f0().f105842d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginFragment.m100242p0(this.f106005b, view2);
            }
        });
        m100236f0().f105851m.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginFragment.m100243q0(this.f106006b, view2);
            }
        });
        m100236f0().f105841c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginFragment.m100244r0(this.f106007b, view2);
            }
        });
        EditText password = m100236f0().f105843e.f105867d;
        Intrinsics.m151743i(password, "password");
        password.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.auth.view.LoginFragment$onViewCreated$$inlined$addTextChangedListener$default$2
            /* JADX WARN: Code duplicated, block: B:7:0x0034  */
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                boolean z2;
                Button button = this.f105972b.m100236f0().f105844f;
                IncludeLoginInputBinding includeLoginInputBinding = this.f105972b.m100236f0().f105843e;
                EditText email2 = includeLoginInputBinding.f105865b;
                Intrinsics.m151743i(email2, "email");
                if (ViewExtensionsKt.m108775H(email2).length() > 0) {
                    EditText password2 = includeLoginInputBinding.f105867d;
                    Intrinsics.m151743i(password2, "password");
                    if (ViewExtensionsKt.m108775H(password2).length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                button.setEnabled(z2);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        PasswordButtonDecorator passwordButtonDecorator = PasswordButtonDecorator.f105982a;
        EditText password2 = m100236f0().f105843e.f105867d;
        Intrinsics.m151743i(password2, "password");
        ImageView showPassword = m100236f0().f105843e.f105869f;
        Intrinsics.m151743i(showPassword, "showPassword");
        passwordButtonDecorator.m100260b(password2, showPassword);
    }
}
