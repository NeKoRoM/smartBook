package com.applovin.impl.sdk;

import com.applovin.impl.AbstractC5351ze;
import com.applovin.impl.C5097sj;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.applovin.impl.sdk.m */
/* JADX INFO: loaded from: classes2.dex */
public class C5027m {

    /* JADX INFO: renamed from: j */
    private static final a f58405j = new a();

    /* JADX INFO: renamed from: a */
    private final C5018j f58406a;

    /* JADX INFO: renamed from: c */
    private long f58408c;

    /* JADX INFO: renamed from: f */
    private long f58411f;

    /* JADX INFO: renamed from: g */
    private Object f58412g;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f58407b = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    private final Object f58409d = new Object();

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f58410e = new AtomicBoolean();

    /* JADX INFO: renamed from: h */
    private final Map f58413h = new HashMap();

    /* JADX INFO: renamed from: i */
    private final Object f58414i = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.m$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private long f58415a = -1;

        /* JADX INFO: renamed from: b */
        private int f58416b;

        /* JADX INFO: renamed from: a */
        static /* synthetic */ int m52209a(a aVar) {
            int i3 = aVar.f58416b;
            aVar.f58416b = i3 + 1;
            return i3;
        }

        /* JADX INFO: renamed from: a */
        public int m52211a() {
            return this.f58416b;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m52212a(Object obj) {
            return obj instanceof a;
        }

        /* JADX INFO: renamed from: b */
        public long m52213b() {
            return this.f58415a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.m52212a((Object) this) && m52213b() == aVar.m52213b() && m52211a() == aVar.m52211a();
        }

        public int hashCode() {
            long jM52213b = m52213b();
            return ((((int) (jM52213b ^ (jM52213b >>> 32))) + 59) * 59) + m52211a();
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + m52213b() + ", attemptCount=" + m52211a() + ")";
        }
    }

    C5027m(C5018j c5018j) {
        this.f58406a = c5018j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52196a(Long l2) {
        if (m52208d() && System.currentTimeMillis() - this.f58411f >= l2.longValue()) {
            this.f58406a.m52003I();
            if (C5030n.m52216a()) {
                this.f58406a.m52003I().m52227a("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.f58410e.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52197a(Long l2, Object obj) {
        if (this.f58407b.get() && System.currentTimeMillis() - this.f58408c >= l2.longValue()) {
            this.f58406a.m52003I();
            if (C5030n.m52216a()) {
                this.f58406a.m52003I().m52227a("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            m52205b(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m52199a() {
        return this.f58412g;
    }

    /* JADX INFO: renamed from: a */
    public void m52200a(final Object obj) {
        if (!AbstractC5351ze.m54463a(obj) && this.f58407b.compareAndSet(false, true)) {
            this.f58412g = obj;
            this.f58408c = System.currentTimeMillis();
            this.f58406a.m52003I();
            if (C5030n.m52216a()) {
                this.f58406a.m52003I().m52227a("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.f58408c);
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            final Long l2 = (Long) this.f58406a.m52027a(C5097sj.f58844R1);
            if (l2.longValue() >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58278b.m52197a(l2, obj);
                    }
                }, l2.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52201a(String str) {
        synchronized (this.f58414i) {
            this.f58413h.remove(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52202a(boolean z2) {
        synchronized (this.f58409d) {
            try {
                this.f58410e.set(z2);
                if (z2) {
                    this.f58411f = System.currentTimeMillis();
                    this.f58406a.m52003I();
                    if (C5030n.m52216a()) {
                        this.f58406a.m52003I().m52227a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f58411f);
                    }
                    final Long l2 = (Long) this.f58406a.m52027a(C5097sj.f58837Q1);
                    if (l2.longValue() >= 0) {
                        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.i1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f58285b.m52196a(l2);
                            }
                        }, l2.longValue());
                    }
                } else {
                    this.f58411f = 0L;
                    this.f58406a.m52003I();
                    if (C5030n.m52216a()) {
                        this.f58406a.m52003I().m52227a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public long m52203b() {
        return this.f58408c;
    }

    /* JADX INFO: renamed from: b */
    public a m52204b(String str) {
        a aVar;
        synchronized (this.f58414i) {
            aVar = (a) this.f58413h.get(str);
            if (aVar == null) {
                aVar = f58405j;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m52205b(Object obj) {
        if (!AbstractC5351ze.m54463a(obj) && this.f58407b.compareAndSet(true, false)) {
            this.f58412g = null;
            this.f58406a.m52003I();
            if (C5030n.m52216a()) {
                this.f58406a.m52003I().m52227a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m52206c(String str) {
        synchronized (this.f58414i) {
            try {
                a aVar = (a) this.f58413h.get(str);
                if (aVar == null) {
                    aVar = new a();
                    this.f58413h.put(str, aVar);
                }
                aVar.f58415a = System.currentTimeMillis();
                a.m52209a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m52207c() {
        return this.f58407b.get();
    }

    /* JADX INFO: renamed from: d */
    public boolean m52208d() {
        return this.f58410e.get();
    }
}
