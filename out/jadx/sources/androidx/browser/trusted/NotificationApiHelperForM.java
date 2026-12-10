package androidx.browser.trusted;

import android.app.NotificationManager;
import android.os.Parcelable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
@RestrictTo
public class NotificationApiHelperForM {
    /* JADX INFO: renamed from: a */
    static Parcelable[] m2075a(NotificationManager notificationManager) {
        return notificationManager.getActiveNotifications();
    }
}
