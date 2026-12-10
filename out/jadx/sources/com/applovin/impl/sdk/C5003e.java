package com.applovin.impl.sdk;

import com.applovin.impl.C4420h0;
import com.applovin.impl.sdk.p038ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p038ad.C4965c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.sdk.e */
/* JADX INFO: loaded from: classes9.dex */
public class C5003e {

    /* JADX INFO: renamed from: a */
    private final C5018j f58223a;

    /* JADX INFO: renamed from: b */
    private final C5030n f58224b;

    /* JADX INFO: renamed from: d */
    private final Map f58226d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final Map f58227e = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Object f58225c = new Object();

    C5003e(C5018j c5018j) {
        this.f58223a = c5018j;
        this.f58224b = c5018j.m52003I();
        for (C4420h0 c4420h0 : C4420h0.m48367a()) {
            this.f58226d.put(c4420h0, new C5062p());
            this.f58227e.put(c4420h0, new C5062p());
        }
    }

    /* JADX INFO: renamed from: b */
    private C5062p m51865b(C4420h0 c4420h0) {
        C5062p c5062p;
        synchronized (this.f58225c) {
            try {
                c5062p = (C5062p) this.f58227e.get(c4420h0);
                if (c5062p == null) {
                    c5062p = new C5062p();
                    this.f58227e.put(c4420h0, c5062p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5062p;
    }

    /* JADX INFO: renamed from: c */
    private C5062p m51866c(C4420h0 c4420h0) {
        synchronized (this.f58225c) {
            try {
                C5062p c5062pM51865b = m51865b(c4420h0);
                if (c5062pM51865b.m52406b() > 0) {
                    return c5062pM51865b;
                }
                return m51867d(c4420h0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private C5062p m51867d(C4420h0 c4420h0) {
        C5062p c5062p;
        synchronized (this.f58225c) {
            try {
                c5062p = (C5062p) this.f58226d.get(c4420h0);
                if (c5062p == null) {
                    c5062p = new C5062p();
                    this.f58226d.put(c4420h0, c5062p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5062p;
    }

    /* JADX INFO: renamed from: a */
    public AppLovinAdImpl m51868a(C4420h0 c4420h0) {
        AppLovinAdImpl appLovinAdImplM52404a;
        synchronized (this.f58225c) {
            appLovinAdImplM52404a = m51866c(c4420h0).m52404a();
        }
        return appLovinAdImplM52404a;
    }

    /* JADX INFO: renamed from: a */
    void m51869a(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f58225c) {
            try {
                m51867d(appLovinAdImpl.getAdZone()).m52405a(appLovinAdImpl);
                if (C5030n.m52216a()) {
                    this.f58224b.m52227a("AdPreloadManager", "Ad enqueued: " + appLovinAdImpl);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51870b(AppLovinAdImpl appLovinAdImpl) {
        synchronized (this.f58225c) {
            m51866c(appLovinAdImpl.getAdZone()).m52407b(appLovinAdImpl);
        }
    }

    /* JADX INFO: renamed from: e */
    public AppLovinAdImpl m51871e(C4420h0 c4420h0) {
        C4965c c4965c;
        synchronized (this.f58225c) {
            try {
                C5062p c5062pM51867d = m51867d(c4420h0);
                if (c5062pM51867d.m52406b() > 0) {
                    m51865b(c4420h0).m52405a(c5062pM51867d.m52404a());
                    c4965c = new C4965c(c4420h0, this.f58223a);
                } else {
                    c4965c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c4965c != null) {
            if (C5030n.m52216a()) {
                this.f58224b.m52227a("AdPreloadManager", "Retrieved ad of zone " + c4420h0 + "...");
            }
        } else if (C5030n.m52216a()) {
            this.f58224b.m52227a("AdPreloadManager", "Unable to retrieve ad of zone " + c4420h0 + "...");
        }
        return c4965c;
    }

    /* JADX INFO: renamed from: f */
    public AppLovinAdBase m51872f(C4420h0 c4420h0) {
        AppLovinAdImpl appLovinAdImplM52409d;
        synchronized (this.f58225c) {
            appLovinAdImplM52409d = m51866c(c4420h0).m52409d();
        }
        return appLovinAdImplM52409d;
    }
}
