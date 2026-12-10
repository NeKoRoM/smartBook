package com.kursx.smartbook.settings.reader.colors;

import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.OnColorChangedListener;
import com.flask.colorpicker.OnColorSelectedListener;
import com.flask.colorpicker.slider.LightnessSlider;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.settings.reader.colors.ColorWheelFragment;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/colors/ColorWheelFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "i", "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "j", "Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "X", "()Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;", "setColorPicker", "(Lcom/kursx/smartbook/settings/reader/colors/ColorPicker;)V", "colorPicker", CampaignEx.JSON_KEY_AD_K, "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class ColorWheelFragment extends Hilt_ColorWheelFragment {

    /* JADX INFO: renamed from: l */
    public static final int f116493l = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ColorPicker colorPicker;

    public ColorWheelFragment() {
        super(R.layout.f115420g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final Unit m107611Y(ColorPickerView colorPickerView, LightnessSlider lightnessSlider, int i3) {
        colorPickerView.m66508h(i3, false);
        lightnessSlider.setColor(i3);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final void m107612Z(ColorWheelFragment colorWheelFragment, String str, int i3) {
        colorWheelFragment.m107614X().m107598f(i3);
        FragmentActivity fragmentActivityRequireActivity = colorWheelFragment.requireActivity();
        InterfaceSettingsActivity interfaceSettingsActivity = fragmentActivityRequireActivity instanceof InterfaceSettingsActivity ? (InterfaceSettingsActivity) fragmentActivityRequireActivity : null;
        if (interfaceSettingsActivity != null) {
            colorWheelFragment.m107614X().m107596d(interfaceSettingsActivity, str, i3);
        }
        colorWheelFragment.requireActivity().getSupportFragmentManager().m30962H1("COLOR", BundleKt.m27422b(TuplesKt.m150704a("COLOR", Integer.valueOf(i3))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final void m107613a0(ColorWheelFragment colorWheelFragment, String str, int i3) {
        colorWheelFragment.m107614X().m107598f(i3);
        FragmentActivity fragmentActivityRequireActivity = colorWheelFragment.requireActivity();
        InterfaceSettingsActivity interfaceSettingsActivity = fragmentActivityRequireActivity instanceof InterfaceSettingsActivity ? (InterfaceSettingsActivity) fragmentActivityRequireActivity : null;
        if (interfaceSettingsActivity != null) {
            colorWheelFragment.m107614X().m107596d(interfaceSettingsActivity, str, i3);
        }
        colorWheelFragment.requireActivity().getSupportFragmentManager().m30962H1("COLOR", BundleKt.m27422b(TuplesKt.m150704a("COLOR", Integer.valueOf(i3))));
    }

    /* JADX INFO: renamed from: X */
    public final ColorPicker m107614X() {
        ColorPicker colorPicker = this.colorPicker;
        if (colorPicker != null) {
            return colorPicker;
        }
        Intrinsics.m151734B("colorPicker");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        final String string = requireArguments().getString("KEY");
        if (string == null) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id.f115309K0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        final ColorPickerView colorPickerView = (ColorPickerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.f115311L0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        final LightnessSlider lightnessSlider = (LightnessSlider) viewFindViewById2;
        lightnessSlider.setColorPicker(colorPickerView);
        colorPickerView.m66508h(m107614X().getColor(), false);
        lightnessSlider.setColor(m107614X().getColor());
        m107614X().m107593a(new Function1() { // from class: w0.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ColorWheelFragment.m107611Y(colorPickerView, lightnessSlider, ((Integer) obj).intValue());
            }
        });
        colorPickerView.m66506b(new OnColorSelectedListener() { // from class: w0.d
            @Override // com.flask.colorpicker.OnColorSelectedListener
            /* JADX INFO: renamed from: a */
            public final void mo66514a(int i3) {
                ColorWheelFragment.m107612Z(this.f195315a, string, i3);
            }
        });
        colorPickerView.m66505a(new OnColorChangedListener() { // from class: w0.e
            @Override // com.flask.colorpicker.OnColorChangedListener
            /* JADX INFO: renamed from: a */
            public final void mo66513a(int i3) {
                ColorWheelFragment.m107613a0(this.f195317a, string, i3);
            }
        });
    }
}
