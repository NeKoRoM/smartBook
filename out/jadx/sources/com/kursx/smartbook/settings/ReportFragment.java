package com.kursx.smartbook.settings;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.common.Scopes;
import com.google.android.material.textfield.TextInputEditText;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.databinding.NegativeFeedbackBinding;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR(\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\f\u0010\r\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, m150671d2 = {"Lcom/kursx/smartbook/settings/ReportFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlinx/coroutines/CoroutineScope;", "h", "Lkotlinx/coroutines/CoroutineScope;", "g0", "()Lkotlinx/coroutines/CoroutineScope;", "setScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "getScope$annotations", "scope", "Lcom/kursx/smartbook/settings/SendFeedbackUseCase;", "i", "Lcom/kursx/smartbook/settings/SendFeedbackUseCase;", "d0", "()Lcom/kursx/smartbook/settings/SendFeedbackUseCase;", "setFeedbackUseCase", "(Lcom/kursx/smartbook/settings/SendFeedbackUseCase;)V", "feedbackUseCase", "Lcom/kursx/smartbook/prefs/Preferences;", "j", "Lcom/kursx/smartbook/prefs/Preferences;", "e0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/Profile;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/Profile;", "f0", "()Lcom/kursx/smartbook/shared/Profile;", "setProfile", "(Lcom/kursx/smartbook/shared/Profile;)V", Scopes.PROFILE, "Lcom/kursx/smartbook/settings/databinding/NegativeFeedbackBinding;", "l", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "c0", "()Lcom/kursx/smartbook/settings/databinding/NegativeFeedbackBinding;", "binding", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ReportFragment extends Hilt_ReportFragment {

    /* JADX INFO: renamed from: m */
    static final /* synthetic */ KProperty[] f115453m = {Reflection.m151775j(new PropertyReference1Impl(ReportFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/NegativeFeedbackBinding;", 0))};

    /* JADX INFO: renamed from: n */
    public static final int f115454n = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CoroutineScope scope;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public SendFeedbackUseCase feedbackUseCase;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Profile profile;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    public ReportFragment() {
        super(R.layout.f115411H);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<ReportFragment, NegativeFeedbackBinding>() { // from class: com.kursx.smartbook.settings.ReportFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return NegativeFeedbackBinding.m107250a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final NegativeFeedbackBinding m106698c0() {
        return (NegativeFeedbackBinding) this.binding.getValue(this, f115453m[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final void m106699h0(ReportFragment reportFragment, CompoundButton compoundButton, boolean z2) {
        if (z2) {
            reportFragment.m106698c0().f116139c.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final void m106700i0(ReportFragment reportFragment, View view) {
        reportFragment.m106698c0().f116143g.setEnabled(false);
        reportFragment.m106698c0().f116139c.setEnabled(false);
        reportFragment.m106698c0().f116140d.setEnabled(false);
        BuildersKt__Builders_commonKt.m158294d(reportFragment.m106704g0(), Dispatchers.m158455c(), null, new ReportFragment$onViewCreated$5$1(reportFragment, null), 2, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final SendFeedbackUseCase m106701d0() {
        SendFeedbackUseCase sendFeedbackUseCase = this.feedbackUseCase;
        if (sendFeedbackUseCase != null) {
            return sendFeedbackUseCase;
        }
        Intrinsics.m151734B("feedbackUseCase");
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    public final Preferences m106702e0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final Profile m106703f0() {
        Profile profile = this.profile;
        if (profile != null) {
            return profile;
        }
        Intrinsics.m151734B(Scopes.PROFILE);
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final CoroutineScope m106704g0() {
        CoroutineScope coroutineScope = this.scope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.m151734B("scope");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String email;
        Intrinsics.m151744j(view, "view");
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("NEGATIVE")) {
            TextView feedbackTitle = m106698c0().f116142f;
            Intrinsics.m151743i(feedbackTitle, "feedbackTitle");
            ViewExtensionsKt.m108797r(feedbackTitle);
        }
        TextInputEditText feedbackEditText = m106698c0().f116140d;
        Intrinsics.m151743i(feedbackEditText, "feedbackEditText");
        feedbackEditText.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.settings.ReportFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Button button = this.f115460b.m106698c0().f116143g;
                boolean z2 = false;
                if (s2 != null && s2.length() > 0) {
                    z2 = true;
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
        TextInputEditText email2 = m106698c0().f116139c;
        Intrinsics.m151743i(email2, "email");
        email2.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.settings.ReportFragment$onViewCreated$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                this.f115461b.m106698c0().f116138b.setEnabled(!(s2 == null || s2.length() == 0));
                this.f115461b.m106698c0().f116138b.setChecked(s2 == null || s2.length() == 0);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m106698c0().f116138b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.settings.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                ReportFragment.m106699h0(this.f116163a, compoundButton, z2);
            }
        });
        UserDto userDto = (UserDto) m106703f0().getUser().getValue();
        if (userDto != null && (email = userDto.getEmail()) != null) {
            m106698c0().f116139c.setText(email);
        }
        m106698c0().f116143g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReportFragment.m106700i0(this.f116164b, view2);
            }
        });
    }
}
