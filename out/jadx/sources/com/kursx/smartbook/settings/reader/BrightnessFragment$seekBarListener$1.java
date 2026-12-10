package com.kursx.smartbook.settings.reader;

import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.SeekBarListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m150671d2 = {"com/kursx/smartbook/settings/reader/BrightnessFragment$seekBarListener$1", "Lcom/kursx/smartbook/shared/interfaces/SeekBarListener;", "onProgressChanged", "", "seekBar", "Landroid/widget/SeekBar;", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BrightnessFragment$seekBarListener$1 extends SeekBarListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BrightnessFragment f116366a;

    BrightnessFragment$seekBarListener$1(BrightnessFragment brightnessFragment) {
        this.f116366a = brightnessFragment;
    }

    @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        Intrinsics.m151744j(seekBar, "seekBar");
        if (fromUser) {
            TextView resetBrightness = this.f116366a.m107433a0().f116028e;
            Intrinsics.m151743i(resetBrightness, "resetBrightness");
            ViewExtensionsKt.m108797r(resetBrightness);
            this.f116366a.m107441d0().m104929A(this.f116366a.m107434c0(), progress);
            this.f116366a.requireActivity().setResult(-1);
        }
        BrightnessFragment.Companion companion = BrightnessFragment.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this.f116366a.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        companion.m107443b(fragmentActivityRequireActivity, this.f116366a.m107441d0());
    }
}
