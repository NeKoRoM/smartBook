package com.applovin.impl.sdk;

import com.applovin.impl.AbstractC4360fe;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.sdk.o */
/* JADX INFO: loaded from: classes.dex */
public class C5060o {

    /* JADX INFO: renamed from: a */
    private final C5030n f58558a;

    /* JADX INFO: renamed from: b */
    private final Map f58559b = new HashMap(5);

    /* JADX INFO: renamed from: c */
    private final Object f58560c = new Object();

    /* JADX INFO: renamed from: d */
    private final Map f58561d = Collections.synchronizedMap(new HashMap(5));

    /* JADX INFO: renamed from: e */
    private final Map f58562e = Collections.synchronizedMap(new HashMap(5));

    /* JADX INFO: renamed from: com.applovin.impl.sdk.o$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final String f58563a;

        /* JADX INFO: renamed from: b */
        private final String f58564b;

        /* JADX INFO: renamed from: c */
        private final String f58565c;

        /* JADX INFO: renamed from: d */
        private String f58566d;

        /* JADX INFO: renamed from: e */
        private String f58567e;

        public a(String str, String str2, String str3) {
            this.f58563a = str;
            this.f58564b = str2;
            this.f58565c = str3;
        }

        /* JADX INFO: renamed from: a */
        public String m52398a() {
            return this.f58564b;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m52399a(Object obj) {
            return obj instanceof a;
        }

        /* JADX INFO: renamed from: b */
        public String m52400b() {
            return this.f58563a;
        }

        /* JADX INFO: renamed from: c */
        public String m52401c() {
            return this.f58565c;
        }

        /* JADX INFO: renamed from: d */
        public String m52402d() {
            return this.f58566d;
        }

        /* JADX INFO: renamed from: e */
        public String m52403e() {
            return this.f58567e;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.m52399a(this)) {
                return false;
            }
            String strM52400b = m52400b();
            String strM52400b2 = aVar.m52400b();
            if (strM52400b != null ? !strM52400b.equals(strM52400b2) : strM52400b2 != null) {
                return false;
            }
            String strM52398a = m52398a();
            String strM52398a2 = aVar.m52398a();
            if (strM52398a != null ? !strM52398a.equals(strM52398a2) : strM52398a2 != null) {
                return false;
            }
            String strM52401c = m52401c();
            String strM52401c2 = aVar.m52401c();
            if (strM52401c != null ? !strM52401c.equals(strM52401c2) : strM52401c2 != null) {
                return false;
            }
            String strM52402d = m52402d();
            String strM52402d2 = aVar.m52402d();
            if (strM52402d != null ? !strM52402d.equals(strM52402d2) : strM52402d2 != null) {
                return false;
            }
            String strM52403e = m52403e();
            String strM52403e2 = aVar.m52403e();
            return strM52403e != null ? strM52403e.equals(strM52403e2) : strM52403e2 == null;
        }

        public int hashCode() {
            String strM52400b = m52400b();
            int iHashCode = strM52400b == null ? 43 : strM52400b.hashCode();
            String strM52398a = m52398a();
            int iHashCode2 = ((iHashCode + 59) * 59) + (strM52398a == null ? 43 : strM52398a.hashCode());
            String strM52401c = m52401c();
            int iHashCode3 = (iHashCode2 * 59) + (strM52401c == null ? 43 : strM52401c.hashCode());
            String strM52402d = m52402d();
            int iHashCode4 = (iHashCode3 * 59) + (strM52402d == null ? 43 : strM52402d.hashCode());
            String strM52403e = m52403e();
            return (iHashCode4 * 59) + (strM52403e != null ? strM52403e.hashCode() : 43);
        }

        public String toString() {
            return "MediationWaterfallWinnerTracker.WinningAd(bCode=" + m52400b() + ", adapterName=" + m52398a() + ", networkName=" + m52401c() + ", secondWinnerAdapterName=" + m52402d() + ", secondWinnerNetworkName=" + m52403e() + ")";
        }
    }

    C5060o(C5018j c5018j) {
        this.f58558a = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    public String m52389a(String str) {
        return (String) this.f58562e.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m52390a(AbstractC4360fe abstractC4360fe) {
        synchronized (this.f58560c) {
            try {
                String adUnitId = abstractC4360fe.getAdUnitId();
                a aVar = (a) this.f58559b.get(adUnitId);
                if (aVar == null) {
                    if (C5030n.m52216a()) {
                        this.f58558a.m52227a("MediationWaterfallWinnerTracker", "No previous winner to clear.");
                    }
                    return;
                }
                if (abstractC4360fe.m47967B().equals(aVar.m52400b())) {
                    if (C5030n.m52216a()) {
                        this.f58558a.m52227a("MediationWaterfallWinnerTracker", "Clearing previous winning ad: " + aVar);
                    }
                    this.f58559b.remove(adUnitId);
                } else if (C5030n.m52216a()) {
                    this.f58558a.m52227a("MediationWaterfallWinnerTracker", "Previous winner not cleared for ad: " + abstractC4360fe + " , since it could have already been updated with a new ad: " + aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m52391a(AbstractC4360fe abstractC4360fe, AbstractC4360fe abstractC4360fe2) {
        synchronized (this.f58560c) {
            try {
                if (C5030n.m52216a()) {
                    this.f58558a.m52227a("MediationWaterfallWinnerTracker", "Tracking winning ad: " + abstractC4360fe);
                }
                a aVar = new a(abstractC4360fe.m47967B(), abstractC4360fe.m50515c(), abstractC4360fe.getNetworkName());
                if (abstractC4360fe2 != null) {
                    aVar.f58566d = abstractC4360fe2.m50515c();
                    aVar.f58567e = abstractC4360fe2.getNetworkName();
                }
                this.f58559b.put(abstractC4360fe.getAdUnitId(), aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f58562e.put(abstractC4360fe.getAdUnitId(), abstractC4360fe.m47982R());
    }

    /* JADX INFO: renamed from: b */
    public String m52392b(String str) {
        return (String) this.f58561d.get(str);
    }

    /* JADX INFO: renamed from: b */
    public void m52393b(AbstractC4360fe abstractC4360fe) {
        this.f58561d.put(abstractC4360fe.getAdUnitId(), abstractC4360fe.m47982R());
    }

    /* JADX INFO: renamed from: c */
    public a m52394c(String str) {
        a aVar;
        synchronized (this.f58560c) {
            aVar = (a) this.f58559b.get(str);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public void m52395c(AbstractC4360fe abstractC4360fe) {
        m52391a(abstractC4360fe, null);
    }
}
