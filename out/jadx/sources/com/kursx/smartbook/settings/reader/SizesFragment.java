package com.kursx.smartbook.settings.reader;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.interfaces.SeekBarListener;
import com.mbridge.msdk.MBridgeConstans;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/SizesFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "V", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs$settings_release", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/ABTesting;", "i", "Lcom/kursx/smartbook/shared/ABTesting;", "U", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting$settings_release", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class SizesFragment extends Hilt_SizesFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public ABTesting abTesting;

    public SizesFragment() {
        super(R.layout.f115433t);
    }

    /* JADX INFO: renamed from: U */
    public final ABTesting m107553U() {
        ABTesting aBTesting = this.abTesting;
        if (aBTesting != null) {
            return aBTesting;
        }
        Intrinsics.m151734B("abTesting");
        return null;
    }

    /* JADX INFO: renamed from: V */
    public final Preferences m107554V() {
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
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.settings.reader.InterfaceSettingsActivity");
        final InterfaceSettingsActivity interfaceSettingsActivity = (InterfaceSettingsActivity) fragmentActivityRequireActivity;
        View viewFindViewById = view.findViewById(R.id.f115312M);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        SeekBar seekBar = (SeekBar) viewFindViewById;
        seekBar.setProgress(m107553U().m108127j("en"));
        View viewFindViewById2 = view.findViewById(R.id.f115314N);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        SeekBar seekBar2 = (SeekBar) viewFindViewById2;
        seekBar2.setProgress(m107553U().m108128k());
        View viewFindViewById3 = view.findViewById(R.id.f115316O);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        SeekBar seekBar3 = (SeekBar) viewFindViewById3;
        seekBar3.setProgress(m107553U().m108118a());
        View viewFindViewById4 = view.findViewById(R.id.f115318P);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        SeekBar seekBar4 = (SeekBar) viewFindViewById4;
        seekBar4.setProgress(m107554V().m104943d(KeyValue.INSTANCE.m104919s()));
        seekBar.setOnSeekBarChangeListener(new SeekBarListener() { // from class: com.kursx.smartbook.settings.reader.SizesFragment.onViewCreated.1
            @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar5, int progress, boolean fromUser) {
                Intrinsics.m151744j(seekBar5, "seekBar");
                SizesFragment.this.m107554V().m104929A(SBKey.SETTINGS_TEXT_SIZE.f112702c, progress);
                interfaceSettingsActivity.m107488M0();
            }
        });
        seekBar2.setOnSeekBarChangeListener(new SeekBarListener() { // from class: com.kursx.smartbook.settings.reader.SizesFragment.onViewCreated.2
            @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar5, int progress, boolean fromUser) {
                Intrinsics.m151744j(seekBar5, "seekBar");
                SizesFragment.this.m107554V().m104929A(SBKey.SETTINGS_TRANSLATION_SIZE.f112707c, progress);
                interfaceSettingsActivity.m107488M0();
            }
        });
        seekBar3.setOnSeekBarChangeListener(new SeekBarListener() { // from class: com.kursx.smartbook.settings.reader.SizesFragment.onViewCreated.3
            @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar5, int progress, boolean fromUser) {
                Intrinsics.m151744j(seekBar5, "seekBar");
                SizesFragment.this.m107554V().m104929A(SBKey.SETTINGS_BUTTONS_SIZE.f112682c, progress);
                interfaceSettingsActivity.m107488M0();
            }
        });
        seekBar4.setOnSeekBarChangeListener(new SeekBarListener() { // from class: com.kursx.smartbook.settings.reader.SizesFragment.onViewCreated.4
            @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar5, int progress, boolean fromUser) {
                Intrinsics.m151744j(seekBar5, "seekBar");
                SizesFragment.this.m107554V().m104961x(KeyValue.INSTANCE.m104919s(), progress);
                interfaceSettingsActivity.m107488M0();
            }
        });
        if (Build.VERSION.SDK_INT >= 26) {
            seekBar.setMin(10);
            seekBar2.setMin(10);
            seekBar3.setMin(10);
            seekBar4.setMin(0);
        }
        seekBar.setMax(50);
        seekBar2.setMax(50);
        seekBar3.setMax(50);
        seekBar4.setMax(20);
    }
}
