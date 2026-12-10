package com.google.firebase.messaging;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.browser.trusted.AbstractC0509g;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.drive.DriveFile;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes12.dex */
public final class CommonNotificationBuilder {

    /* JADX INFO: renamed from: a */
    private static final AtomicInteger f91149a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: loaded from: classes2.dex */
    public static class DisplayNotificationInfo {

        /* JADX INFO: renamed from: a */
        public final NotificationCompat.Builder f91150a;

        /* JADX INFO: renamed from: b */
        public final String f91151b;

        /* JADX INFO: renamed from: c */
        public final int f91152c;

        DisplayNotificationInfo(NotificationCompat.Builder builder, String str, int i3) {
            this.f91150a = builder;
            this.f91151b = str;
            this.f91152c = i3;
        }
    }

    /* JADX INFO: renamed from: a */
    private static PendingIntent m85238a(Context context, NotificationParams notificationParams, String str, PackageManager packageManager) {
        Intent intentM85243f = m85243f(str, notificationParams, packageManager);
        if (intentM85243f == null) {
            return null;
        }
        intentM85243f.addFlags(67108864);
        intentM85243f.putExtras(notificationParams.m85434y());
        if (m85254q(notificationParams)) {
            intentM85243f.putExtra("gcm.n.analytics_data", notificationParams.m85433x());
        }
        return PendingIntent.getActivity(context, m85244g(), intentM85243f, m85249l(1073741824));
    }

