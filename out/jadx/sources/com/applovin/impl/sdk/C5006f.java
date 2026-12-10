package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.C4407go;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.sdk.f */
/* JADX INFO: loaded from: classes11.dex */
public class C5006f implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a */
    private C4407go f58230a;

    /* JADX INFO: renamed from: b */
    private final Object f58231b = new Object();

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f58232c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    private boolean f58233d;

    /* JADX INFO: renamed from: f */
    private final C5018j f58234f;

    /* JADX INFO: renamed from: g */
    private final WeakReference f58235g;

    /* JADX INFO: renamed from: h */
    private long f58236h;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.f$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        void onAdRefresh();
    }

    public C5006f(C5018j c5018j, a aVar) {
        this.f58235g = new WeakReference(aVar);
        this.f58234f = c5018j;
    }

    /* JADX INFO: renamed from: e */
    private void m51874e() {
        if (((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59597T6)).booleanValue()) {
            m51877k();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m51875f() {
        if (((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59597T6)).booleanValue()) {
            synchronized (this.f58231b) {
                try {
                    if (this.f58233d) {
                        this.f58234f.m52003I();
                        if (C5030n.m52216a()) {
                            this.f58234f.m52003I().m52227a("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                    } else if (this.f58234f.m52055e0().isApplicationPaused()) {
                        this.f58234f.m52003I();
                        if (C5030n.m52216a()) {
                            this.f58234f.m52003I().m52227a("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");
                        }
                    } else {
                        C4407go c4407go = this.f58230a;
                        if (c4407go != null) {
                            c4407go.m48328e();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m51876i() {
        m51878l();
        a aVar = (a) this.f58235g.get();
        if (aVar != null) {
            aVar.onAdRefresh();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m51877k() {
        synchronized (this.f58231b) {
            try {
                C4407go c4407go = this.f58230a;
                if (c4407go != null) {
                    c4407go.m48327d();
                } else {
                    this.f58234f.m52003I();
                    if (C5030n.m52216a()) {
                        this.f58234f.m52003I().m52227a("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                    }
                    this.f58232c.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m51878l() {
        synchronized (this.f58231b) {
            try {
                this.f58230a = null;
                if (!((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59598U6)).booleanValue()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m51879n() {
        synchronized (this.f58231b) {
            try {
                C4407go c4407go = this.f58230a;
                if (c4407go != null) {
                    c4407go.m48328e();
                } else {
                    this.f58232c.set(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51880a() {
        synchronized (this.f58231b) {
            try {
                C4407go c4407go = this.f58230a;
                if (c4407go != null) {
                    c4407go.m48325a();
                    m51878l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51881a(long j3) {
        synchronized (this.f58231b) {
            try {
                m51880a();
                this.f58236h = j3;
                this.f58230a = C4407go.m48314a(j3, this.f58234f, new Runnable() { // from class: com.applovin.impl.sdk.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58277b.m51876i();
                    }
                });
                if (!((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59598U6)).booleanValue()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));
                }
                if (((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59597T6)).booleanValue() && (this.f58234f.m51995B().m52207c() || this.f58234f.m52055e0().isApplicationPaused())) {
                    this.f58230a.m48327d();
                }
                if (this.f58232c.compareAndSet(true, false) && ((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59599V6)).booleanValue()) {
                    this.f58234f.m52003I();
                    if (C5030n.m52216a()) {
                        this.f58234f.m52003I().m52227a("AdRefreshManager", "Pausing refresh for a previous request.");
                    }
                    this.f58230a.m48327d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public long m51882b() {
        long jM48326c;
        synchronized (this.f58231b) {
            try {
                C4407go c4407go = this.f58230a;
                jM48326c = c4407go != null ? c4407go.m48326c() : -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jM48326c;
    }

    /* JADX INFO: renamed from: c */
    public void m51883c() {
        if (((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59596S6)).booleanValue()) {
            m51877k();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m51884d() {
        boolean z2;
        a aVar;
        if (((Boolean) this.f58234f.m52027a(AbstractC5166ue.f59596S6)).booleanValue()) {
            synchronized (this.f58231b) {
                try {
                    if (this.f58233d) {
                        this.f58234f.m52003I();
                        if (C5030n.m52216a()) {
                            this.f58234f.m52003I().m52227a("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                        return;
                    }
                    if (this.f58234f.m51995B().m52207c()) {
                        this.f58234f.m52003I();
                        if (C5030n.m52216a()) {
                            this.f58234f.m52003I().m52227a("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");
                        }
                        return;
                    }
                    if (this.f58230a != null) {
                        long jM51882b = this.f58236h - m51882b();
                        long jLongValue = ((Long) this.f58234f.m52027a(AbstractC5166ue.f59595R6)).longValue();
                        if (jLongValue < 0 || jM51882b <= jLongValue) {
                            this.f58230a.m48328e();
                            z2 = false;
                        } else {
                            m51880a();
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                    if (!z2 || (aVar = (a) this.f58235g.get()) == null) {
                        return;
                    }
                    aVar.onAdRefresh();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m51885g() {
        return this.f58233d;
    }

    /* JADX INFO: renamed from: h */
    public boolean m51886h() {
        boolean z2;
        synchronized (this.f58231b) {
            z2 = this.f58230a != null;
        }
        return z2;
    }

    /* JADX INFO: renamed from: j */
    public void m51887j() {
        synchronized (this.f58231b) {
            m51877k();
            this.f58233d = true;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m51888m() {
        synchronized (this.f58231b) {
            m51879n();
            this.f58233d = false;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            m51883c();
            return;
        }
        if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m51884d();
        } else if ("com.applovin.fullscreen_ad_displayed".equals(action)) {
            m51874e();
        } else if ("com.applovin.fullscreen_ad_hidden".equals(action)) {
            m51875f();
        }
    }
}
