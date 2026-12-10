package com.p346my.tracker.obfuscated;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import com.p346my.tracker.MyTracker;
import com.p346my.tracker.ads.AdEvent;
import com.p346my.tracker.miniapps.MiniAppEvent;
import com.p346my.tracker.plugins.MyTrackerPluginConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.h0 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18187h0 {

    /* JADX INFO: renamed from: a */
    final AtomicBoolean f129858a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    final C18153a1 f129859b;

    /* JADX INFO: renamed from: c */
    final Application f129860c;

    /* JADX INFO: renamed from: d */
    final C18226p f129861d;

    /* JADX INFO: renamed from: e */
    final C18151a f129862e;

    /* JADX INFO: renamed from: f */
    final C18186h f129863f;

    /* JADX INFO: renamed from: g */
    final C18206l f129864g;

    /* JADX INFO: renamed from: h */
    final C18257v0 f129865h;

    /* JADX INFO: renamed from: i */
    final C18262w0 f129866i;

    /* JADX INFO: renamed from: j */
    C18227p0 f129867j;

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.h0$a */
    /* JADX INFO: loaded from: classes6.dex */
    final class a implements C18226p.b {
        a() {
        }

        @Override // com.p346my.tracker.obfuscated.C18226p.b
        /* JADX INFO: renamed from: a */
        public void mo118605a() {
            C18187h0.this.f129862e.m118437e();
        }

        @Override // com.p346my.tracker.obfuscated.C18226p.b
        /* JADX INFO: renamed from: a */
        public void mo118606a(String str) {
            C18187h0.this.f129863f.m118585b(str);
        }
    }

    C18187h0(C18153a1 c18153a1, Application application) {
        this.f129859b = c18153a1;
        this.f129860c = application;
        C18276z0.m119120c("MyTracker created, version: 3.1.2");
        C18226p c18226pM118752a = C18226p.m118752a(c18153a1, new a(), application);
        this.f129861d = c18226pM118752a;
        C18262w0 c18262w0M119090a = C18262w0.m119090a(c18226pM118752a, c18153a1.m118445a(), application);
        this.f129866i = c18262w0M119090a;
        this.f129862e = C18151a.m118423a(c18226pM118752a, c18153a1, c18262w0M119090a, application);
        this.f129863f = C18186h.m118579a(c18153a1, application);
        this.f129864g = C18206l.m118714a(c18226pM118752a);
        this.f129865h = C18257v0.m119069a(c18226pM118752a, application);
    }

    /* JADX INFO: renamed from: a */
    public static C18187h0 m118586a(String str, C18153a1 c18153a1, Application application) {
        c18153a1.m118456b(str);
        return new C18187h0(c18153a1, application);
    }

    /* JADX INFO: renamed from: a */
    public String m118587a(Intent intent) {
        return this.f129864g.m118715a(intent);
    }

    /* JADX INFO: renamed from: a */
    public void m118588a() {
        m118593a((MyTracker.FlushListener) null);
    }

    /* JADX INFO: renamed from: a */
    public void m118589a(int i3, Intent intent) {
        if (m118604b()) {
            return;
        }
        if (this.f129859b.m118477n()) {
            this.f129865h.m119075b(i3, intent);
        } else {
            C18276z0.m119114a("MyTracker: autotrackingPurchase is disabled, you should enable it before using onActivityResult(*) method");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118590a(int i3, List<Object> list) {
        if (m118604b()) {
            return;
        }
        if (this.f129859b.m118477n()) {
            this.f129865h.m119072a(i3, list);
        } else {
            C18276z0.m119114a("MyTracker: autotrackingPurchase is disabled, you should enable it before using onPurchasesUpdated(*) method");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118591a(int i3, Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118819a(i3, map);
    }

    /* JADX INFO: renamed from: a */
    public void m118592a(Activity activity) {
        if (m118604b()) {
            return;
        }
        this.f129862e.m118436d(activity);
    }

    /* JADX INFO: renamed from: a */
    public void m118593a(MyTracker.FlushListener flushListener) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118822a(flushListener);
    }

    /* JADX INFO: renamed from: a */
    public void m118594a(AdEvent adEvent) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118823a(adEvent);
    }

    /* JADX INFO: renamed from: a */
    public void m118595a(MiniAppEvent miniAppEvent) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118824a(miniAppEvent);
    }

    /* JADX INFO: renamed from: a */
    public void m118596a(Object obj, String str, String str2, String str3, Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        if (this.f129859b.m118477n()) {
            C18276z0.m119114a("MyTracker: autotrackingPurchase is enabled, you mustn't use trackAppGalleryPurchase(*) method");
        } else {
            this.f129865h.m119073a(obj, str, str2, str3, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118597a(String str, String str2, Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118831a(str, str2, map);
    }

    /* JADX INFO: renamed from: a */
    public void m118598a(String str, Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118832a(str, map);
    }

    /* JADX INFO: renamed from: a */
    public void m118599a(List<MyTrackerPluginConfig> list) {
        if (!this.f129858a.compareAndSet(false, true)) {
            C18276z0.m119114a("MyTracker: tracker has already been initialized");
            return;
        }
        C18276z0.m119120c("MyTracker is initialized with id: " + this.f129859b.m118470g());
        C18182g0.m118576c(this.f129860c);
        this.f129861d.m118844c();
        C18162c0.m118532a(this.f129859b, this.f129861d, this.f129866i, this.f129860c);
        C18261w.m119076a(this.f129861d, this.f129863f, this.f129860c);
        C18157b0.m118515a(this.f129861d, this.f129863f, this.f129860c);
        this.f129862e.m118432a();
        this.f129865h.m119070a();
        if (list.isEmpty()) {
            return;
        }
        C18227p0 c18227p0M118852a = C18227p0.m118852a(this.f129861d, this.f129860c);
        this.f129867j = c18227p0M118852a;
        c18227p0M118852a.m118855a(list);
    }

    /* JADX INFO: renamed from: a */
    public void m118600a(Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118847c(map);
    }

    /* JADX INFO: renamed from: a */
    public void m118601a(JSONObject jSONObject, JSONObject jSONObject2, String str, Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        if (this.f129859b.m118477n()) {
            C18276z0.m119114a("MyTracker: autotrackingPurchase is enabled, you mustn't use trackPurchase(*) method");
        } else {
            this.f129865h.m119074a(jSONObject, jSONObject2, str, map);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118602b(String str, String str2, Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118843b(str, str2, map);
    }

    /* JADX INFO: renamed from: b */
    public void m118603b(Map<String, String> map) {
        if (m118604b()) {
            return;
        }
        this.f129861d.m118849d(map);
    }

    /* JADX INFO: renamed from: b */
    boolean m118604b() {
        boolean z2 = this.f129858a.get();
        boolean z3 = !z2;
        if (!z2) {
            C18276z0.m119118b("MyTracker error: tracker hasn't been initialized");
        }
        return z3;
    }
}
