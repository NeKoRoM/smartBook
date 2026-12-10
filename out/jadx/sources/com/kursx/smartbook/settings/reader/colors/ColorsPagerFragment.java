package com.kursx.smartbook.settings.reader.colors;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p504lifecycle.Lifecycle;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentColorPagerBinding;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.settings.reader.colors.ColorsPagerFragment;
import com.kursx.smartbook.shared.preferences.Colors;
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

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorsPagerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "i", "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "j", "Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "V", "()Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "setColorPicker", "(Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;)V", "colorPicker", "Lcom/kursx/smartbook/settings/databinding/FragmentColorPagerBinding;", CampaignEx.JSON_KEY_AD_K, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "W", "()Lcom/kursx/smartbook/settings/databinding/FragmentColorPagerBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "l", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ColorsPagerFragment extends Hilt_ColorsPagerFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ColorPicker colorPicker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ViewBindingProperty view;

    /* JADX INFO: renamed from: m */
    static final /* synthetic */ KProperty[] f116502m = {Reflection.m151775j(new PropertyReference1Impl(ColorsPagerFragment.class, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getView()Lcom/kursx/smartbook/settings/databinding/FragmentColorPagerBinding;", 0))};

    /* JADX INFO: renamed from: n */
    public static final int f116503n = 8;

    public ColorsPagerFragment() {
        super(R.layout.f115418e);
        this.view = FragmentViewBindings.m42712e(this, new Function1<ColorsPagerFragment, FragmentColorPagerBinding>() { // from class: com.kursx.smartbook.settings.reader.colors.ColorsPagerFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentColorPagerBinding.m107199a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
    }

    /* JADX INFO: renamed from: W */
    private final FragmentColorPagerBinding m107647W() {
        return (FragmentColorPagerBinding) this.view.getValue(this, f116502m[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final void m107648X(TabLayout.Tab tab, int i3) {
        Intrinsics.m151744j(tab, "<unused var>");
    }

    /* JADX INFO: renamed from: V */
    public final ColorPicker m107649V() {
        ColorPicker colorPicker = this.colorPicker;
        if (colorPicker != null) {
            return colorPicker;
        }
        Intrinsics.m151734B("colorPicker");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View v2, Bundle savedInstanceState) {
        Intrinsics.m151744j(v2, "v");
        final Bundle bundleRequireArguments = requireArguments();
        Intrinsics.m151743i(bundleRequireArguments, "requireArguments(...)");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        InterfaceSettingsActivity interfaceSettingsActivity = fragmentActivityRequireActivity instanceof InterfaceSettingsActivity ? (InterfaceSettingsActivity) fragmentActivityRequireActivity : null;
        if (interfaceSettingsActivity != null) {
            interfaceSettingsActivity.m107490v0(bundleRequireArguments.getString("TITLE"));
        }
        String string = bundleRequireArguments.getString("KEY");
        if (string == null) {
            return;
        }
        m107649V().m107597e();
        ColorPicker colorPickerM107649V = m107649V();
        Integer numM107595c = m107649V().m107595c(string);
        if (numM107595c != null) {
            colorPickerM107649V.m107598f(numM107595c.intValue());
            final FragmentManager parentFragmentManager = getParentFragmentManager();
            final Lifecycle lifecycle = getLifecycle();
            m107647W().f116033b.setAdapter(new FragmentStateAdapter(parentFragmentManager, lifecycle) { // from class: com.kursx.smartbook.settings.reader.colors.ColorsPagerFragment$onViewCreated$adapter$1
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public int getItemCount() {
                    return 2;
                }

                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                /* JADX INFO: renamed from: j */
                public Fragment mo41335j(int position) {
                    Fragment colorWheelFragment = position == 0 ? new ColorWheelFragment() : new ColorIdFragment();
                    colorWheelFragment.setArguments(bundleRequireArguments);
                    return colorWheelFragment;
                }
            });
            new TabLayoutMediator(m107647W().f116034c, m107647W().f116033b, new TabLayoutMediator.TabConfigurationStrategy() { // from class: w0.p
                @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                /* JADX INFO: renamed from: a */
                public final void mo78171a(TabLayout.Tab tab, int i3) {
                    ColorsPagerFragment.m107648X(tab, i3);
                }
            }).m78169a();
        }
    }
}
