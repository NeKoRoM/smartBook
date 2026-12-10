package com.applovin.impl.sdk;

import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC4822p6;
import com.json.C13467f5;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.sdk.g */
/* JADX INFO: loaded from: classes3.dex */
public class C5009g {

    /* JADX INFO: renamed from: a */
    private final C5018j f58241a;

    /* JADX INFO: renamed from: b */
    private final Map f58242b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Object f58243c = new Object();

    /* JADX INFO: renamed from: d */
    private final Map f58244d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final Object f58245e = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.g$b */
    /* JADX INFO: loaded from: classes.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final String f58246a;

        /* JADX INFO: renamed from: b */
        private final String f58247b;

        /* JADX INFO: renamed from: c */
        private final String f58248c;

        /* JADX INFO: renamed from: d */
        private final String f58249d;

        /* JADX INFO: renamed from: e */
        private final String f58250e;

        /* JADX INFO: renamed from: f */
        private final String f58251f;

        /* JADX INFO: renamed from: g */
        private final String f58252g;

        /* JADX INFO: renamed from: h */
        private final int f58253h;

        /* JADX INFO: renamed from: i */
        private long f58254i;

        /* JADX INFO: renamed from: j */
        private final ArrayDeque f58255j;

        private b(AbstractC4360fe abstractC4360fe, c cVar) {
            this.f58255j = new ArrayDeque();
            this.f58246a = abstractC4360fe.getAdUnitId();
            this.f58247b = abstractC4360fe.getFormat().getLabel();
            this.f58248c = abstractC4360fe.m50515c();
            this.f58249d = abstractC4360fe.m50511b();
            this.f58250e = abstractC4360fe.m48010z();
            this.f58251f = abstractC4360fe.m47967B();
            this.f58252g = abstractC4360fe.getCreativeId();
            this.f58253h = abstractC4360fe.hashCode();
            m51896a(cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m51896a(c cVar) {
            this.f58254i = System.currentTimeMillis();
            this.f58255j.add(cVar);
        }

        /* JADX INFO: renamed from: a */
        public String m51897a() {
            return this.f58246a;
        }

        /* JADX INFO: renamed from: b */
        public String m51898b() {
            return this.f58249d;
        }

        /* JADX INFO: renamed from: c */
        public String m51899c() {
            return this.f58248c;
        }

        /* JADX INFO: renamed from: d */
        public String m51900d() {
            return this.f58250e;
        }

        /* JADX INFO: renamed from: e */
        public String m51901e() {
            return this.f58251f;
        }

        /* JADX INFO: renamed from: f */
        public String m51902f() {
            return this.f58252g;
        }

        /* JADX INFO: renamed from: g */
        public String m51903g() {
            return this.f58247b;
        }

        /* JADX INFO: renamed from: h */
        public int m51904h() {
            return this.f58253h;
        }

        /* JADX INFO: renamed from: i */
        public c m51905i() {
            return (c) this.f58255j.getLast();
        }

        public String toString() {
            return "AdInfo{state='" + m51905i() + "', adUnitId='" + this.f58246a + "', format='" + this.f58247b + "', adapterName='" + this.f58248c + "', adapterClass='" + this.f58249d + "', adapterVersion='" + this.f58250e + "', bCode='" + this.f58251f + "', creativeId='" + this.f58252g + "', updated=" + this.f58254i + '}';
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.g$c */
    public enum c {
        LOAD("load"),
        SHOW(C13467f5.f100134u),
        HIDE("hide"),
        CLICK("click"),
        DESTROY("destroy"),
        SHOW_ERROR("show_error");


        /* JADX INFO: renamed from: i */
        public static final Set f58262i = new HashSet(Arrays.asList(values()));

        /* JADX INFO: renamed from: a */
        private final String f58264a;

        c(String str) {
            this.f58264a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f58264a;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.g$d */
    /* JADX INFO: loaded from: classes11.dex */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo51597a(b bVar);
    }

    C5009g(C5018j c5018j) {
        this.f58241a = c5018j;
        m51891a();
    }

    /* JADX INFO: renamed from: a */
    private Set m51889a(c cVar) {
        synchronized (this.f58243c) {
            try {
                Set set = (Set) this.f58242b.get(cVar);
                if (AbstractC4822p6.m50639a(set)) {
                    return set;
                }
                return new HashSet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m51890a(b bVar, c cVar) {
        synchronized (this.f58243c) {
            try {
                Iterator it = m51889a(cVar).iterator();
                while (it.hasNext()) {
                    ((d) it.next()).mo51597a(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51891a() {
        synchronized (this.f58243c) {
            try {
                for (c cVar : c.values()) {
                    this.f58242b.put(cVar, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51892a(AbstractC4360fe abstractC4360fe, c cVar) {
        synchronized (this.f58245e) {
            try {
                int iHashCode = abstractC4360fe.hashCode();
                b bVar = (b) this.f58244d.get(Integer.valueOf(iHashCode));
                if (bVar == null) {
                    if (cVar == c.DESTROY) {
                        return;
                    }
                    bVar = new b(abstractC4360fe, cVar);
                    this.f58244d.put(Integer.valueOf(iHashCode), bVar);
                } else if (bVar.m51905i() == cVar) {
                    return;
                } else {
                    bVar.m51896a(cVar);
                }
                if (cVar == c.DESTROY) {
                    this.f58244d.remove(Integer.valueOf(iHashCode));
                }
                m51890a(bVar, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51893a(d dVar) {
        synchronized (this.f58243c) {
            try {
                Iterator it = this.f58242b.keySet().iterator();
                while (it.hasNext()) {
                    m51889a((c) it.next()).remove(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51894a(d dVar, Set set) {
        synchronized (this.f58243c) {
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    m51889a((c) it.next()).add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
