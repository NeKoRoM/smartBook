package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.EnumC19811e;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dh */
/* JADX INFO: loaded from: classes6.dex */
public class C20594dh {

    /* JADX INFO: renamed from: a */
    private String f147216a;

    /* JADX INFO: renamed from: b */
    private C20549c0 f147217b;

    /* JADX INFO: renamed from: c */
    private C21092w2 f147218c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final String f147219d = m131946z();

    /* JADX INFO: renamed from: e */
    @NonNull
    private String f147220e = C19871B2.m130082a();

    /* JADX INFO: renamed from: f */
    private String f147221f;

    /* JADX INFO: renamed from: g */
    private String f147222g;

    /* JADX INFO: renamed from: h */
    private C20697hc f147223h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private C20670gc f147224i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private String f147225j;

    /* JADX INFO: renamed from: k */
    private String f147226k;

    /* JADX INFO: renamed from: l */
    private C20262Qi f147227l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dh$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class a<I, O> implements InterfaceC20566ch<I, O> {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final String f147228a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final String f147229b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public final String f147230c;

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f147228a = str;
            this.f147229b = str2;
            this.f147230c = str3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dh$b */
    /* JADX INFO: loaded from: classes3.dex */
    protected static abstract class b<T extends C20594dh, A extends a> implements d<T, c<A>> {

        /* JADX INFO: renamed from: a */
        @NonNull
        final Context f147231a;

        /* JADX INFO: renamed from: b */
        @NonNull
        final String f147232b;

        protected b(@NonNull Context context, @NonNull String str) {
            this.f147231a = context;
            this.f147232b = str;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        protected abstract T mo131595a();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dh$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static class c<A> {

        /* JADX INFO: renamed from: a */
        @NonNull
        public final C20262Qi f147233a;

        /* JADX INFO: renamed from: b */
        @NonNull
        public final A f147234b;

        public c(@NonNull C20262Qi c20262Qi, A a3) {
            this.f147233a = c20262Qi;
            this.f147234b = a3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dh$d */
    /* JADX INFO: loaded from: classes2.dex */
    public interface d<T extends C20594dh, D> {
        @NonNull
        /* JADX INFO: renamed from: a */
        T mo130959a(D d3);
    }

    @NonNull
    /* JADX INFO: renamed from: z */
    private static String m131946z() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(BuildConfig.SDK_BUILD_FLAVOR)) {
            sb.append(BuildConfig.SDK_BUILD_FLAVOR);
        }
        if (!TextUtils.isEmpty(BuildConfig.SDK_DEPENDENCY)) {
            sb.append("_binary");
        }
        if (!TextUtils.isEmpty("")) {
            sb.append("_");
        }
        return sb.toString();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20670gc m131947a() {
        return this.f147224i;
    }

    /* JADX INFO: renamed from: a */
    protected void m131948a(C20262Qi c20262Qi) {
        this.f147227l = c20262Qi;
    }

    /* JADX INFO: renamed from: a */
    protected void m131949a(C20549c0 c20549c0) {
        this.f147217b = c20549c0;
    }

    /* JADX INFO: renamed from: a */
    protected void m131950a(@NonNull C20670gc c20670gc) {
        this.f147224i = c20670gc;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131951a(@NonNull C20697hc c20697hc) {
        this.f147223h = c20697hc;
    }

    /* JADX INFO: renamed from: a */
    protected void m131952a(@NonNull C21092w2 c21092w2) {
        this.f147218c = c21092w2;
    }

    /* JADX INFO: renamed from: a */
    protected void m131953a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f147222g = str;
    }

    /* JADX INFO: renamed from: b */
    public String m131954b() {
        String str = this.f147222g;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b */
    protected void m131955b(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f147221f = str;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public String m131956c() {
        return this.f147220e;
    }

    /* JADX INFO: renamed from: c */
    void m131957c(@Nullable String str) {
        this.f147225j = str;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public synchronized String m131958d() {
        String strM132226a;
        C20697hc c20697hc = this.f147223h;
        strM132226a = c20697hc == null ? null : c20697hc.m132226a();
        if (strM132226a == null) {
            strM132226a = "";
        }
        return strM132226a;
    }

    /* JADX INFO: renamed from: d */
    final void m131959d(String str) {
        this.f147226k = str;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public synchronized String m131960e() {
        String strM129912a;
        C20697hc c20697hc = this.f147223h;
        strM129912a = c20697hc == null ? null : c20697hc.m132227b().m129912a();
        if (strM129912a == null) {
            strM129912a = "";
        }
        return strM129912a;
    }

    /* JADX INFO: renamed from: e */
    protected void m131961e(String str) {
        this.f147216a = str;
    }

    /* JADX INFO: renamed from: f */
    public String m131962f() {
        String str = this.f147221f;
        return str == null ? "" : str;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public synchronized String m131963g() {
        String strM131057i;
        strM131057i = this.f147227l.m131057i();
        if (strM131057i == null) {
            strM131057i = "";
        }
        return strM131057i;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public synchronized String m131964h() {
        String strM131058j;
        strM131058j = this.f147227l.m131058j();
        if (strM131058j == null) {
            strM131058j = "";
        }
        return strM131058j;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public String m131965i() {
        return this.f147217b.f147129e;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public String m131966j() {
        String str = this.f147225j;
        return str == null ? EnumC19811e.PHONE.m129979b() : str;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public String m131967k() {
        return this.f147219d;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public String m131968l() {
        String str = this.f147226k;
        return str == null ? "" : str;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public String m131969m() {
        String str = this.f147217b.f147125a;
        return str == null ? "" : str;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public String m131970n() {
        return this.f147217b.f147126b;
    }

    /* JADX INFO: renamed from: o */
    public int m131971o() {
        return this.f147217b.f147128d;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public String m131972p() {
        return this.f147217b.f147127c;
    }

    /* JADX INFO: renamed from: q */
    public String m131973q() {
        return this.f147216a;
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public C19912Ci m131974r() {
        return this.f147227l.m131035J();
    }

    /* JADX INFO: renamed from: s */
    public float m131975s() {
        return this.f147218c.m133308d();
    }

    /* JADX INFO: renamed from: t */
    public int m131976t() {
        return this.f147218c.m133306b();
    }

    /* JADX INFO: renamed from: u */
    public int m131977u() {
        return this.f147218c.m133307c();
    }

    /* JADX INFO: renamed from: v */
    public int m131978v() {
        return this.f147218c.m133309e();
    }

    /* JADX INFO: renamed from: w */
    protected C20262Qi m131979w() {
        return this.f147227l;
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public synchronized String m131980x() {
        String strM131047V;
        strM131047V = this.f147227l.m131047V();
        if (strM131047V == null) {
            strM131047V = "";
        }
        return strM131047V;
    }

    /* JADX INFO: renamed from: y */
    public synchronized boolean m131981y() {
        return C20212Oi.m130889a(this.f147227l);
    }
}
