package com.kursx.smartbook.auth.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.kursx.smartbook.auth.R;
import com.kursx.smartbook.auth.RegistrationViewModel;
import com.kursx.smartbook.auth.databinding.FragmentRegistrationBinding;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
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
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010O\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N¨\u0006R"}, m150671d2 = {"Lcom/kursx/smartbook/auth/view/RegistrationFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "c0", "", "e", "", "", "", "httpErrorsMap", "l0", "(Ljava/lang/Throwable;Ljava/util/Map;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "h", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "g0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/StringResource;", "i", "Lcom/kursx/smartbook/shared/StringResource;", "i0", "()Lcom/kursx/smartbook/shared/StringResource;", "setStringResource", "(Lcom/kursx/smartbook/shared/StringResource;)V", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "j", "Lcom/kursx/smartbook/shared/NetworkManager;", "f0", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/shared/routing/Router;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/routing/Router;", "h0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "l", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "d0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/auth/RegistrationViewModel$Factory;", "m", "Lcom/kursx/smartbook/auth/RegistrationViewModel$Factory;", "k0", "()Lcom/kursx/smartbook/auth/RegistrationViewModel$Factory;", "setViewModelFactory", "(Lcom/kursx/smartbook/auth/RegistrationViewModel$Factory;)V", "viewModelFactory", "Lcom/kursx/smartbook/auth/RegistrationViewModel;", C13832nb.f102296q, "Lkotlin/Lazy;", "j0", "()Lcom/kursx/smartbook/auth/RegistrationViewModel;", "viewModel", "Lcom/kursx/smartbook/auth/databinding/FragmentRegistrationBinding;", "o", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "e0", "()Lcom/kursx/smartbook/auth/databinding/FragmentRegistrationBinding;", "binding", TtmlNode.TAG_P, "Companion", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class RegistrationFragment extends Hilt_RegistrationFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public StringResource stringResource;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RegistrationViewModel.Factory viewModelFactory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: q */
    static final /* synthetic */ KProperty[] f105985q = {Reflection.m151775j(new PropertyReference1Impl(RegistrationFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/auth/databinding/FragmentRegistrationBinding;", 0))};

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/auth/view/RegistrationFragment$Companion;", "", "<init>", "()V", "", "email", "Lcom/kursx/smartbook/auth/view/RegistrationFragment;", "a", "(Ljava/lang/String;)Lcom/kursx/smartbook/auth/view/RegistrationFragment;", "EMAIL_REGEX", "Ljava/lang/String;", "auth_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ RegistrationFragment m100283b(Companion companion, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = null;
            }
            return companion.m100284a(str);
        }

        /* JADX INFO: renamed from: a */
        public final RegistrationFragment m100284a(String email) {
            RegistrationFragment registrationFragment = new RegistrationFragment();
            registrationFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("EMAIL", email)));
            return registrationFragment;
        }
    }

    public RegistrationFragment() {
        super(R.layout.f105811c);
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.auth.view.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RegistrationFragment.m100276p0(this.f106010b);
            }
        });
        this.binding = FragmentViewBindings.m42712e(this, new Function1<RegistrationFragment, FragmentRegistrationBinding>() { // from class: com.kursx.smartbook.auth.view.RegistrationFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentRegistrationBinding.m100160a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    /* JADX INFO: renamed from: c0 */
    public final void m100269c0() {
        boolean z2;
        Button button = m100270e0().f105857e;
        if (m100270e0().f105854b.isChecked()) {
            EditText email = m100270e0().f105855c.f105865b;
            Intrinsics.m151743i(email, "email");
            if (ViewExtensionsKt.m108775H(email).length() > 0) {
                EditText password = m100270e0().f105855c.f105867d;
                Intrinsics.m151743i(password, "password");
                if (ViewExtensionsKt.m108775H(password).length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        button.setEnabled(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final FragmentRegistrationBinding m100270e0() {
        return (FragmentRegistrationBinding) this.binding.getValue(this, f105985q[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final RegistrationViewModel m100271j0() {
        return (RegistrationViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final void m100272l0(Throwable e3, Map httpErrorsMap) {
        if (e3 instanceof HttpException) {
            HttpException httpException = (HttpException) e3;
            String strM165456c = (String) httpErrorsMap.get(Integer.valueOf(httpException.m165455a()));
            if (strM165456c == null) {
                LoggerKt.m108356c(e3, null, 2, null);
                strM165456c = httpException.m165456c();
            }
            Toast.makeText(requireContext(), strM165456c, 1).show();
            return;
        }
        if (e3 instanceof IOException) {
            e3.printStackTrace();
            Toast.makeText(requireContext(), IOExtensionsKt.m106298u((IOException) e3, m100281i0(), m100278f0(), m100279g0()), 1).show();
        } else {
            if (e3 instanceof CancellationException) {
                return;
            }
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final void m100273m0(RegistrationFragment registrationFragment, View view) {
        registrationFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(registrationFragment.m100279g0().getUrl() + "/policy")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final void m100274n0(RegistrationFragment registrationFragment, CompoundButton compoundButton, boolean z2) {
        registrationFragment.m100269c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final void m100275o0(RegistrationFragment registrationFragment, View view) {
        registrationFragment.m100270e0().f105857e.setEnabled(false);
        LifecycleOwner viewLifecycleOwner = registrationFragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new RegistrationFragment$onViewCreated$7$1(registrationFragment, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final RegistrationViewModel m100276p0(RegistrationFragment registrationFragment) {
        return registrationFragment.m100282k0().mo99720a();
    }

    /* JADX INFO: renamed from: d0 */
    public final AnalyticsImpl m100277d0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final NetworkManager m100278f0() {
        NetworkManager networkManager = this.networkManager;
        if (networkManager != null) {
            return networkManager;
        }
        Intrinsics.m151734B("networkManager");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final FirebaseRemoteConfig m100279g0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final Router m100280h0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final StringResource m100281i0() {
        StringResource stringResource = this.stringResource;
        if (stringResource != null) {
            return stringResource;
        }
        Intrinsics.m151734B("stringResource");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final RegistrationViewModel.Factory m100282k0() {
        RegistrationViewModel.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.m151744j(view, "view");
        m100277d0().mo101015b("RegistrationFragment");
        requireActivity().setTitle(com.kursx.smartbook.shared.R.string.f117537I5);
        m100270e0().f105856d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationFragment.m100273m0(this.f106011b, view2);
            }
        });
        m100270e0().f105854b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.auth.view.m
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                RegistrationFragment.m100274n0(this.f106012a, compoundButton, z2);
            }
        });
        EditText password = m100270e0().f105855c.f105867d;
        Intrinsics.m151743i(password, "password");
        password.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.auth.view.RegistrationFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                this.f105994b.m100269c0();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        EditText repeatPassword = m100270e0().f105859g;
        Intrinsics.m151743i(repeatPassword, "repeatPassword");
        repeatPassword.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.auth.view.RegistrationFragment$onViewCreated$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                this.f105995b.m100269c0();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("EMAIL")) != null) {
            EditText editText = m100270e0().f105855c.f105865b;
            m100270e0().f105857e.setText(com.kursx.smartbook.shared.R.string.f117645U5);
            editText.setText(string);
            editText.setEnabled(false);
        }
        EditText email = m100270e0().f105855c.f105865b;
        Intrinsics.m151743i(email, "email");
        email.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.auth.view.RegistrationFragment$onViewCreated$$inlined$addTextChangedListener$default$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                this.f105996b.m100269c0();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m100270e0().f105857e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.auth.view.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RegistrationFragment.m100275o0(this.f106013b, view2);
            }
        });
        PasswordButtonDecorator passwordButtonDecorator = PasswordButtonDecorator.f105982a;
        EditText password2 = m100270e0().f105855c.f105867d;
        Intrinsics.m151743i(password2, "password");
        ImageView showPassword = m100270e0().f105855c.f105869f;
        Intrinsics.m151743i(showPassword, "showPassword");
        passwordButtonDecorator.m100260b(password2, showPassword);
        EditText repeatPassword2 = m100270e0().f105859g;
        Intrinsics.m151743i(repeatPassword2, "repeatPassword");
        ImageView showRepeatPassword = m100270e0().f105862j;
        Intrinsics.m151743i(showRepeatPassword, "showRepeatPassword");
        passwordButtonDecorator.m100260b(repeatPassword2, showRepeatPassword);
    }
}
