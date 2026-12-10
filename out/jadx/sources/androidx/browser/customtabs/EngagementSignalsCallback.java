package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: loaded from: classes12.dex */
public interface EngagementSignalsCallback {
    void onGreatestScrollPercentageIncreased(int i3, Bundle bundle);

    void onSessionEnded(boolean z2, Bundle bundle);

    void onVerticalScrollEvent(boolean z2, Bundle bundle);
}
