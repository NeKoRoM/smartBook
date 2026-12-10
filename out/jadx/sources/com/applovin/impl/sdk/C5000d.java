package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import com.applovin.impl.AbstractC4822p6;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4420h0;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5171uj;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.d */
/* JADX INFO: loaded from: classes12.dex */
public class C5000d implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a */
    private final C5018j f58214a;

    /* JADX INFO: renamed from: b */
    private final C4997c f58215b;

    /* JADX INFO: renamed from: c */
    private final List f58216c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: com.applovin.impl.sdk.d$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo51864a(AbstractC4963b abstractC4963b);
    }

    public C5000d(C5018j c5018j) {
        this.f58214a = c5018j;
        this.f58215b = new C4997c(c5018j);
    }

    /* JADX INFO: renamed from: a */
    private C4997c.a m51842a(AppLovinAdType appLovinAdType) {
        C4997c.a aVar;
        synchronized (this.f58216c) {
            try {
                Iterator it = this.f58216c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        aVar = null;
                        break;
                    }
                    aVar = (C4997c.a) it.next();
                    if (aVar.m51837e().equals(appLovinAdType) && !m51848a(aVar)) {
                        break;
                    }
                }
                this.f58216c.remove(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m51843a() {
        synchronized (this.f58216c) {
            this.f58215b.m51827a(new ArrayList(this.f58216c));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51844a(a aVar, AbstractC4963b abstractC4963b, C4997c.a aVar2) {
        if (aVar == null) {
            return;
        }
        this.f58214a.m52003I();
        if (C5030n.m52216a()) {
            this.f58214a.m52003I().m52227a("AdPersistenceManager", "Loading persisted ad");
        }
        aVar.mo51864a(abstractC4963b);
        this.f58215b.m51829b(aVar2);
        this.f58214a.m51997D().m49505a(C4540ka.f55780t, abstractC4963b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m51845a(a aVar, C4997c.a aVar2, C4420h0 c4420h0, AbstractC4963b abstractC4963b, String str) {
        if (abstractC4963b == null || StringUtils.isValidString(str)) {
            m51846a(aVar, aVar2, c4420h0, str);
        } else {
            m51844a(aVar, abstractC4963b, aVar2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51846a(a aVar, C4997c.a aVar2, C4420h0 c4420h0, String str) {
        if (aVar == null) {
            return;
        }
        this.f58214a.m52003I();
        if (C5030n.m52216a()) {
            this.f58214a.m52003I().m52227a("AdPersistenceManager", str);
        }
        aVar.mo51864a(null);
        this.f58215b.m51829b(aVar2);
        this.f58214a.m51997D().m49504a(C4540ka.f55781u, c4420h0, new AppLovinError(-1, str));
    }

    /* JADX INFO: renamed from: a */
    private boolean m51848a(C4997c.a aVar) {
        return SystemClock.elapsedRealtime() + ((Long) this.f58214a.m52027a(C5097sj.f58913b1)).longValue() >= aVar.m51834b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m51849b(C4997c.a aVar) {
        if (aVar == null) {
            this.f58214a.m52003I();
            if (C5030n.m52216a()) {
                this.f58214a.m52003I().m52227a("AdPersistenceManager", "Ad failed to persist");
                return;
            }
            return;
        }
        this.f58216c.add(aVar);
        if (((Boolean) this.f58214a.m52027a(C5097sj.f58899Z0)).booleanValue()) {
            m51858h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m51851c() {
        m51856e();
        m51843a();
    }

    /* JADX INFO: renamed from: c */
    private void m51852c(C4997c.a aVar) {
        if (aVar != null && this.f58216c.remove(aVar)) {
            this.f58215b.m51829b(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m51854d() {
        this.f58214a.m52064h0().m53208b(C5171uj.f59634C);
        this.f58215b.m51825a();
    }

    /* JADX INFO: renamed from: e */
    private void m51856e() {
        String str = (String) this.f58214a.m52064h0().m53202a(C5171uj.f59634C);
        if (str == null) {
            return;
        }
        JSONArray jsonArray = JsonUtils.toJsonArray(str, new JSONArray());
        for (int length = jsonArray.length() - 1; length >= 0; length--) {
            C4997c.a aVarM51832a = C4997c.a.m51832a(JsonUtils.getJSONObject(jsonArray, length, new JSONObject()), this.f58214a);
            if (aVarM51832a != null) {
                if (m51848a(aVarM51832a)) {
                    long jM51834b = aVarM51832a.m51834b() - SystemClock.elapsedRealtime();
                    this.f58214a.m51997D().m49512a(C4540ka.f55782v, CollectionUtils.map("details", "ttl = " + jM51834b + "ms"));
                } else {
                    this.f58216c.add(0, aVarM51832a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m51857f() {
        this.f58214a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58214a, "loadPersistedAdFilesQueueAndCleanupAsync", new Runnable() { // from class: com.applovin.impl.sdk.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58228b.m51851c();
            }
        }), C5137tm.b.OTHER);
    }

    /* JADX INFO: renamed from: h */
    private void m51858h() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f58216c) {
            try {
                Iterator it = this.f58216c.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C4997c.a) it.next()).mo46259a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f58214a.m52064h0().m53209b(C5171uj.f59634C, new JSONArray((Collection) arrayList).toString());
    }

    /* JADX INFO: renamed from: a */
    public void m51859a(final C4420h0 c4420h0, final a aVar) {
        if (aVar == null) {
            this.f58214a.m52003I();
            if (C5030n.m52216a()) {
                this.f58214a.m52003I().m52230b("AdPersistenceManager", "Persisted ad could not be retrieved: listener is null");
            }
            AbstractC4822p6.m50636a("Persisted ad could not be retrieved: listener is null", new Object[0]);
            return;
        }
        if (c4420h0 == null) {
            m51846a(aVar, null, null, "Persisted ad could not be retrieved: adZone is null");
            return;
        }
        this.f58214a.m51997D().m49504a(C4540ka.f55779s, c4420h0, (AppLovinError) null);
        final C4997c.a aVarM51842a = m51842a(c4420h0.m48380g());
        this.f58215b.m51826a(aVarM51842a, new C4997c.c() { // from class: com.applovin.impl.sdk.d0
            @Override // com.applovin.impl.sdk.C4997c.c
            /* JADX INFO: renamed from: a */
            public final void mo51840a(AbstractC4963b abstractC4963b, String str) {
                this.f58217a.m51845a(aVar, aVarM51842a, c4420h0, abstractC4963b, str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m51860a(AbstractC4963b abstractC4963b) {
        if (abstractC4963b == null) {
            return;
        }
        m51852c(C4997c.a.m51830a(abstractC4963b));
    }

    /* JADX INFO: renamed from: b */
    public void m51861b() {
        m51857f();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
    }

    /* JADX INFO: renamed from: b */
    public void m51862b(AbstractC4963b abstractC4963b) {
        if (abstractC4963b == null) {
            return;
        }
        this.f58214a.m51997D().m49505a(C4540ka.f55776p, abstractC4963b);
        this.f58215b.m51828b(abstractC4963b, new C4997c.b() { // from class: com.applovin.impl.sdk.g0
            @Override // com.applovin.impl.sdk.C4997c.b
            /* JADX INFO: renamed from: a */
            public final void mo51839a(C4997c.a aVar) {
                this.f58265a.m51849b(aVar);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m51863g() {
        this.f58214a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58214a, "resetManagerState", new Runnable() { // from class: com.applovin.impl.sdk.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58237b.m51854d();
            }
        }), C5137tm.b.OTHER);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        m51858h();
    }
}
