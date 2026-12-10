package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ca */
/* JADX INFO: loaded from: classes.dex */
public class C4243ca {

    /* JADX INFO: renamed from: a */
    private final C5018j f53569a;

    /* JADX INFO: renamed from: b */
    private final Map f53570b = new HashMap();

    public C4243ca(C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f53569a = c5018j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m46802d() {
        try {
            this.f53569a.m52047b(C5171uj.f59671z, m46811c().toString());
        } catch (Throwable th) {
            this.f53569a.m52003I();
            if (C5030n.m52216a()) {
                this.f53569a.m52003I().m52228a("GlobalStatsManager", "Unable to save stats", th);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m46803f() {
        this.f53569a.m52066i0().m52702a(new Runnable() { // from class: com.applovin.impl.ou
            @Override // java.lang.Runnable
            public final void run() {
                this.f57314b.m46802d();
            }
        }, C5137tm.b.OTHER);
    }

    /* JADX INFO: renamed from: a */
    long m46804a(C4207ba c4207ba, long j3) {
        long jLongValue;
        synchronized (this.f53570b) {
            try {
                Long l2 = (Long) this.f53570b.get(c4207ba.m46523b());
                if (l2 == null) {
                    l2 = 0L;
                }
                jLongValue = l2.longValue() + j3;
                this.f53570b.put(c4207ba.m46523b(), Long.valueOf(jLongValue));
            } catch (Throwable th) {
                throw th;
            }
        }
        m46803f();
        return jLongValue;
    }

    /* JADX INFO: renamed from: a */
    public void m46805a() {
        synchronized (this.f53570b) {
            this.f53570b.clear();
        }
        m46803f();
    }

    /* JADX INFO: renamed from: a */
    public void m46806a(C4207ba c4207ba) {
        synchronized (this.f53570b) {
            this.f53570b.remove(c4207ba.m46523b());
        }
        m46803f();
    }

    /* JADX INFO: renamed from: b */
    public long m46807b(C4207ba c4207ba) {
        long jLongValue;
        synchronized (this.f53570b) {
            try {
                Long l2 = (Long) this.f53570b.get(c4207ba.m46523b());
                if (l2 == null) {
                    l2 = 0L;
                }
                jLongValue = l2.longValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return jLongValue;
    }

    /* JADX INFO: renamed from: b */
    public void m46808b() {
        synchronized (this.f53570b) {
            try {
                Iterator it = C4207ba.m46522a().iterator();
                while (it.hasNext()) {
                    this.f53570b.remove(((C4207ba) it.next()).m46523b());
                }
                m46803f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m46809b(C4207ba c4207ba, long j3) {
        synchronized (this.f53570b) {
            this.f53570b.put(c4207ba.m46523b(), Long.valueOf(j3));
        }
        m46803f();
    }

    /* JADX INFO: renamed from: c */
    public long m46810c(C4207ba c4207ba) {
        return m46804a(c4207ba, 1L);
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m46811c() {
        JSONObject jSONObject;
        synchronized (this.f53570b) {
            try {
                jSONObject = new JSONObject();
                for (Map.Entry entry : this.f53570b.entrySet()) {
                    JsonUtils.putLong(jSONObject, (String) entry.getKey(), ((Long) entry.getValue()).longValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: e */
    public void m46812e() {
        try {
            JSONObject jSONObject = new JSONObject((String) this.f53569a.m52029a(C5171uj.f59671z, JsonUtils.EMPTY_JSON));
            synchronized (this.f53570b) {
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        try {
                            String next = itKeys.next();
                            this.f53570b.put(next, Long.valueOf(jSONObject.getLong(next)));
                        } catch (JSONException unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            this.f53569a.m52003I();
            if (C5030n.m52216a()) {
                this.f53569a.m52003I().m52228a("GlobalStatsManager", "Unable to load stats", th2);
            }
        }
    }
}