    /* JADX INFO: renamed from: b */
    private static PendingIntent m85239b(Context context, Context context2, NotificationParams notificationParams) {
        if (m85254q(notificationParams)) {
            return m85240c(context, context2, new Intent(CloudMessagingReceiver.IntentActionKeys.NOTIFICATION_DISMISS).putExtras(notificationParams.m85433x()));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static PendingIntent m85240c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, m85244g(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra(CloudMessagingReceiver.IntentKeys.WRAPPED_INTENT, intent), m85249l(1073741824));
    }

    /* JADX INFO: renamed from: d */
    public static DisplayNotificationInfo m85241d(Context context, Context context2, NotificationParams notificationParams, String str, Bundle bundle) {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context2, str);
        String strM85428n = notificationParams.m85428n(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strM85428n)) {
            builder.m26602p(strM85428n);
        }
        String strM85428n2 = notificationParams.m85428n(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strM85428n2)) {
            builder.m26601o(strM85428n2);
            builder.m26582E(new NotificationCompat.BigTextStyle().m26553q(strM85428n2));
        }
        builder.m26580C(m85250m(packageManager, resources, packageName, notificationParams.m85430p("gcm.n.icon"), bundle));
        Uri uriM85251n = m85251n(packageName, notificationParams, resources);
        if (uriM85251n != null) {
            builder.m26581D(uriM85251n);
        }
        builder.m26600n(m85238a(context, notificationParams, packageName, packageManager));
        PendingIntent pendingIntentM85239b = m85239b(context, context2, notificationParams);
        if (pendingIntentM85239b != null) {
            builder.m26604r(pendingIntentM85239b);
        }
        Integer numM85245h = m85245h(context2, notificationParams.m85430p("gcm.n.color"), bundle);
        if (numM85245h != null) {
            builder.m26599m(numM85245h.intValue());
        }
        builder.m26597k(!notificationParams.m85416a("gcm.n.sticky"));
        builder.m26608w(notificationParams.m85416a("gcm.n.local_only"));
        String strM85430p = notificationParams.m85430p("gcm.n.ticker");
        if (strM85430p != null) {
            builder.m26584G(strM85430p);
        }
        Integer numM85427m = notificationParams.m85427m();
        if (numM85427m != null) {
            builder.m26611z(numM85427m.intValue());
        }
        Integer numM85432r = notificationParams.m85432r();
        if (numM85432r != null) {
            builder.m26586I(numM85432r.intValue());
        }
        Integer numM85426l = notificationParams.m85426l();
        if (numM85426l != null) {
            builder.m26609x(numM85426l.intValue());
        }
        Long lM85424j = notificationParams.m85424j("gcm.n.event_time");
        if (lM85424j != null) {
            builder.m26579B(true);
            builder.m26587J(lM85424j.longValue());
        }
        long[] jArrM85431q = notificationParams.m85431q();
        if (jArrM85431q != null) {
            builder.m26585H(jArrM85431q);
        }
        int[] iArrM85419e = notificationParams.m85419e();
        if (iArrM85419e != null) {
            builder.m26607v(iArrM85419e[0], iArrM85419e[1], iArrM85419e[2]);
        }
        builder.m26603q(m85246i(notificationParams));
        return new DisplayNotificationInfo(builder, m85252o(notificationParams), 0);
    }

    /* JADX INFO: renamed from: e */
    static DisplayNotificationInfo m85242e(Context context, NotificationParams notificationParams) {
        Bundle bundleM85247j = m85247j(context.getPackageManager(), context.getPackageName());
        return m85241d(context, context, notificationParams, m85248k(context, notificationParams.m85425k(), bundleM85247j), bundleM85247j);
    }

    /* JADX INFO: renamed from: f */
    private static Intent m85243f(String str, NotificationParams notificationParams, PackageManager packageManager) {
        String strM85430p = notificationParams.m85430p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strM85430p)) {
            Intent intent = new Intent(strM85430p);
            intent.setPackage(str);
            intent.setFlags(DriveFile.MODE_READ_ONLY);
            return intent;
        }
        Uri uriM85420f = notificationParams.m85420f();
        if (uriM85420f != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriM85420f);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    /* JADX INFO: renamed from: g */
    private static int m85244g() {
        return f91149a.incrementAndGet();
    }

    /* JADX INFO: renamed from: h */
    private static Integer m85245h(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i3 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i3 == 0) {
            return null;
        }
        try {
            return Integer.valueOf(ContextCompat.getColor(context, i3));
        } catch (Resources.NotFoundException unused2) {
            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX INFO: renamed from: i */
    private static int m85246i(NotificationParams notificationParams) {
        boolean zM85416a = notificationParams.m85416a("gcm.n.default_sound");
        ?? r2 = zM85416a;
        if (notificationParams.m85416a("gcm.n.default_vibrate_timings")) {
            r2 = (zM85416a ? 1 : 0) | 2;
        }
        return notificationParams.m85416a("gcm.n.default_light_settings") ? r2 | 4 : r2;
    }

    /* JADX INFO: renamed from: j */
    private static Bundle m85247j(PackageManager packageManager, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle;
            }
        } catch (PackageManager.NameNotFoundException e3) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e3);
        }
        return Bundle.EMPTY;
    }

    /* JADX INFO: renamed from: k */
    public static String m85248k(Context context, String str, Bundle bundle) {
        String string;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (notificationManager.getNotificationChannel(str) != null) {
                    return str;
                }
                Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (TextUtils.isEmpty(string2)) {
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                if (notificationManager.getNotificationChannel(string2) != null) {
                    return string2;
                }
                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                if (identifier == 0) {
                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                notificationManager.createNotificationChannel(AbstractC0509g.m2119a("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    private static int m85249l(int i3) {
        return Build.VERSION.SDK_INT >= 23 ? i3 | 67108864 : i3;
    }

    /* JADX INFO: renamed from: m */
    private static int m85250m(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && m85253p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && m85253p(resources, identifier2)) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i3 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i3 == 0 || !m85253p(resources, i3)) {
            try {
                i3 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e3) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e3);
            }
        }
        return (i3 == 0 || !m85253p(resources, i3)) ? android.R.drawable.sym_def_app_icon : i3;
    }

    /* JADX INFO: renamed from: n */
    private static Uri m85251n(String str, NotificationParams notificationParams, Resources resources) {
        String strM85429o = notificationParams.m85429o();
        if (TextUtils.isEmpty(strM85429o)) {
            return null;
        }
        if ("default".equals(strM85429o) || resources.getIdentifier(strM85429o, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strM85429o);
    }

    /* JADX INFO: renamed from: o */
    private static String m85252o(NotificationParams notificationParams) {
        String strM85430p = notificationParams.m85430p("gcm.n.tag");
        if (!TextUtils.isEmpty(strM85430p)) {
            return strM85430p;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: p */
    private static boolean m85253p(Resources resources, int i3) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!AbstractC12083a.m85550a(resources.getDrawable(i3, null))) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i3);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i3 + ", treating it as an invalid icon");
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    static boolean m85254q(NotificationParams notificationParams) {
        return notificationParams.m85416a("google.c.a.e");
    }
}
