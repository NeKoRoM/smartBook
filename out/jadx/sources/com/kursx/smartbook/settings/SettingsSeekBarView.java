package com.kursx.smartbook.settings;

import android.widget.SeekBar;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.interfaces.SeekBarListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/settings/SettingsSeekBarView;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "a", "Lcom/kursx/smartbook/prefs/Preferences;", "()Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SettingsSeekBarView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.SettingsSeekBarView$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"com/kursx/smartbook/settings/SettingsSeekBarView$1", "Lcom/kursx/smartbook/shared/interfaces/SeekBarListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public final class C153641 extends SeekBarListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f115501a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SettingsSeekBarView f115502b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ KeyValue f115503c;

        @Override // com.kursx.smartbook.shared.interfaces.SeekBarListener, android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            Intrinsics.m151744j(seekBar, "seekBar");
            if (progress < this.f115501a) {
                this.f115502b.getPrefs().m104961x(this.f115503c, this.f115501a);
            } else {
                this.f115502b.getPrefs().m104961x(this.f115503c, progress);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }
}
