package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.C4793oe;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.mediation.f */
/* JADX INFO: loaded from: classes13.dex */
public class C4678f {

    /* JADX INFO: renamed from: b */
    private final C5018j f56609b;

    /* JADX INFO: renamed from: c */
    private final C5030n f56610c;

    /* JADX INFO: renamed from: a */
    private final Map f56608a = Collections.synchronizedMap(new HashMap(16));

    /* JADX INFO: renamed from: d */
    private final Object f56611d = new Object();

    /* JADX INFO: renamed from: e */
    private final Map f56612e = new HashMap();

    /* JADX INFO: renamed from: f */
    private final Set f56613f = new HashSet();

    /* JADX INFO: renamed from: g */
    private final Object f56614g = new Object();

    /* JADX INFO: renamed from: h */
    private final Set f56615h = new HashSet();

    /* JADX INFO: renamed from: com.applovin.impl.mediation.f$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final String f56616a;

        /* JADX INFO: renamed from: b */
        private final String f56617b;

        /* JADX INFO: renamed from: c */
        private final MaxAdFormat f56618c;

        /* JADX INFO: renamed from: d */
        private final JSONObject f56619d;

        a(String str, String str2, AbstractC4360fe abstractC4360fe, C5018j c5018j) {
            this.f56616a = str;
            this.f56617b = str2;
            JSONObject jSONObject = new JSONObject();
            this.f56619d = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(jSONObject, "operation", str2);
            if (abstractC4360fe == null) {
                this.f56618c = null;
            } else {
                this.f56618c = abstractC4360fe.getFormat();
                JsonUtils.putString(jSONObject, "format", abstractC4360fe.getFormat().getLabel());
            }
        }

        /* JADX INFO: renamed from: a */
        JSONObject m49999a() {
            return this.f56619d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f56616a.equals(aVar.f56616a) || !this.f56617b.equals(aVar.f56617b)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.f56618c;
            MaxAdFormat maxAdFormat2 = aVar.f56618c;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public int hashCode() {
            int iHashCode = ((this.f56616a.hashCode() * 31) + this.f56617b.hashCode()) * 31;
            MaxAdFormat maxAdFormat = this.f56618c;
            return iHashCode + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.f56616a + "', operationTag='" + this.f56617b + "', format=" + this.f56618c + '}';
        }
    }

    public C4678f(C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f56609b = c5018j;
        this.f56610c = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    private C4680g m49991a(C4793oe c4793oe, Class cls, boolean z2) {
        try {
            return new C4680g(c4793oe, (MediationAdapterBase) cls.getConstructor(AppLovinSdk.class).newInstance(this.f56609b.m52080q0()), z2, this.f56609b);
        } catch (Throwable th) {
            C5030n.m52220c("MediationAdapterManager", "Failed to load adapter: " + c4793oe, th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private Class m49992a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return cls.asSubclass(MaxAdapter.class);
            }
            C5030n.m52223h("MediationAdapterManager", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    C4680g m49993a(C4793oe c4793oe) {
        return m49994a(c4793oe, false);
    }

    /* JADX INFO: renamed from: a */
    C4680g m49994a(C4793oe c4793oe, boolean z2) {
        Class clsM49992a;
        C4680g c4680g;
        if (c4793oe == null) {
            throw new IllegalArgumentException("No adapter spec specified");
        }
        String strM50515c = c4793oe.m50515c();
        String strM50511b = c4793oe.m50511b();
        if (TextUtils.isEmpty(strM50515c)) {
            if (C5030n.m52216a()) {
                this.f56610c.m52230b("MediationAdapterManager", "No adapter name provided for " + strM50511b + ", not loading the adapter ");
            }
            return null;
        }
        if (TextUtils.isEmpty(strM50511b)) {
            if (C5030n.m52216a()) {
                this.f56610c.m52230b("MediationAdapterManager", "Unable to find default className for '" + strM50515c + "'");
            }
            return null;
        }
        if (z2 && (c4680g = (C4680g) this.f56608a.get(strM50511b)) != null) {
            return c4680g;
        }
        synchronized (this.f56611d) {
            try {
                if (this.f56613f.contains(strM50511b)) {
                    if (C5030n.m52216a()) {
                        this.f56610c.m52227a("MediationAdapterManager", "Not attempting to load " + strM50515c + " due to prior errors");
                    }
                    return null;
                }
                if (this.f56612e.containsKey(strM50511b)) {
                    clsM49992a = (Class) this.f56612e.get(strM50511b);
                } else {
                    clsM49992a = m49992a(strM50511b);
                    if (clsM49992a == null) {
                        if (C5030n.m52216a()) {
                            this.f56610c.m52234k("MediationAdapterManager", "Adapter " + strM50515c + " could not be loaded, class " + strM50511b + " not found");
                        }
                        this.f56613f.add(strM50511b);
                        return null;
                    }
                }
                C4680g c4680gM49991a = m49991a(c4793oe, clsM49992a, z2);
                if (c4680gM49991a == null) {
                    if (C5030n.m52216a()) {
                        this.f56610c.m52230b("MediationAdapterManager", "Failed to load " + strM50515c);
                    }
                    this.f56613f.add(strM50511b);
                    return null;
                }
                if (C5030n.m52216a()) {
                    this.f56610c.m52227a("MediationAdapterManager", "Loaded " + strM50515c);
                }
                this.f56612e.put(strM50511b, clsM49992a);
                if (z2) {
                    this.f56608a.put(c4793oe.m50511b(), c4680gM49991a);
                }
                return c4680gM49991a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Collection m49995a() {
        ArrayList arrayList;
        synchronized (this.f56614g) {
            try {
                arrayList = new ArrayList(this.f56615h.size());
                Iterator it = this.f56615h.iterator();
                while (it.hasNext()) {
                    arrayList.add(((a) it.next()).m49999a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m49996a(String str, String str2, AbstractC4360fe abstractC4360fe) {
        synchronized (this.f56614g) {
            try {
                this.f56609b.m52003I();
                if (C5030n.m52216a()) {
                    this.f56609b.m52003I().m52230b("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
                }
                this.f56615h.add(new a(str, str2, abstractC4360fe, this.f56609b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public Collection m49997b() {
        Set setUnmodifiableSet;
        synchronized (this.f56611d) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f56613f);
        }
        return setUnmodifiableSet;
    }

    /* JADX INFO: renamed from: c */
    public Collection m49998c() {
        Set setUnmodifiableSet;
        synchronized (this.f56611d) {
            try {
                HashSet hashSet = new HashSet(this.f56612e.size());
                Iterator it = this.f56612e.values().iterator();
                while (it.hasNext()) {
                    hashSet.add(((Class) it.next()).getName());
                }
                setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
        return setUnmodifiableSet;
    }
}
