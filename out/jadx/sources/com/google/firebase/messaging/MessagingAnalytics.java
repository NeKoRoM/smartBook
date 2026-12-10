package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.ProductData;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
public class MessagingAnalytics {
    /* JADX INFO: renamed from: A */
    static void m85370A(String str, Bundle bundle) {
        try {
            FirebaseApp.m82267l();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String strM85378d = m85378d(bundle);
            if (strM85378d != null) {
                bundle2.putString("_nmid", strM85378d);
            }
            String strM85379e = m85379e(bundle);
            if (strM85379e != null) {
                bundle2.putString("_nmn", strM85379e);
            }
            String strM85383i = m85383i(bundle);
            if (!TextUtils.isEmpty(strM85383i)) {
                bundle2.putString("label", strM85383i);
            }
            String strM85381g = m85381g(bundle);
            if (!TextUtils.isEmpty(strM85381g)) {
                bundle2.putString("message_channel", strM85381g);
            }
            String strM85392r = m85392r(bundle);
            if (strM85392r != null) {
                bundle2.putString("_nt", strM85392r);
            }
            String strM85386l = m85386l(bundle);
            if (strM85386l != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(strM85386l));
                } catch (NumberFormatException e3) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e3);
                }
            }
            String strM85394t = m85394t(bundle);
            if (strM85394t != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(strM85394t));
                } catch (NumberFormatException e4) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e4);
                }
            }
            String strM85388n = m85388n(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", strM85388n);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.m82267l().m82278j(AnalyticsConnector.class);
            if (analyticsConnector != null) {
                analyticsConnector.mo82350a(AppMeasurement.FCM_ORIGIN, str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    /* JADX INFO: renamed from: B */
    private static void m85371B(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                return;
            }
            return;
        }
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.m82267l().m82278j(AnalyticsConnector.class);
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
        }
        if (analyticsConnector == null) {
            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
            return;
        }
        String string = bundle.getString("google.c.a.c_id");
        analyticsConnector.mo82351b(AppMeasurement.FCM_ORIGIN, "_ln", string);
        Bundle bundle2 = new Bundle();
        bundle2.putString("source", "Firebase");
        bundle2.putString("medium", "notification");
        bundle2.putString("campaign", string);
        analyticsConnector.mo82350a(AppMeasurement.FCM_ORIGIN, "_cmp", bundle2);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m85372C(Intent intent) {
        if (intent == null || m85395u(intent)) {
            return false;
        }
        return m85375a();
    }

    /* JADX INFO: renamed from: D */
    public static boolean m85373D(Intent intent) {
        if (intent == null || m85395u(intent)) {
            return false;
        }
        return m85374E(intent.getExtras());
    }

    /* JADX INFO: renamed from: E */
    public static boolean m85374E(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    /* JADX INFO: renamed from: a */
    static boolean m85375a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            FirebaseApp.m82267l();
            Context contextM82279k = FirebaseApp.m82267l().m82279k();
            SharedPreferences sharedPreferences = contextM82279k.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = contextM82279k.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextM82279k.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    static MessagingClientEvent m85376b(MessagingClientEvent.Event event, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        MessagingClientEvent.Builder builderM85576j = MessagingClientEvent.m85551p().m85580n(m85393s(extras)).m85571e(event).m85572f(m85380f(extras)).m85575i(m85389o()).m85578l(MessagingClientEvent.SDKPlatform.ANDROID).m85574h(m85387m(extras)).m85576j(m85385k(extras));
        String strM85382h = m85382h(extras);
        if (strM85382h != null) {
            builderM85576j.m85573g(strM85382h);
        }
        String strM85392r = m85392r(extras);
        if (strM85392r != null) {
            builderM85576j.m85579m(strM85392r);
        }
        String strM85377c = m85377c(extras);
        if (strM85377c != null) {
            builderM85576j.m85569c(strM85377c);
        }
        String strM85383i = m85383i(extras);
        if (strM85383i != null) {
            builderM85576j.m85568b(strM85383i);
        }
        String strM85379e = m85379e(extras);
        if (strM85379e != null) {
            builderM85576j.m85570d(strM85379e);
        }
        long jM85391q = m85391q(extras);
        if (jM85391q > 0) {
            builderM85576j.m85577k(jM85391q);
        }
        return builderM85576j.m85567a();
    }

    /* JADX INFO: renamed from: c */
    static String m85377c(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    /* JADX INFO: renamed from: d */
    static String m85378d(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    /* JADX INFO: renamed from: e */
    static String m85379e(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    /* JADX INFO: renamed from: f */
    static String m85380f(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) Tasks.await(FirebaseInstallations.m85100q(FirebaseApp.m82267l()).getId());
        } catch (InterruptedException | ExecutionException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    static String m85381g(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    /* JADX INFO: renamed from: h */
    static String m85382h(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    /* JADX INFO: renamed from: i */
    static String m85383i(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    /* JADX INFO: renamed from: j */
    private static int m85384j(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: k */
    static int m85385k(Bundle bundle) {
        int iM85390p = m85390p(bundle);
        if (iM85390p == 2) {
            return 5;
        }
        return iM85390p == 1 ? 10 : 0;
    }

    /* JADX INFO: renamed from: l */
    static String m85386l(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    /* JADX INFO: renamed from: m */
    static MessagingClientEvent.MessageType m85387m(Bundle bundle) {
        return (bundle == null || !NotificationParams.m85411t(bundle)) ? MessagingClientEvent.MessageType.DATA_MESSAGE : MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION;
    }

    /* JADX INFO: renamed from: n */
    static String m85388n(Bundle bundle) {
        return (bundle == null || !NotificationParams.m85411t(bundle)) ? "data" : C14170v8.h.f104168d;
    }

    /* JADX INFO: renamed from: o */
    static String m85389o() {
        return FirebaseApp.m82267l().m82279k().getPackageName();
    }

    /* JADX INFO: renamed from: p */
    static int m85390p(Bundle bundle) {
        String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        return m85384j(string);
    }

    /* JADX INFO: renamed from: q */
    static long m85391q(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException e3) {
                Log.w("FirebaseMessaging", "error parsing project number", e3);
            }
        }
        FirebaseApp firebaseAppM82267l = FirebaseApp.m82267l();
        String strM82309e = firebaseAppM82267l.m82281n().m82309e();
        if (strM82309e != null) {
            try {
                return Long.parseLong(strM82309e);
            } catch (NumberFormatException e4) {
                Log.w("FirebaseMessaging", "error parsing sender ID", e4);
            }
        }
        String strM82307c = firebaseAppM82267l.m82281n().m82307c();
        if (strM82307c.startsWith("1:")) {
            String[] strArrSplit = strM82307c.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (strArrSplit.length < 2) {
                return 0L;
            }
            String str = strArrSplit[1];
            if (str.isEmpty()) {
                return 0L;
            }
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e5) {
                Log.w("FirebaseMessaging", "error parsing app ID", e5);
            }
        } else {
            try {
                return Long.parseLong(strM82307c);
            } catch (NumberFormatException e6) {
                Log.w("FirebaseMessaging", "error parsing app ID", e6);
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: r */
    static String m85392r(Bundle bundle) {
        String string = bundle.getString("from");
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    /* JADX INFO: renamed from: s */
    static int m85393s(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    static String m85394t(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private static boolean m85395u(Intent intent) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction());
    }

    /* JADX INFO: renamed from: v */
    public static void m85396v(Intent intent) {
        m85370A("_nd", intent.getExtras());
    }

    /* JADX INFO: renamed from: w */
    public static void m85397w(Intent intent) {
        m85370A("_nf", intent.getExtras());
    }

    /* JADX INFO: renamed from: x */
    public static void m85398x(Bundle bundle) {
        m85371B(bundle);
        m85370A("_no", bundle);
    }

    /* JADX INFO: renamed from: y */
    public static void m85399y(Intent intent) {
        if (m85373D(intent)) {
            m85370A("_nr", intent.getExtras());
        }
        if (m85372C(intent)) {
            m85400z(MessagingClientEvent.Event.MESSAGE_DELIVERED, intent, FirebaseMessaging.m85316s());
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m85400z(MessagingClientEvent.Event event, Intent intent, TransportFactory transportFactory) {
        if (transportFactory == null) {
            Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
            return;
        }
        MessagingClientEvent messagingClientEventM85376b = m85376b(event, intent);
        if (messagingClientEventM85376b == null) {
            return;
        }
        try {
            transportFactory.mo66594a("FCM_CLIENT_EVENT_LOGGING", MessagingClientEventExtension.class, Encoding.m66585b("proto"), new Transformer() { // from class: com.google.firebase.messaging.w
                @Override // com.google.android.datatransport.Transformer
                public final Object apply(Object obj) {
                    return ((MessagingClientEventExtension) obj).m85586c();
                }
            }).mo66593b(Event.m66588g(MessagingClientEventExtension.m85584b().m85588b(messagingClientEventM85376b).m85587a(), ProductData.m66591b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (RuntimeException e3) {
            Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e3);
        }
    }
}
