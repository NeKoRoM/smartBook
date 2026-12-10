package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kh */
/* JADX INFO: loaded from: classes10.dex */
public class C20783kh extends C20675gh {

    /* JADX INFO: renamed from: o */
    @Nullable
    private List<String> f148085o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private List<String> f148086p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private String f148087q;

    /* JADX INFO: renamed from: r */
    @Nullable
    private String f148088r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private Map<String, String> f148089s;

    /* JADX INFO: renamed from: t */
    @NonNull
    private C20222P3.a f148090t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private List<String> f148091u;

    /* JADX INFO: renamed from: v */
    private boolean f148092v;

    /* JADX INFO: renamed from: w */
    private boolean f148093w;

    /* JADX INFO: renamed from: x */
    private String f148094x;

    /* JADX INFO: renamed from: y */
    private long f148095y;

    /* JADX INFO: renamed from: z */
    @NonNull
    private final C20359Ug f148096z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kh$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static class b extends C20594dh.a<b, b> implements InterfaceC20566ch<b, b> {

        /* JADX INFO: renamed from: d */
        @Nullable
        public final String f148097d;

        /* JADX INFO: renamed from: e */
        @Nullable
        public final String f148098e;

        /* JADX INFO: renamed from: f */
        @Nullable
        public final Map<String, String> f148099f;

        /* JADX INFO: renamed from: g */
        public final boolean f148100g;

        /* JADX INFO: renamed from: h */
        @Nullable
        public final List<String> f148101h;

        public b() {
            this(null, null, null, null, null, null, false, null);
        }

        public b(@NonNull C20321T3 c20321t3) {
            this(c20321t3.m131342b().m129842E(), c20321t3.m131342b().m129864y(), c20321t3.m131342b().m129861k(), c20321t3.m131341a().m131436d(), c20321t3.m131341a().m131437e(), c20321t3.m131341a().m131428a(), c20321t3.m131341a().m131442j(), c20321t3.m131341a().m131432b());
        }

        public b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, String> map, boolean z2, @Nullable List<String> list) {
            super(str, str2, str3);
            this.f148097d = str4;
            this.f148098e = str5;
            this.f148099f = map;
            this.f148100g = z2;
            this.f148101h = list;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        @NonNull
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public b mo131587a(@NonNull b bVar) {
            String str = this.f147228a;
            String str2 = bVar.f147228a;
            if (str != null) {
                str2 = str;
            }
            String str3 = this.f147229b;
            String str4 = bVar.f147229b;
            if (str3 != null) {
                str4 = str3;
            }
            String str5 = this.f147230c;
            String str6 = bVar.f147230c;
            if (str5 != null) {
                str6 = str5;
            }
            String str7 = this.f148097d;
            String str8 = bVar.f148097d;
            if (str7 != null) {
                str8 = str7;
            }
            String str9 = this.f148098e;
            String str10 = bVar.f148098e;
            if (str9 != null) {
                str10 = str9;
            }
            Map<String, String> map = this.f148099f;
            Map<String, String> map2 = bVar.f148099f;
            if (map != null) {
                map2 = map;
            }
            return new b(str2, str4, str6, str8, str10, map2, this.f148100g || bVar.f148100g, bVar.f148100g ? bVar.f148101h : this.f148101h);
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20566ch
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo131588b(@NonNull b bVar) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kh$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static class c extends C20675gh.a<C20783kh, b> {

        /* JADX INFO: renamed from: d */
        @NonNull
        private final C20243Q f148102d;

        public c(@NonNull Context context, @NonNull String str) {
            this(context, str, new C20416Wn(), C20219P0.m130902i().m130909e());
        }

        protected c(@NonNull Context context, @NonNull String str, @NonNull C20416Wn c20416Wn, @NonNull C20243Q c20243q) {
            super(context, str, c20416Wn);
            this.f148102d = c20243q;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20594dh.b
        @NonNull
        /* JADX INFO: renamed from: a */
        protected C20594dh mo131595a() {
            return new C20783kh();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.p356ob.C20594dh.d
        /* JADX INFO: renamed from: a */
        public C20594dh mo130959a(@NonNull Object obj) {
            C20594dh.c cVar = (C20594dh.c) obj;
            C20783kh c20783khM132187a = m132187a(cVar);
            C20262Qi c20262Qi = cVar.f147233a;
            c20783khM132187a.m132520c(c20262Qi.m131068t());
            c20783khM132187a.m132518b(c20262Qi.m131067s());
            String str = ((b) cVar.f147234b).f148097d;
            if (str != null) {
                C20783kh.m132499a(c20783khM132187a, str);
                C20783kh.m132500b(c20783khM132187a, ((b) cVar.f147234b).f148098e);
            }
            Map<String, String> map = ((b) cVar.f147234b).f148099f;
            c20783khM132187a.m132515a(map);
            c20783khM132187a.m132513a(this.f148102d.m130052a(new C20222P3.a(map, EnumC19944E0.APP)));
            c20783khM132187a.m132516a(((b) cVar.f147234b).f148100g);
            c20783khM132187a.m132514a(((b) cVar.f147234b).f148101h);
            c20783khM132187a.m132519b(cVar.f147233a.m131066r());
            c20783khM132187a.m132521h(cVar.f147233a.m131055g());
            c20783khM132187a.m132517b(cVar.f147233a.m131064p());
            return c20783khM132187a;
        }
    }

    private C20783kh() {
        this(C20219P0.m130902i().m130918o());
    }

    @VisibleForTesting
    C20783kh(@NonNull C20359Ug c20359Ug) {
        this.f148090t = new C20222P3.a(null, EnumC19944E0.APP);
        this.f148095y = 0L;
        this.f148096z = c20359Ug;
    }

    /* JADX INFO: renamed from: a */
    static void m132499a(C20783kh c20783kh, String str) {
        c20783kh.f148087q = str;
    }

    /* JADX INFO: renamed from: b */
    static void m132500b(C20783kh c20783kh, String str) {
        c20783kh.f148088r = str;
    }

    @NonNull
    /* JADX INFO: renamed from: C */
    public C20222P3.a m132501C() {
        return this.f148090t;
    }

    @Nullable
    /* JADX INFO: renamed from: D */
    public Map<String, String> m132502D() {
        return this.f148089s;
    }

    /* JADX INFO: renamed from: E */
    public String m132503E() {
        return this.f148094x;
    }

    @Nullable
    /* JADX INFO: renamed from: F */
    public String m132504F() {
        return this.f148087q;
    }

    @Nullable
    /* JADX INFO: renamed from: G */
    public String m132505G() {
        return this.f148088r;
    }

    @Nullable
    /* JADX INFO: renamed from: H */
    public List<String> m132506H() {
        return this.f148091u;
    }

    @NonNull
    /* JADX INFO: renamed from: I */
    public C20359Ug m132507I() {
        return this.f148096z;
    }

    /* JADX INFO: renamed from: J */
    public List<String> m132508J() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!C20345U2.m131423b(this.f148085o)) {
            linkedHashSet.addAll(this.f148085o);
        }
        if (!C20345U2.m131423b(this.f148086p)) {
            linkedHashSet.addAll(this.f148086p);
        }
        linkedHashSet.add("https://startup.mobile.yandex.net/");
        if (!TextUtils.isEmpty("")) {
            linkedHashSet.add("");
        }
        if (!TextUtils.isEmpty("")) {
            linkedHashSet.add("");
        }
        if (!TextUtils.isEmpty("")) {
            linkedHashSet.add("");
        }
        return new ArrayList(linkedHashSet);
    }

    /* JADX INFO: renamed from: K */
    public List<String> m132509K() {
        return this.f148086p;
    }

    @Nullable
    /* JADX INFO: renamed from: L */
    public boolean m132510L() {
        return this.f148092v;
    }

    /* JADX INFO: renamed from: M */
    public boolean m132511M() {
        return this.f148093w;
    }

    /* JADX INFO: renamed from: a */
    public long m132512a(long j3) {
        if (this.f148095y == 0) {
            this.f148095y = j3;
        }
        return this.f148095y;
    }

    /* JADX INFO: renamed from: a */
    void m132513a(@NonNull C20222P3.a aVar) {
        this.f148090t = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m132514a(@Nullable List<String> list) {
        this.f148091u = list;
    }

    /* JADX INFO: renamed from: a */
    void m132515a(@Nullable Map<String, String> map) {
        this.f148089s = map;
    }

    /* JADX INFO: renamed from: a */
    public void m132516a(boolean z2) {
        this.f148092v = z2;
    }

    /* JADX INFO: renamed from: b */
    void m132517b(long j3) {
        if (this.f148095y == 0) {
            this.f148095y = j3;
        }
    }

    /* JADX INFO: renamed from: b */
    void m132518b(@Nullable List<String> list) {
        this.f148086p = list;
    }

    /* JADX INFO: renamed from: b */
    void m132519b(boolean z2) {
        this.f148093w = z2;
    }

    /* JADX INFO: renamed from: c */
    void m132520c(@Nullable List<String> list) {
        this.f148085o = list;
    }

    /* JADX INFO: renamed from: h */
    public void m132521h(String str) {
        this.f148094x = str;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20675gh
    public String toString() {
        return "StartupRequestConfig{mStartupHostsFromStartup=" + this.f148085o + ", mStartupHostsFromClient=" + this.f148086p + ", mDistributionReferrer='" + this.f148087q + "', mInstallReferrerSource='" + this.f148088r + "', mClidsFromClient=" + this.f148089s + ", mNewCustomHosts=" + this.f148091u + ", mHasNewCustomHosts=" + this.f148092v + ", mSuccessfulStartup=" + this.f148093w + ", mCountryInit='" + this.f148094x + "', mFirstStartupTime=" + this.f148095y + ", mReferrerHolder=" + this.f148096z + "} " + super.toString();
    }
}
