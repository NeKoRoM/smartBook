package com.applovin.impl.sdk.network;

import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.network.b */
/* JADX INFO: loaded from: classes12.dex */
public class C5053b implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a */
    private final C5018j f58508a;

    /* JADX INFO: renamed from: b */
    private final C5030n f58509b;

    /* JADX INFO: renamed from: c */
    private final int f58510c;

    /* JADX INFO: renamed from: d */
    private final C5054c f58511d;

    /* JADX INFO: renamed from: f */
    private final Object f58512f = new Object();

    /* JADX INFO: renamed from: g */
    private final List f58513g;

    /* JADX INFO: renamed from: h */
    private final Set f58514h;

    /* JADX INFO: renamed from: i */
    private final List f58515i;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.b$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements AppLovinPostbackListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5055d f58516a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AppLovinPostbackListener f58517b;

        a(C5055d c5055d, AppLovinPostbackListener appLovinPostbackListener) {
            this.f58516a = c5055d;
            this.f58517b = appLovinPostbackListener;
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String str, int i3) {
            C5030n unused = C5053b.this.f58509b;
            if (C5030n.m52216a()) {
                C5053b.this.f58509b.m52231d("PersistentPostbackManager", "Failed to submit postback: " + this.f58516a + " with error code: " + i3 + "; will retry later...");
            }
            C5053b.this.m52312d(this.f58516a);
            AbstractC4358fc.m47865a(this.f58517b, str, i3);
            if (this.f58516a.m52327c() == 1) {
                C5053b.this.f58508a.m51997D().m49514a("dispatchPostback", str, i3);
            }
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String str) {
            C5053b.this.m52301a(this.f58516a);
            C5030n unused = C5053b.this.f58509b;
            if (C5030n.m52216a()) {
                C5053b.this.f58509b.m52227a("PersistentPostbackManager", "Successfully submit postback: " + this.f58516a);
            }
            C5053b.this.m52309c();
            AbstractC4358fc.m47864a(this.f58517b, str);
        }
    }

    public C5053b(C5018j c5018j) {
        ArrayList arrayList = new ArrayList();
        this.f58513g = arrayList;
        this.f58514h = new HashSet();
        this.f58515i = new ArrayList();
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f58508a = c5018j;
        this.f58509b = c5018j.m52003I();
        int iIntValue = ((Integer) c5018j.m52027a(C5097sj.f58810M2)).intValue();
        this.f58510c = iIntValue;
        if (!((Boolean) c5018j.m52027a(C5097sj.f58831P2)).booleanValue()) {
            this.f58511d = null;
            return;
        }
        C5054c c5054c = new C5054c(this, c5018j);
        this.f58511d = c5054c;
        if (AbstractC5325yp.m54235a(C5097sj.f58850S0, c5018j) && AbstractC5325yp.m54279h()) {
            m52303a(new Runnable() { // from class: com.applovin.impl.sdk.network.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58557b.m52315f();
                }
            }, true, true);
        } else {
            arrayList.addAll(c5054c.m52324a(iIntValue));
        }
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m52301a(C5055d c5055d) {
        synchronized (this.f58512f) {
            this.f58514h.remove(c5055d);
            this.f58513g.remove(c5055d);
        }
        if (C5030n.m52216a()) {
            this.f58509b.m52227a("PersistentPostbackManager", "Dequeued postback: " + c5055d);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52302a(C5055d c5055d, AppLovinPostbackListener appLovinPostbackListener) {
        if (C5030n.m52216a()) {
            this.f58509b.m52227a("PersistentPostbackManager", "Preparing to submit postback: " + c5055d);
        }
        if (this.f58508a.m52090v0() && !c5055d.m52337m()) {
            if (C5030n.m52216a()) {
                this.f58509b.m52227a("PersistentPostbackManager", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(c5055d.m52335k())) {
            if (C5030n.m52216a()) {
                this.f58509b.m52230b("PersistentPostbackManager", "Skipping empty postback dispatch...");
                return;
            }
            return;
        }
        synchronized (this.f58512f) {
            try {
                if (this.f58514h.contains(c5055d)) {
                    if (C5030n.m52216a()) {
                        this.f58509b.m52227a("PersistentPostbackManager", "Skipping in progress postback: " + c5055d.m52335k());
                    }
                    return;
                }
                c5055d.m52336l();
                Integer num = (Integer) this.f58508a.m52027a(C5097sj.f58803L2);
                if (c5055d.m52327c() > num.intValue()) {
                    if (C5030n.m52216a()) {
                        this.f58509b.m52234k("PersistentPostbackManager", "Exceeded maximum persisted attempt count of " + num + ". Dequeuing postback: " + c5055d);
                    }
                    m52301a(c5055d);
                    return;
                }
                synchronized (this.f58512f) {
                    this.f58514h.add(c5055d);
                }
                C5056e c5056eM52376b = C5056e.m52367b(this.f58508a).mo52290b(c5055d.m52335k()).mo52284a(c5055d.m52328d()).mo52291b(c5055d.m52333i()).mo52294c(c5055d.m52332h()).mo52285a(c5055d.m52331g()).mo52286a(c5055d.m52334j() != null ? new JSONObject(c5055d.m52334j()) : null).mo52292b(c5055d.m52339o()).mo52287a(c5055d.m52338n()).mo52282a(c5055d.m52330f()).m52387h(c5055d.m52340p()).m52382e(c5055d.m52329e()).mo52288a();
                if (C5030n.m52216a()) {
                    this.f58509b.m52227a("PersistentPostbackManager", "Submitting postback: " + c5055d);
                }
                this.f58508a.m52024X().dispatchPostbackRequest(c5056eM52376b, new a(c5055d, appLovinPostbackListener));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m52303a(Runnable runnable, boolean z2, boolean z3) {
        if (!z2) {
            runnable.run();
        } else {
            this.f58508a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58508a, z3, "runPostbackTask", runnable), C5137tm.b.OTHER);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m52306b(C5055d c5055d) {
        m52302a(c5055d, (AppLovinPostbackListener) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m52307b(C5055d c5055d, AppLovinPostbackListener appLovinPostbackListener) {
        synchronized (this.f58512f) {
            m52310c(c5055d);
            m52302a(c5055d, appLovinPostbackListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m52309c() {
        synchronized (this.f58512f) {
            try {
                Iterator it = this.f58515i.iterator();
                while (it.hasNext()) {
                    m52306b((C5055d) it.next());
                }
                this.f58515i.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m52310c(C5055d c5055d) {
        synchronized (this.f58512f) {
            while (this.f58513g.size() > this.f58510c) {
                try {
                    this.f58513g.remove(0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f58513g.add(c5055d);
        }
        if (C5030n.m52216a()) {
            this.f58509b.m52227a("PersistentPostbackManager", "Enqueued postback: " + c5055d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m52312d(C5055d c5055d) {
        synchronized (this.f58512f) {
            this.f58514h.remove(c5055d);
            this.f58515i.add(c5055d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m52313e() {
        synchronized (this.f58512f) {
            try {
                Iterator it = new ArrayList(this.f58513g).iterator();
                while (it.hasNext()) {
                    m52306b((C5055d) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m52315f() {
        synchronized (this.f58512f) {
            this.f58513g.addAll(0, this.f58511d.m52324a(this.f58510c));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52317a() {
        synchronized (this.f58512f) {
            this.f58513g.clear();
            this.f58515i.clear();
        }
        this.f58508a.m52066i0().m52699a((AbstractRunnableC5321yl) this.f58511d, C5137tm.b.OTHER);
    }

    /* JADX INFO: renamed from: a */
    public void m52318a(C5055d c5055d, boolean z2) {
        m52319a(c5055d, z2, (AppLovinPostbackListener) null);
    }

    /* JADX INFO: renamed from: a */
    public void m52319a(final C5055d c5055d, boolean z2, final AppLovinPostbackListener appLovinPostbackListener) {
        if (TextUtils.isEmpty(c5055d.m52335k())) {
            if (C5030n.m52216a()) {
                this.f58509b.m52230b("PersistentPostbackManager", "Requested a postback dispatch for empty URL; nothing to do...");
            }
        } else {
            if (z2) {
                c5055d.m52326a();
            }
            m52303a(new Runnable() { // from class: com.applovin.impl.sdk.network.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58553b.m52307b(c5055d, appLovinPostbackListener);
                }
            }, AbstractC5325yp.m54279h(), c5055d.m52337m());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m52320b() {
        m52303a(new Runnable() { // from class: com.applovin.impl.sdk.network.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f58556b.m52313e();
            }
        }, true, false);
    }

    /* JADX INFO: renamed from: d */
    protected List m52321d() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f58512f) {
            try {
                if (((Boolean) this.f58508a.m52027a(C5097sj.f58824O2)).booleanValue()) {
                    arrayList.ensureCapacity(this.f58515i.size());
                    arrayList.addAll(this.f58515i);
                } else {
                    arrayList.ensureCapacity(this.f58513g.size());
                    arrayList.addAll(this.f58513g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public void m52322e(C5055d c5055d) {
        m52318a(c5055d, true);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        this.f58508a.m52066i0().m52699a((AbstractRunnableC5321yl) this.f58511d, C5137tm.b.OTHER);
    }
}
