package com.p346my.tracker;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.p346my.tracker.ads.AdEvent;
import com.p346my.tracker.miniapps.MiniAppEvent;
import com.p346my.tracker.obfuscated.C18153a1;
import com.p346my.tracker.obfuscated.C18158b1;
import com.p346my.tracker.obfuscated.C18187h0;
import com.p346my.tracker.obfuscated.C18276z0;
import com.p346my.tracker.plugins.MyTrackerPluginConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class MyTracker {
    public static final String VERSION = "3.1.2";

    /* JADX INFO: renamed from: a */
    private static final List<MyTrackerPluginConfig> f129680a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: b */
    private static volatile C18187h0 f129681b;

    /* JADX INFO: loaded from: classes2.dex */
    public interface AttributionListener {
        void onReceiveAttribution(MyTrackerAttribution myTrackerAttribution);
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface FlushListener {
        void onResult(boolean z2);
    }

    /* JADX INFO: renamed from: com.my.tracker.MyTracker$a */
    /* JADX INFO: loaded from: classes2.dex */
    static final class C18147a {

        /* JADX INFO: renamed from: a */
        static final C18153a1 f129682a;

        /* JADX INFO: renamed from: b */
        static final MyTrackerParams f129683b;

        /* JADX INFO: renamed from: c */
        static final MyTrackerConfig f129684c;

        static {
            C18153a1 c18153a1M118444t = C18153a1.m118444t();
            f129682a = c18153a1M118444t;
            f129684c = MyTrackerConfig.newConfig(c18153a1M118444t);
            f129683b = c18153a1M118444t.m118473j();
        }
    }

    private MyTracker() {
    }

    public static void applyPlugin(MyTrackerPluginConfig myTrackerPluginConfig) {
        f129680a.add(myTrackerPluginConfig);
    }

    public static void flush() {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118588a();
        }
    }

    public static void flush(FlushListener flushListener) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118593a(flushListener);
        }
    }

    public static String getInstanceId(Context context) {
        return C18158b1.m118520a(context);
    }

    public static MyTrackerConfig getTrackerConfig() {
        return C18147a.f129684c;
    }

    public static MyTrackerParams getTrackerParams() {
        return C18147a.f129683b;
    }

    public static String handleDeeplink(Intent intent) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 != null) {
            return c18187h0.m118587a(intent);
        }
        C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        return null;
    }

    public static void initTracker(String str, Application application) {
        if (TextUtils.isEmpty(str)) {
            C18276z0.m119118b("MyTracker initialization failed: id can't be empty");
            return;
        }
        if (f129681b != null) {
            C18276z0.m119120c("MyTracker has already been initialized");
            return;
        }
        synchronized (MyTracker.class) {
            try {
                if (f129681b != null) {
                    C18276z0.m119120c("MyTracker has already been initialized");
                    return;
                }
                C18153a1 c18153a1 = C18147a.f129682a;
                ArrayList arrayList = new ArrayList(f129680a);
                C18187h0 c18187h0M118586a = C18187h0.m118586a(str, c18153a1, application);
                c18187h0M118586a.m118599a(arrayList);
                f129681b = c18187h0M118586a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean isDebugMode() {
        return C18276z0.m119117a();
    }

    public static void onActivityResult(int i3, Intent intent) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118589a(i3, intent);
        }
    }

    public static void onPurchasesUpdated(int i3, List<Object> list) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118590a(i3, list);
        }
    }

    public static void setAttributionListener(AttributionListener attributionListener) {
        setAttributionListener(attributionListener, null);
    }

    public static void setAttributionListener(AttributionListener attributionListener, Handler handler) {
        C18147a.f129682a.m118447a(attributionListener, handler);
    }

    public static void setDebugMode(boolean z2) {
        C18276z0.m119116a(z2);
    }

    public static void trackAdEvent(AdEvent adEvent) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118594a(adEvent);
        }
    }

    public static void trackAppGalleryPurchaseEvent(Object obj, String str, String str2, String str3, Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118596a(obj, str, str2, str3, map);
        }
    }

    public static void trackEvent(String str) {
        trackEvent(str, null);
    }

    public static void trackEvent(String str, Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118598a(str, map);
        }
    }

    public static void trackInviteEvent() {
        trackInviteEvent(null);
    }

    public static void trackInviteEvent(Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118600a(map);
        }
    }

    public static void trackLaunchManually(Activity activity) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118592a(activity);
        }
    }

    public static void trackLevelEvent() {
        trackLevelEvent(null);
    }

    public static void trackLevelEvent(int i3, Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118591a(i3, map);
        }
    }

    public static void trackLevelEvent(Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118603b(map);
        }
    }

    public static void trackLoginEvent(String str, String str2) {
        trackLoginEvent(str, str2, null);
    }

    public static void trackLoginEvent(String str, String str2, Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118597a(str, str2, map);
        }
    }

    public static void trackMiniAppEvent(MiniAppEvent miniAppEvent) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118595a(miniAppEvent);
        }
    }

    public static void trackPurchaseEvent(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        trackPurchaseEvent(jSONObject, jSONObject2, str, null);
    }

    public static void trackPurchaseEvent(JSONObject jSONObject, JSONObject jSONObject2, String str, Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118601a(jSONObject, jSONObject2, str, map);
        }
    }

    public static void trackRegistrationEvent(String str, String str2) {
        trackRegistrationEvent(str, str2, null);
    }

    public static void trackRegistrationEvent(String str, String str2, Map<String, String> map) {
        C18187h0 c18187h0 = f129681b;
        if (c18187h0 == null) {
            C18276z0.m119118b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c18187h0.m118602b(str, str2, map);
        }
    }
}
