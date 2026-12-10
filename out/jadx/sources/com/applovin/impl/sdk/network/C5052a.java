package com.applovin.impl.sdk.network;

import com.applovin.impl.AbstractC5207vi;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.C5018j;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.network.a */
/* JADX INFO: loaded from: classes11.dex */
public class C5052a {

    /* JADX INFO: renamed from: a */
    private String f58473a;

    /* JADX INFO: renamed from: b */
    private String f58474b;

    /* JADX INFO: renamed from: c */
    private Map f58475c;

    /* JADX INFO: renamed from: d */
    private Map f58476d;

    /* JADX INFO: renamed from: e */
    private final JSONObject f58477e;

    /* JADX INFO: renamed from: f */
    private String f58478f;

    /* JADX INFO: renamed from: g */
    private final Object f58479g;

    /* JADX INFO: renamed from: h */
    private final int f58480h;

    /* JADX INFO: renamed from: i */
    private int f58481i;

    /* JADX INFO: renamed from: j */
    private final int f58482j;

    /* JADX INFO: renamed from: k */
    private final int f58483k;

    /* JADX INFO: renamed from: l */
    private final boolean f58484l;

    /* JADX INFO: renamed from: m */
    private final boolean f58485m;

    /* JADX INFO: renamed from: n */
    private final boolean f58486n;

    /* JADX INFO: renamed from: o */
    private final boolean f58487o;

    /* JADX INFO: renamed from: p */
    private final AbstractC5207vi.a f58488p;

    /* JADX INFO: renamed from: q */
    private final boolean f58489q;

    /* JADX INFO: renamed from: r */
    private final boolean f58490r;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.network.a$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        String f58491a;

        /* JADX INFO: renamed from: b */
        String f58492b;

        /* JADX INFO: renamed from: c */
        String f58493c;

        /* JADX INFO: renamed from: e */
        Map f58495e;

        /* JADX INFO: renamed from: f */
        JSONObject f58496f;

        /* JADX INFO: renamed from: g */
        Object f58497g;

        /* JADX INFO: renamed from: i */
        int f58499i;

        /* JADX INFO: renamed from: j */
        int f58500j;

        /* JADX INFO: renamed from: k */
        boolean f58501k;

        /* JADX INFO: renamed from: m */
        boolean f58503m;

        /* JADX INFO: renamed from: n */
        boolean f58504n;

        /* JADX INFO: renamed from: o */
        boolean f58505o;

        /* JADX INFO: renamed from: p */
        boolean f58506p;

        /* JADX INFO: renamed from: q */
        AbstractC5207vi.a f58507q;

        /* JADX INFO: renamed from: h */
        int f58498h = 1;

        /* JADX INFO: renamed from: l */
        boolean f58502l = true;

        /* JADX INFO: renamed from: d */
        Map f58494d = new HashMap();

        public a(C5018j c5018j) {
            this.f58499i = ((Integer) c5018j.m52027a(C5097sj.f58866U2)).intValue();
            this.f58500j = ((Integer) c5018j.m52027a(C5097sj.f58859T2)).intValue();
            this.f58503m = ((Boolean) c5018j.m52027a(C5097sj.f59042r3)).booleanValue();
            this.f58504n = ((Boolean) c5018j.m52027a(C5097sj.f58910a5)).booleanValue();
            this.f58507q = AbstractC5207vi.a.m53191a(((Integer) c5018j.m52027a(C5097sj.f58917b5)).intValue());
            this.f58506p = ((Boolean) c5018j.m52027a(C5097sj.f59100y5)).booleanValue();
        }

