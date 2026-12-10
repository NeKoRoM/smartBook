package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import androidx.core.app.NotificationManagerCompat;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public abstract class TrustedWebActivityService extends Service {

    /* JADX INFO: renamed from: b */
    private NotificationManager f3803b;

    /* JADX INFO: renamed from: c */
    int f3804c;

    /* JADX INFO: renamed from: d */
    private final ITrustedWebActivityService.Stub f3805d;

    /* JADX INFO: renamed from: androidx.browser.trusted.TrustedWebActivityService$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class BinderC05011 extends ITrustedWebActivityService.Stub {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TrustedWebActivityService f3806b;

        /* JADX INFO: renamed from: i0 */
        private void m2104i0() {
            TrustedWebActivityService trustedWebActivityService = this.f3806b;
            if (trustedWebActivityService.f3804c == -1) {
                String[] packagesForUid = trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                if (packagesForUid == null) {
                    packagesForUid = new String[0];
                }
                Token tokenLoad = this.f3806b.m2096c().load();
                PackageManager packageManager = this.f3806b.getPackageManager();
                if (tokenLoad != null) {
                    for (String str : packagesForUid) {
                        if (tokenLoad.m2084a(str, packageManager)) {
                            this.f3806b.f3804c = Binder.getCallingUid();
                            break;
                        }
                    }
                }
            }
            if (this.f3806b.f3804c != Binder.getCallingUid()) {
                throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
            }
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /* JADX INFO: renamed from: F */
        public Bundle mo218F(String str, Bundle bundle, IBinder iBinder) {
            m2104i0();
            return this.f3806b.m2099f(str, bundle, TrustedWebActivityCallbackRemote.m2093a(iBinder));
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /* JADX INFO: renamed from: G */
        public Bundle mo219G() {
            m2104i0();
            return this.f3806b.m2101h();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /* JADX INFO: renamed from: O */
        public Bundle mo220O() {
            m2104i0();
            return new TrustedWebActivityServiceConnection.ActiveNotificationsArgs(this.f3806b.m2100g()).m2106a();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /* JADX INFO: renamed from: V */
        public int mo221V() {
            m2104i0();
            return this.f3806b.m2102i();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /* JADX INFO: renamed from: W */
        public Bundle mo222W(Bundle bundle) {
            m2104i0();
            return new TrustedWebActivityServiceConnection.ResultArgs(this.f3806b.m2097d(TrustedWebActivityServiceConnection.NotificationsEnabledArgs.m2108a(bundle).f3813a)).m2110a();
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /* JADX INFO: renamed from: X */
        public void mo223X(Bundle bundle) {
            m2104i0();
            TrustedWebActivityServiceConnection.CancelNotificationArgs cancelNotificationArgsM2107a = TrustedWebActivityServiceConnection.CancelNotificationArgs.m2107a(bundle);
            this.f3806b.m2098e(cancelNotificationArgsM2107a.f3811a, cancelNotificationArgsM2107a.f3812b);
        }

        @Override // android.support.customtabs.trusted.ITrustedWebActivityService
        /* JADX INFO: renamed from: k */
        public Bundle mo224k(Bundle bundle) {
            m2104i0();
            TrustedWebActivityServiceConnection.NotifyNotificationArgs notifyNotificationArgsM2109a = TrustedWebActivityServiceConnection.NotifyNotificationArgs.m2109a(bundle);
            return new TrustedWebActivityServiceConnection.ResultArgs(this.f3806b.m2103j(notifyNotificationArgsM2109a.f3814a, notifyNotificationArgsM2109a.f3815b, notifyNotificationArgsM2109a.f3816c, notifyNotificationArgsM2109a.f3817d)).m2110a();
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m2094a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    /* JADX INFO: renamed from: b */
    private void m2095b() {
        if (this.f3803b == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract TokenStore m2096c();

    /* JADX INFO: renamed from: d */
    public boolean m2097d(String str) {
        m2095b();
        if (!NotificationManagerCompat.m26771d(this).m26773a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return NotificationApiHelperForO.m2077b(this.f3803b, m2094a(str));
    }

    /* JADX INFO: renamed from: e */
    public void m2098e(String str, int i3) {
        m2095b();
        this.f3803b.cancel(str, i3);
    }

    /* JADX INFO: renamed from: f */
    public Bundle m2099f(String str, Bundle bundle, TrustedWebActivityCallbackRemote trustedWebActivityCallbackRemote) {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public Parcelable[] m2100g() {
        m2095b();
        if (Build.VERSION.SDK_INT >= 23) {
            return NotificationApiHelperForM.m2075a(this.f3803b);
        }
        throw new IllegalStateException("onGetActiveNotifications cannot be called pre-M.");
    }

    /* JADX INFO: renamed from: h */
    public Bundle m2101h() {
        int iM2102i = m2102i();
        Bundle bundle = new Bundle();
        if (iM2102i == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), iM2102i));
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public int m2102i() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m2103j(String str, int i3, Notification notification, String str2) {
        m2095b();
        if (!NotificationManagerCompat.m26771d(this).m26773a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String strM2094a = m2094a(str2);
            notification = NotificationApiHelperForO.m2076a(this, this.f3803b, notification, strM2094a, str2);
            if (!NotificationApiHelperForO.m2077b(this.f3803b, strM2094a)) {
                return false;
            }
        }
        this.f3803b.notify(str, i3, notification);
        return true;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f3805d;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f3803b = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f3804c = -1;
        return super.onUnbind(intent);
    }
}
