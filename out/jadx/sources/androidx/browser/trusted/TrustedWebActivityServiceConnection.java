package androidx.browser.trusted;

import android.app.Notification;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;
import android.support.customtabs.trusted.ITrustedWebActivityService;

/* JADX INFO: loaded from: classes12.dex */
public final class TrustedWebActivityServiceConnection {

    /* JADX INFO: renamed from: a */
    private final ITrustedWebActivityService f3807a;

    /* JADX INFO: renamed from: b */
    private final ComponentName f3808b;

    /* JADX INFO: renamed from: androidx.browser.trusted.TrustedWebActivityServiceConnection$1 */
    /* JADX INFO: loaded from: classes.dex */
    class BinderC05021 extends ITrustedWebActivityCallback.Stub {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TrustedWebActivityCallback f3809b;

        @Override // android.support.customtabs.trusted.ITrustedWebActivityCallback
        /* JADX INFO: renamed from: b0 */
        public void mo214b0(String str, Bundle bundle) {
            this.f3809b.m2092a(str, bundle);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class ActiveNotificationsArgs {

        /* JADX INFO: renamed from: a */
        public final Parcelable[] f3810a;

        ActiveNotificationsArgs(Parcelable[] parcelableArr) {
            this.f3810a = parcelableArr;
        }

        /* JADX INFO: renamed from: a */
        public Bundle m2106a() {
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", this.f3810a);
            return bundle;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class CancelNotificationArgs {

        /* JADX INFO: renamed from: a */
        public final String f3811a;

        /* JADX INFO: renamed from: b */
        public final int f3812b;

        CancelNotificationArgs(String str, int i3) {
            this.f3811a = str;
            this.f3812b = i3;
        }

        /* JADX INFO: renamed from: a */
        public static CancelNotificationArgs m2107a(Bundle bundle) {
            TrustedWebActivityServiceConnection.m2105a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            TrustedWebActivityServiceConnection.m2105a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            return new CancelNotificationArgs(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class NotificationsEnabledArgs {

        /* JADX INFO: renamed from: a */
        public final String f3813a;

        NotificationsEnabledArgs(String str) {
            this.f3813a = str;
        }

        /* JADX INFO: renamed from: a */
        public static NotificationsEnabledArgs m2108a(Bundle bundle) {
            TrustedWebActivityServiceConnection.m2105a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new NotificationsEnabledArgs(bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class NotifyNotificationArgs {

        /* JADX INFO: renamed from: a */
        public final String f3814a;

        /* JADX INFO: renamed from: b */
        public final int f3815b;

        /* JADX INFO: renamed from: c */
        public final Notification f3816c;

        /* JADX INFO: renamed from: d */
        public final String f3817d;

        NotifyNotificationArgs(String str, int i3, Notification notification, String str2) {
            this.f3814a = str;
            this.f3815b = i3;
            this.f3816c = notification;
            this.f3817d = str2;
        }

        /* JADX INFO: renamed from: a */
        public static NotifyNotificationArgs m2109a(Bundle bundle) {
            TrustedWebActivityServiceConnection.m2105a(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
            TrustedWebActivityServiceConnection.m2105a(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
            TrustedWebActivityServiceConnection.m2105a(bundle, "android.support.customtabs.trusted.NOTIFICATION");
            TrustedWebActivityServiceConnection.m2105a(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
            return new NotifyNotificationArgs(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class ResultArgs {

        /* JADX INFO: renamed from: a */
        public final boolean f3818a;

        ResultArgs(boolean z2) {
            this.f3818a = z2;
        }

        /* JADX INFO: renamed from: a */
        public Bundle m2110a() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", this.f3818a);
            return bundle;
        }
    }

    TrustedWebActivityServiceConnection(ITrustedWebActivityService iTrustedWebActivityService, ComponentName componentName) {
        this.f3807a = iTrustedWebActivityService;
        this.f3808b = componentName;
    }

    /* JADX INFO: renamed from: a */
    static void m2105a(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        throw new IllegalArgumentException("Bundle must contain " + str);
    }
}
