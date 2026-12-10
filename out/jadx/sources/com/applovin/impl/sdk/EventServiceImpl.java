package com.applovin.impl.sdk;

import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.AbstractC5207vi;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5159u7;
import com.applovin.impl.sdk.network.C5055d;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C14170v8;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes14.dex */
public class EventServiceImpl implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList("landing", C14170v8.h.f104171e0, "resumed", "cf_start", "tos_ok", "gdpr_ok");

    /* JADX INFO: renamed from: a */
    private final C5018j f58114a;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f58115b = new AtomicBoolean();

    public EventServiceImpl(C5018j c5018j) {
        this.f58114a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private String m51586a() {
        return ((String) this.f58114a.m52027a(C5097sj.f59079w0)) + "4.0/pix";
    }

    /* JADX INFO: renamed from: a */
    private Map m51587a(C5159u7 c5159u7, Map map) {
        Map map2 = CollectionUtils.map(map);
        boolean zContains = this.f58114a.m52049c(C5097sj.f58721A0).contains(c5159u7.m52848c());
        map2.put("AppLovin-Event", zContains ? c5159u7.m52848c() : "postinstall");
        if (!zContains) {
            map2.put("AppLovin-Sub-Event", c5159u7.m52848c());
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    private Map m51588a(C5159u7 c5159u7, boolean z2) {
        boolean zContains = this.f58114a.m52049c(C5097sj.f58721A0).contains(c5159u7.m52848c());
        Map mapM52148a = this.f58114a.m52092x().m52148a(null, z2, false);
        mapM52148a.put(NotificationCompat.CATEGORY_EVENT, zContains ? c5159u7.m52848c() : "postinstall");
        mapM52148a.put("event_id", c5159u7.m52847b());
        mapM52148a.put("ts", Long.toString(c5159u7.m52846a()));
        if (!zContains) {
            mapM52148a.put("sub_event", c5159u7.m52848c());
        }
        return AbstractC5325yp.m54216a(mapM52148a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51590a(C5159u7 c5159u7, Map map, boolean z2) {
        Map mapM51588a = m51588a(c5159u7, false);
        HashMap map2 = new HashMap(c5159u7.m52849d());
        if (((Boolean) this.f58114a.m52027a(C5097sj.f59052s5)).booleanValue() || ((Boolean) this.f58114a.m52027a(C5097sj.f59012n5)).booleanValue()) {
            map2.putAll(mapM51588a);
            mapM51588a = null;
        }
        this.f58114a.m52023W().m52322e(C5055d.m52325b().m52365d(m51591b()).m52355a(m51586a()).m52360b(mapM51588a).m52363c(map2).m52356a(m51587a(c5159u7, map)).m52364c(((Boolean) this.f58114a.m52027a(C5097sj.f58742C5)).booleanValue()).m52357a(((Boolean) this.f58114a.m52027a(C5097sj.f58910a5)).booleanValue()).m52366d(z2).m52354a(AbstractC5207vi.a.m53191a(((Integer) this.f58114a.m52027a(C5097sj.f58988k5)).intValue())).m52358a());
    }

    /* JADX INFO: renamed from: b */
    private String m51591b() {
        return ((String) this.f58114a.m52027a(C5097sj.f59071v0)) + "4.0/pix";
    }

    public void maybeTrackAppOpenEvent() {
        if (this.f58115b.compareAndSet(false, true)) {
            this.f58114a.m52096z().trackEvent("landing");
        }
    }

    public String toString() {
        return "EventService{}";
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackCheckout(String str, Map<String, String> map) {
        Map<String, String> map2 = CollectionUtils.map(map);
        map2.put(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, str);
        trackEvent(AppLovinEventTypes.USER_COMPLETED_CHECKOUT, map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, String> map) {
        trackEvent(str, map, null);
    }

    public void trackEvent(String str, Map<String, String> map, final Map<String, String> map2) {
        this.f58114a.m52003I();
        if (C5030n.m52216a()) {
            this.f58114a.m52003I().m52227a("AppLovinEventService", "Tracking event: \"" + str + "\" with parameters: " + map);
        }
        final C5159u7 c5159u7 = new C5159u7(str, map);
        final boolean zContains = ALLOW_PRE_INIT_EVENT_TYPES.contains(str);
        try {
            this.f58114a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58114a, zContains, "submitTrackEventPostback", new Runnable() { // from class: com.applovin.impl.sdk.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58634b.m51590a(c5159u7, map2, zContains);
                }
            }), C5137tm.b.OTHER);
        } catch (Throwable th) {
            this.f58114a.m52003I();
            if (C5030n.m52216a()) {
                this.f58114a.m52003I().m52228a("AppLovinEventService", "Unable to track event: " + c5159u7, th);
            }
            this.f58114a.m51997D().m49517a("AppLovinEventService", "trackEvent", th);
        }
    }

    public void trackEventSynchronously(String str) {
        this.f58114a.m52003I();
        if (C5030n.m52216a()) {
            this.f58114a.m52003I().m52227a("AppLovinEventService", "Tracking event: \"" + str + "\" synchronously");
        }
        C5159u7 c5159u7 = new C5159u7(str, new HashMap());
        Map mapM51588a = m51588a(c5159u7, true);
        HashMap map = new HashMap(c5159u7.m52849d());
        if (((Boolean) this.f58114a.m52027a(C5097sj.f59052s5)).booleanValue() || ((Boolean) this.f58114a.m52027a(C5097sj.f59012n5)).booleanValue()) {
            map.putAll(mapM51588a);
            mapM51588a = null;
        }
        this.f58114a.m52023W().m52322e(C5055d.m52325b().m52365d(m51591b()).m52355a(m51586a()).m52360b(mapM51588a).m52363c(map).m52356a(m51587a(c5159u7, (Map) null)).m52364c(((Boolean) this.f58114a.m52027a(C5097sj.f58742C5)).booleanValue()).m52357a(((Boolean) this.f58114a.m52027a(C5097sj.f58910a5)).booleanValue()).m52358a());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        Map<String, String> map2 = CollectionUtils.map(map);
        try {
            map2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put(AppLovinEventParameters.IN_APP_DATA_SIGNATURE, intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        } catch (Throwable th) {
            C5030n.m52220c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
            this.f58114a.m51997D().m49517a("AppLovinEventService", "trackIAP", th);
        }
        trackEvent("iap", map2);
    }
}