        /* JADX INFO: renamed from: a */
        public a mo52281a(int i3) {
            this.f58498h = i3;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo52282a(AbstractC5207vi.a aVar) {
            this.f58507q = aVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo52283a(Object obj) {
            this.f58497g = obj;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo52284a(String str) {
            this.f58493c = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo52285a(Map map) {
            this.f58495e = map;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo52286a(JSONObject jSONObject) {
            this.f58496f = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a mo52287a(boolean z2) {
            this.f58504n = z2;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C5052a mo52288a() {
            return new C5052a(this);
        }

        /* JADX INFO: renamed from: b */
        public a mo52289b(int i3) {
            this.f58500j = i3;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a mo52290b(String str) {
            this.f58492b = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a mo52291b(Map map) {
            this.f58494d = map;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a mo52292b(boolean z2) {
            this.f58506p = z2;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a mo52293c(int i3) {
            this.f58499i = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a mo52294c(String str) {
            this.f58491a = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m52295c(boolean z2) {
            this.f58501k = z2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m52296d(boolean z2) {
            this.f58502l = z2;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m52297e(boolean z2) {
            this.f58503m = z2;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m52298f(boolean z2) {
            this.f58505o = z2;
            return this;
        }
    }

    protected C5052a(a aVar) {
        this.f58473a = aVar.f58492b;
        this.f58474b = aVar.f58491a;
        this.f58475c = aVar.f58494d;
        this.f58476d = aVar.f58495e;
        this.f58477e = aVar.f58496f;
        this.f58478f = aVar.f58493c;
        this.f58479g = aVar.f58497g;
        int i3 = aVar.f58498h;
        this.f58480h = i3;
        this.f58481i = i3;
        this.f58482j = aVar.f58499i;
        this.f58483k = aVar.f58500j;
        this.f58484l = aVar.f58501k;
        this.f58485m = aVar.f58502l;
        this.f58486n = aVar.f58503m;
        this.f58487o = aVar.f58504n;
        this.f58488p = aVar.f58507q;
        this.f58489q = aVar.f58505o;
        this.f58490r = aVar.f58506p;
    }

    /* JADX INFO: renamed from: a */
    public static a m52259a(C5018j c5018j) {
        return new a(c5018j);
    }

    /* JADX INFO: renamed from: a */
    public String m52260a() {
        return this.f58478f;
    }

    /* JADX INFO: renamed from: a */
    public void m52261a(int i3) {
        this.f58481i = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m52262a(String str) {
        this.f58473a = str;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m52263b() {
        return this.f58477e;
    }

    /* JADX INFO: renamed from: b */
    public void m52264b(String str) {
        this.f58474b = str;
    }

    /* JADX INFO: renamed from: c */
    public int m52265c() {
        return this.f58480h - this.f58481i;
    }

    /* JADX INFO: renamed from: d */
    public Object m52266d() {
        return this.f58479g;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC5207vi.a m52267e() {
        return this.f58488p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5052a)) {
            return false;
        }
        C5052a c5052a = (C5052a) obj;
        String str = this.f58473a;
        if (str == null ? c5052a.f58473a != null : !str.equals(c5052a.f58473a)) {
            return false;
        }
        Map map = this.f58475c;
        if (map == null ? c5052a.f58475c != null : !map.equals(c5052a.f58475c)) {
            return false;
        }
        Map map2 = this.f58476d;
        if (map2 == null ? c5052a.f58476d != null : !map2.equals(c5052a.f58476d)) {
            return false;
        }
        String str2 = this.f58478f;
        if (str2 == null ? c5052a.f58478f != null : !str2.equals(c5052a.f58478f)) {
            return false;
        }
        String str3 = this.f58474b;
        if (str3 == null ? c5052a.f58474b != null : !str3.equals(c5052a.f58474b)) {
            return false;
        }
        JSONObject jSONObject = this.f58477e;
        if (jSONObject == null ? c5052a.f58477e != null : !jSONObject.equals(c5052a.f58477e)) {
            return false;
        }
        Object obj2 = this.f58479g;
        if (obj2 == null ? c5052a.f58479g == null : obj2.equals(c5052a.f58479g)) {
            return this.f58480h == c5052a.f58480h && this.f58481i == c5052a.f58481i && this.f58482j == c5052a.f58482j && this.f58483k == c5052a.f58483k && this.f58484l == c5052a.f58484l && this.f58485m == c5052a.f58485m && this.f58486n == c5052a.f58486n && this.f58487o == c5052a.f58487o && this.f58488p == c5052a.f58488p && this.f58489q == c5052a.f58489q && this.f58490r == c5052a.f58490r;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public String m52268f() {
        return this.f58473a;
    }

    /* JADX INFO: renamed from: g */
    public Map m52269g() {
        return this.f58476d;
    }

    /* JADX INFO: renamed from: h */
    public String m52270h() {
        return this.f58474b;
    }

    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f58473a;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f58478f;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f58474b;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Object obj = this.f58479g;
        int iHashCode5 = ((((((((((((((((((((((iHashCode4 + (obj != null ? obj.hashCode() : 0)) * 31) + this.f58480h) * 31) + this.f58481i) * 31) + this.f58482j) * 31) + this.f58483k) * 31) + (this.f58484l ? 1 : 0)) * 31) + (this.f58485m ? 1 : 0)) * 31) + (this.f58486n ? 1 : 0)) * 31) + (this.f58487o ? 1 : 0)) * 31) + this.f58488p.m53193b()) * 31) + (this.f58489q ? 1 : 0)) * 31) + (this.f58490r ? 1 : 0);
        Map map = this.f58475c;
        if (map != null) {
            iHashCode5 = (iHashCode5 * 31) + map.hashCode();
        }
        Map map2 = this.f58476d;
        if (map2 != null) {
            iHashCode5 = (iHashCode5 * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.f58477e;
        if (jSONObject == null) {
            return iHashCode5;
        }
        char[] charArray = jSONObject.toString().toCharArray();
        Arrays.sort(charArray);
        return (iHashCode5 * 31) + new String(charArray).hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Map m52271i() {
        return this.f58475c;
    }

    /* JADX INFO: renamed from: j */
    public int m52272j() {
        return this.f58481i;
    }

    /* JADX INFO: renamed from: k */
    public int m52273k() {
        return this.f58483k;
    }

    /* JADX INFO: renamed from: l */
    public int m52274l() {
        return this.f58482j;
    }

    /* JADX INFO: renamed from: m */
    public boolean m52275m() {
        return this.f58487o;
    }

    /* JADX INFO: renamed from: n */
    public boolean m52276n() {
        return this.f58484l;
    }

    /* JADX INFO: renamed from: o */
    public boolean m52277o() {
        return this.f58490r;
    }

    /* JADX INFO: renamed from: p */
    public boolean m52278p() {
        return this.f58485m;
    }

    /* JADX INFO: renamed from: q */
    public boolean m52279q() {
        return this.f58486n;
    }

    /* JADX INFO: renamed from: r */
    public boolean m52280r() {
        return this.f58489q;
    }

    public String toString() {
        return "HttpRequest {endpoint=" + this.f58473a + ", backupEndpoint=" + this.f58478f + ", httpMethod=" + this.f58474b + ", httpHeaders=" + this.f58476d + ", body=" + this.f58477e + ", emptyResponse=" + this.f58479g + ", initialRetryAttempts=" + this.f58480h + ", retryAttemptsLeft=" + this.f58481i + ", timeoutMillis=" + this.f58482j + ", retryDelayMillis=" + this.f58483k + ", exponentialRetries=" + this.f58484l + ", retryOnAllErrors=" + this.f58485m + ", retryOnNoConnection=" + this.f58486n + ", encodingEnabled=" + this.f58487o + ", encodingType=" + this.f58488p + ", trackConnectionSpeed=" + this.f58489q + ", gzipBodyEncoding=" + this.f58490r + '}';
    }
}
