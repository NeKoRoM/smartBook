package com.kursx.smartbook.settings.reader;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentBrightnessBinding;
import com.kursx.smartbook.shared.SBResources;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.SeekBarListener;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001(\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/BrightnessFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "e0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "d0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "i", "Lcom/kursx/smartbook/shared/preferences/Colors;", "b0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/settings/databinding/FragmentBrightnessBinding;", "j", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "a0", "()Lcom/kursx/smartbook/settings/databinding/FragmentBrightnessBinding;", "binding", "Lcom/kursx/smartbook/prefs/SBKey;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/Lazy;", "c0", "()Lcom/kursx/smartbook/prefs/SBKey;", C14170v8.h.f104159W, "com/kursx/smartbook/settings/reader/BrightnessFragment$seekBarListener$1", "l", "Lcom/kursx/smartbook/settings/reader/BrightnessFragment$seekBarListener$1;", "seekBarListener", "m", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class BrightnessFragment extends Hilt_BrightnessFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy key;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final BrightnessFragment$seekBarListener$1 seekBarListener;

    /* JADX INFO: renamed from: n */
    static final /* synthetic */ KProperty[] f116358n = {Reflection.m151775j(new PropertyReference1Impl(BrightnessFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentBrightnessBinding;", 0))};

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o */
    public static final int f116359o = 8;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/BrightnessFragment$Companion;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "a", "(Landroid/app/Activity;Lcom/kursx/smartbook/prefs/Preferences;)Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/app/Activity;Lcom/kursx/smartbook/prefs/Preferences;)I", "", "RECOLOR", "Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final Integer m107442a(Activity activity, Preferences prefs) {
            SBResources sBResources = SBResources.f117956a;
            Resources resources = activity.getResources();
            Intrinsics.m151743i(resources, "getResources(...)");
            int iM104944e = prefs.m104944e(sBResources.m108448i(resources) ? SBKey.SETTINGS_NIGHT_BRIGHTNESS.f112690c : SBKey.SETTINGS_BRIGHTNESS.f112681c, -1);
            if (iM104944e == -1) {
                return null;
            }
            return Integer.valueOf(iM104944e);
        }

        /* JADX INFO: renamed from: b */
        public final int m107443b(Activity activity, Preferences prefs) {
            Intrinsics.m151744j(activity, "activity");
            Intrinsics.m151744j(prefs, "prefs");
            Integer numM107442a = m107442a(activity, prefs);
            if (numM107442a == null) {
                return Settings.System.getInt(activity.getContentResolver(), "screen_brightness", 0);
            }
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.screenBrightness = numM107442a.intValue() / 100.0f;
            activity.getWindow().setAttributes(attributes);
            return numM107442a.intValue();
        }
    }

    public BrightnessFragment() {
        super(R.layout.f115416c);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<BrightnessFragment, FragmentBrightnessBinding>() { // from class: com.kursx.smartbook.settings.reader.BrightnessFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentBrightnessBinding.m107195a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.key = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.settings.reader.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BrightnessFragment.m107436f0(this.f116529b);
            }
        });
        this.seekBarListener = new BrightnessFragment$seekBarListener$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final FragmentBrightnessBinding m107433a0() {
        return (FragmentBrightnessBinding) this.binding.getValue(this, f116358n[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final SBKey m107434c0() {
        return (SBKey) this.key.getValue();
    }

    /* JADX INFO: renamed from: e0 */
    private final void m107435e0() {
        SeekBar brightnessSeekBar = m107433a0().f116025b;
        Intrinsics.m151743i(brightnessSeekBar, "brightnessSeekBar");
        int i3 = Settings.System.getInt(brightnessSeekBar.getContext().getContentResolver(), "screen_brightness", 0);
        brightnessSeekBar.setMax(100);
        brightnessSeekBar.setSaveEnabled(false);
        brightnessSeekBar.setProgress(m107441d0().m104944e(m107434c0(), i3));
        TextView resetBrightness = m107433a0().f116028e;
        Intrinsics.m151743i(resetBrightness, "resetBrightness");
        resetBrightness.setVisibility(m107441d0().mo104940a(m107434c0()) ? 0 : 8);
        brightnessSeekBar.setOnSeekBarChangeListener(new SeekBarListener() { // from class: com.kursx.smartbook.settings.reader.BrightnessFragment$init$1
            @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Intrinsics.m151744j(seekBar, "seekBar");
                if (fromUser) {
                    TextView resetBrightness2 = this.f116365a.m107433a0().f116028e;
                    Intrinsics.m151743i(resetBrightness2, "resetBrightness");
                    ViewExtensionsKt.m108797r(resetBrightness2);
                    this.f116365a.m107441d0().m104929A(this.f116365a.m107434c0(), progress);
                    this.f116365a.requireActivity().setResult(-1);
                }
                BrightnessFragment.Companion companion = BrightnessFragment.INSTANCE;
                FragmentActivity fragmentActivityRequireActivity = this.f116365a.requireActivity();
                Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                companion.m107443b(fragmentActivityRequireActivity, this.f116365a.m107441d0());
            }
        });
        if (Build.VERSION.SDK_INT >= 26) {
            brightnessSeekBar.setMin(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final SBKey m107436f0(BrightnessFragment brightnessFragment) {
        SBResources sBResources = SBResources.f117956a;
        Resources resources = brightnessFragment.requireContext().getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        return sBResources.m108448i(resources) ? SBKey.SETTINGS_NIGHT_BRIGHTNESS.f112690c : SBKey.SETTINGS_BRIGHTNESS.f112681c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final void m107437g0(BrightnessFragment brightnessFragment, View view) {
        SeekBar seekBar = brightnessFragment.m107433a0().f116025b;
        seekBar.setProgress(seekBar.getProgress() + 1);
        BrightnessFragment$seekBarListener$1 brightnessFragment$seekBarListener$1 = brightnessFragment.seekBarListener;
        SeekBar brightnessSeekBar = brightnessFragment.m107433a0().f116025b;
        Intrinsics.m151743i(brightnessSeekBar, "brightnessSeekBar");
        brightnessFragment$seekBarListener$1.onProgressChanged(brightnessSeekBar, brightnessFragment.m107433a0().f116025b.getProgress(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final void m107438h0(BrightnessFragment brightnessFragment, View view) {
        SeekBar seekBar = brightnessFragment.m107433a0().f116025b;
        seekBar.setProgress(seekBar.getProgress() - 1);
        BrightnessFragment$seekBarListener$1 brightnessFragment$seekBarListener$1 = brightnessFragment.seekBarListener;
        SeekBar brightnessSeekBar = brightnessFragment.m107433a0().f116025b;
        Intrinsics.m151743i(brightnessSeekBar, "brightnessSeekBar");
        brightnessFragment$seekBarListener$1.onProgressChanged(brightnessSeekBar, brightnessFragment.m107433a0().f116025b.getProgress(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final void m107439i0(BrightnessFragment brightnessFragment, View view) {
        SBResources sBResources = SBResources.f117956a;
        Resources resources = brightnessFragment.getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        brightnessFragment.m107441d0().m104937I(sBResources.m108448i(resources) ? SBKey.SETTINGS_NIGHT_BRIGHTNESS.f112690c : SBKey.SETTINGS_BRIGHTNESS.f112681c);
        TextView resetBrightness = brightnessFragment.m107433a0().f116028e;
        Intrinsics.m151743i(resetBrightness, "resetBrightness");
        ViewExtensionsKt.m108795p(resetBrightness);
        Companion companion = INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = brightnessFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        int iM107443b = companion.m107443b(fragmentActivityRequireActivity, brightnessFragment.m107441d0());
        brightnessFragment.m107433a0().f116025b.setProgress(iM107443b);
        FragmentActivity fragmentActivityRequireActivity2 = brightnessFragment.requireActivity();
        WindowManager.LayoutParams attributes = fragmentActivityRequireActivity2.getWindow().getAttributes();
        attributes.screenBrightness = iM107443b / 100.0f;
        fragmentActivityRequireActivity2.getWindow().setAttributes(attributes);
    }

    /* JADX INFO: renamed from: b0 */
    public final Colors m107440b0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public final Preferences m107441d0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m107435e0();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("RECOLOR")) {
            TextView textView = m107433a0().f116029f;
            Colors colorsM107440b0 = m107440b0();
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            textView.setTextColor(colorsM107440b0.m108900d(contextRequireContext));
            TextView textView2 = m107433a0().f116028e;
            Colors colorsM107440b1 = m107440b0();
            Context contextRequireContext2 = requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
            textView2.setTextColor(colorsM107440b1.m108899c(contextRequireContext2));
        }
        m107433a0().f116027d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.reader.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrightnessFragment.m107437g0(this.f116468b, view2);
            }
        });
        m107433a0().f116026c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.reader.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrightnessFragment.m107438h0(this.f116469b, view2);
            }
        });
        m107433a0().f116028e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.reader.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrightnessFragment.m107439i0(this.f116470b, view2);
            }
        });
    }
}
