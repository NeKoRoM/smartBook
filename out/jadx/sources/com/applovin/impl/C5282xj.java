package com.applovin.impl;

import android.os.SystemClock;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.mediation.MaxAdFormat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.xj */
/* JADX INFO: loaded from: classes8.dex */
public class C5282xj {

    /* JADX INFO: renamed from: a */
    private final C5018j f60445a;

    /* JADX INFO: renamed from: b */
    private final Map f60446b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Object f60447c = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.xj$a */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f60448a;

        static {
            int[] iArr = new int[b.values().length];
            f60448a = iArr;
            try {
                iArr[b.AD_FORMAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60448a[b.AD_UNIT_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60448a[b.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.xj$b */
    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        AD_FORMAT,
        AD_UNIT_ID,
        ALL
    }

    /* JADX INFO: renamed from: com.applovin.impl.xj$c */
    /* JADX INFO: loaded from: classes13.dex */
    private static class c {

        /* JADX INFO: renamed from: a */
        private final C5319yj f60453a;

        /* JADX INFO: renamed from: b */
        private final long f60454b;

        /* JADX INFO: renamed from: c */
        private final long f60455c;

        private c(C5319yj c5319yj, long j3) {
            this.f60453a = c5319yj;
            this.f60454b = j3;
            this.f60455c = SystemClock.elapsedRealtime();
        }

        /* synthetic */ c(C5319yj c5319yj, long j3, a aVar) {
            this(c5319yj, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public boolean m53860d() {
            return SystemClock.elapsedRealtime() - this.f60455c > this.f60454b;
        }

        /* JADX INFO: renamed from: a */
        public long m53861a() {
            return this.f60455c;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m53862a(Object obj) {
            return obj instanceof c;
        }

        /* JADX INFO: renamed from: b */
        public long m53863b() {
            return this.f60454b;
        }

        /* JADX INFO: renamed from: c */
        public C5319yj m53864c() {
            return this.f60453a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!cVar.m53862a((Object) this) || m53863b() != cVar.m53863b() || m53861a() != cVar.m53861a()) {
                return false;
            }
            C5319yj c5319yjM53864c = m53864c();
            C5319yj c5319yjM53864c2 = cVar.m53864c();
            return c5319yjM53864c != null ? c5319yjM53864c.equals(c5319yjM53864c2) : c5319yjM53864c2 == null;
        }

        public int hashCode() {
            long jM53863b = m53863b();
            long jM53861a = m53861a();
            int i3 = ((((int) (jM53863b ^ (jM53863b >>> 32))) + 59) * 59) + ((int) ((jM53861a >>> 32) ^ jM53861a));
            C5319yj c5319yjM53864c = m53864c();
            return (i3 * 59) + (c5319yjM53864c == null ? 43 : c5319yjM53864c.hashCode());
        }

        public String toString() {
            return "SignalCacheManager.SignalWrapper(signal=" + m53864c() + ", expirationTimeMillis=" + m53863b() + ", cacheTimestampMillis=" + m53861a() + ")";
        }
    }

    public C5282xj(C5018j c5018j) {
        this.f60445a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    private String m53854a(C5356zj c5356zj, String str, MaxAdFormat maxAdFormat) {
        String strM50515c = c5356zj.m50515c();
        int i3 = a.f60448a[c5356zj.m54488t().ordinal()];
        if (i3 == 1) {
            return strM50515c + "_" + maxAdFormat.getLabel();
        }
        if (i3 != 2) {
            return strM50515c;
        }
        return strM50515c + "_" + str;
    }

    /* JADX INFO: renamed from: a */
    public void m53855a(C5319yj c5319yj, C5356zj c5356zj, String str, MaxAdFormat maxAdFormat) {
        if (c5319yj == null) {
            return;
        }
        long jM54489u = c5356zj.m54489u();
        if (jM54489u <= 0) {
            return;
        }
        this.f60445a.m52003I();
        if (C5030n.m52216a()) {
            this.f60445a.m52003I().m52227a("SignalCacheManager", "Caching signal for: " + c5356zj);
        }
        String strM53854a = m53854a(c5356zj, str, maxAdFormat);
        c cVar = new c(c5319yj, jM54489u, null);
        synchronized (this.f60447c) {
            this.f60446b.put(strM53854a, cVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public C5319yj m53856b(C5356zj c5356zj, String str, MaxAdFormat maxAdFormat) {
        String strM53854a = m53854a(c5356zj, str, maxAdFormat);
        synchronized (this.f60447c) {
            try {
                c cVar = (c) this.f60446b.get(strM53854a);
                if (cVar == null) {
                    return null;
                }
                if (cVar.m53860d()) {
                    this.f60446b.remove(strM53854a);
                    return null;
                }
                this.f60445a.m52003I();
                if (C5030n.m52216a()) {
                    this.f60445a.m52003I().m52227a("SignalCacheManager", "Returning cached signal for: " + c5356zj);
                }
                return cVar.f60453a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
