package com.yandex.mobile.ads.impl;

import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class k81 implements Cloneable, InterfaceC21803il.a {

    /* JADX INFO: renamed from: A */
    @NotNull
    private static final List<fg1> f154499A = v12.m141841a(fg1.f152394g, fg1.f152392e);

    /* JADX INFO: renamed from: B */
    @NotNull
    private static final List<C21622fp> f154500B = v12.m141841a(C21622fp.f152482e, C21622fp.f152483f);

    /* JADX INFO: renamed from: C */
    public static final /* synthetic */ int f154501C = 0;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22864yy f154502b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21491dp f154503c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final List<yk0> f154504d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final List<yk0> f154505e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final i20.InterfaceC21766b f154506f;

    /* JADX INFO: renamed from: g */
    private final boolean f154507g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final InterfaceC21605fg f154508h;

    /* JADX INFO: renamed from: i */
    private final boolean f154509i;

    /* JADX INFO: renamed from: j */
    private final boolean f154510j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final InterfaceC21562eq f154511k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final s00 f154512l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final ProxySelector f154513m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final InterfaceC21605fg f154514n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final SocketFactory f154515o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private final SSLSocketFactory f154516p;

    /* JADX INFO: renamed from: q */
    @Nullable
    private final X509TrustManager f154517q;

    /* JADX INFO: renamed from: r */
    @NotNull
    private final List<C21622fp> f154518r;

    /* JADX INFO: renamed from: s */
    @NotNull
    private final List<fg1> f154519s;

    /* JADX INFO: renamed from: t */
    @NotNull
    private final j81 f154520t;

    /* JADX INFO: renamed from: u */
    @NotNull
    private final C21282am f154521u;

    /* JADX INFO: renamed from: v */
    @Nullable
    private final AbstractC22898zl f154522v;

    /* JADX INFO: renamed from: w */
    private final int f154523w;

    /* JADX INFO: renamed from: x */
    private final int f154524x;

    /* JADX INFO: renamed from: y */
    private final int f154525y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final hm1 f154526z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k81$a */
    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class C21913a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private C22864yy f154527a = new C22864yy();

        /* JADX INFO: renamed from: b */
        @NotNull
        private C21491dp f154528b = new C21491dp();

        /* JADX INFO: renamed from: c */
        @NotNull
        private final ArrayList f154529c = new ArrayList();

        /* JADX INFO: renamed from: d */
        @NotNull
        private final ArrayList f154530d = new ArrayList();

        /* JADX INFO: renamed from: e */
        @NotNull
        private i20.InterfaceC21766b f154531e = v12.m141834a(i20.f153435a);

        /* JADX INFO: renamed from: f */
        private boolean f154532f = true;

        /* JADX INFO: renamed from: g */
        @NotNull
        private InterfaceC21605fg f154533g;

        /* JADX INFO: renamed from: h */
        private boolean f154534h;

        /* JADX INFO: renamed from: i */
        private boolean f154535i;

        /* JADX INFO: renamed from: j */
        @NotNull
        private InterfaceC21562eq f154536j;

        /* JADX INFO: renamed from: k */
        @NotNull
        private s00 f154537k;

        /* JADX INFO: renamed from: l */
        @NotNull
        private InterfaceC21605fg f154538l;

        /* JADX INFO: renamed from: m */
        @NotNull
        private SocketFactory f154539m;

        /* JADX INFO: renamed from: n */
        @Nullable
        private SSLSocketFactory f154540n;

        /* JADX INFO: renamed from: o */
        @Nullable
        private X509TrustManager f154541o;

        /* JADX INFO: renamed from: p */
        @NotNull
        private List<C21622fp> f154542p;

        /* JADX INFO: renamed from: q */
        @NotNull
        private List<? extends fg1> f154543q;

        /* JADX INFO: renamed from: r */
        @NotNull
        private j81 f154544r;

        /* JADX INFO: renamed from: s */
        @NotNull
        private C21282am f154545s;

        /* JADX INFO: renamed from: t */
        @Nullable
        private AbstractC22898zl f154546t;

        /* JADX INFO: renamed from: u */
        private int f154547u;

        /* JADX INFO: renamed from: v */
        private int f154548v;

        /* JADX INFO: renamed from: w */
        private int f154549w;

        public C21913a() {
            InterfaceC21605fg interfaceC21605fg = InterfaceC21605fg.f152389a;
            this.f154533g = interfaceC21605fg;
            this.f154534h = true;
            this.f154535i = true;
            this.f154536j = InterfaceC21562eq.f152045a;
            this.f154537k = s00.f158160a;
            this.f154538l = interfaceC21605fg;
            SocketFactory socketFactory = SocketFactory.getDefault();
            Intrinsics.m151743i(socketFactory, "getDefault(...)");
            this.f154539m = socketFactory;
            int i3 = k81.f154501C;
            this.f154542p = C21914b.m138101a();
            this.f154543q = C21914b.m138102b();
            this.f154544r = j81.f154099a;
            this.f154545s = C21282am.f149990c;
            this.f154547u = 10000;
            this.f154548v = 10000;
            this.f154549w = 10000;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21913a m138074a() {
            this.f154534h = true;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21913a m138075a(long j3, @NotNull TimeUnit unit) {
            Intrinsics.m151744j(unit, "unit");
            this.f154547u = v12.m141826a(j3, unit);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21913a m138076a(@NotNull SSLSocketFactory sslSocketFactory, @NotNull X509TrustManager trustManager) {
            Intrinsics.m151744j(sslSocketFactory, "sslSocketFactory");
            Intrinsics.m151744j(trustManager, "trustManager");
            if (Intrinsics.m151739e(sslSocketFactory, this.f154540n)) {
                Intrinsics.m151739e(trustManager, this.f154541o);
            }
            this.f154540n = sslSocketFactory;
            Intrinsics.m151744j(trustManager, "trustManager");
            this.f154546t = qb1.f157237a.mo134308a(trustManager);
            this.f154541o = trustManager;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final InterfaceC21605fg m138077b() {
            return this.f154533g;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21913a m138078b(long j3, @NotNull TimeUnit unit) {
            Intrinsics.m151744j(unit, "unit");
            this.f154548v = v12.m141826a(j3, unit);
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final AbstractC22898zl m138079c() {
            return this.f154546t;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C21282am m138080d() {
            return this.f154545s;
        }

        /* JADX INFO: renamed from: e */
        public final int m138081e() {
            return this.f154547u;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C21491dp m138082f() {
            return this.f154528b;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final List<C21622fp> m138083g() {
            return this.f154542p;
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final InterfaceC21562eq m138084h() {
            return this.f154536j;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final C22864yy m138085i() {
            return this.f154527a;
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final s00 m138086j() {
            return this.f154537k;
        }

        @NotNull
        /* JADX INFO: renamed from: k */
        public final i20.InterfaceC21766b m138087k() {
            return this.f154531e;
        }

        /* JADX INFO: renamed from: l */
        public final boolean m138088l() {
            return this.f154534h;
        }

        /* JADX INFO: renamed from: m */
        public final boolean m138089m() {
            return this.f154535i;
        }

        @NotNull
        /* JADX INFO: renamed from: n */
        public final j81 m138090n() {
            return this.f154544r;
        }

        @NotNull
        /* JADX INFO: renamed from: o */
        public final ArrayList m138091o() {
            return this.f154529c;
        }

        @NotNull
        /* JADX INFO: renamed from: p */
        public final ArrayList m138092p() {
            return this.f154530d;
        }

        @NotNull
        /* JADX INFO: renamed from: q */
        public final List<fg1> m138093q() {
            return this.f154543q;
        }

        @NotNull
        /* JADX INFO: renamed from: r */
        public final InterfaceC21605fg m138094r() {
            return this.f154538l;
        }

        /* JADX INFO: renamed from: s */
        public final int m138095s() {
            return this.f154548v;
        }

        /* JADX INFO: renamed from: t */
        public final boolean m138096t() {
            return this.f154532f;
        }

        @NotNull
        /* JADX INFO: renamed from: u */
        public final SocketFactory m138097u() {
            return this.f154539m;
        }

        @Nullable
        /* JADX INFO: renamed from: v */
        public final SSLSocketFactory m138098v() {
            return this.f154540n;
        }

        /* JADX INFO: renamed from: w */
        public final int m138099w() {
            return this.f154549w;
        }

        @Nullable
        /* JADX INFO: renamed from: x */
        public final X509TrustManager m138100x() {
            return this.f154541o;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k81$b */
    public static final class C21914b {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static List m138101a() {
            return k81.f154500B;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public static List m138102b() {
            return k81.f154499A;
        }
    }

    public k81() {
        this(new C21913a());
    }

    public k81(@NotNull C21913a builder) throws NoSuchAlgorithmException, KeyStoreException {
        Intrinsics.m151744j(builder, "builder");
        this.f154502b = builder.m138085i();
        this.f154503c = builder.m138082f();
        this.f154504d = v12.m141854b(builder.m138091o());
        this.f154505e = v12.m141854b(builder.m138092p());
        this.f154506f = builder.m138087k();
        this.f154507g = builder.m138096t();
        this.f154508h = builder.m138077b();
        this.f154509i = builder.m138088l();
        this.f154510j = builder.m138089m();
        this.f154511k = builder.m138084h();
        this.f154512l = builder.m138086j();
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.f154513m = proxySelector == null ? a81.f149832a : proxySelector;
        this.f154514n = builder.m138094r();
        this.f154515o = builder.m138097u();
        List<C21622fp> listM138083g = builder.m138083g();
        this.f154518r = listM138083g;
        this.f154519s = builder.m138093q();
        this.f154520t = builder.m138090n();
        this.f154523w = builder.m138081e();
        this.f154524x = builder.m138095s();
        this.f154525y = builder.m138099w();
        this.f154526z = new hm1();
        if ((listM138083g instanceof Collection) && listM138083g.isEmpty()) {
            this.f154516p = null;
            this.f154522v = null;
            this.f154517q = null;
            this.f154521u = C21282am.f149990c;
        } else {
            Iterator<T> it = listM138083g.iterator();
            while (it.hasNext()) {
                if (((C21622fp) it.next()).m136256a()) {
                    if (builder.m138098v() != null) {
                        this.f154516p = builder.m138098v();
                        AbstractC22898zl abstractC22898zlM138079c = builder.m138079c();
                        Intrinsics.m151741g(abstractC22898zlM138079c);
                        this.f154522v = abstractC22898zlM138079c;
                        X509TrustManager x509TrustManagerM138100x = builder.m138100x();
                        Intrinsics.m151741g(x509TrustManagerM138100x);
                        this.f154517q = x509TrustManagerM138100x;
                        C21282am c21282amM138080d = builder.m138080d();
                        Intrinsics.m151741g(abstractC22898zlM138079c);
                        this.f154521u = c21282amM138080d.m134015a(abstractC22898zlM138079c);
                    } else {
                        int i3 = qb1.f157239c;
                        qb1.C22308a.m140023a().getClass();
                        X509TrustManager x509TrustManagerM140022c = qb1.m140022c();
                        this.f154517q = x509TrustManagerM140022c;
                        qb1 qb1VarM140023a = qb1.C22308a.m140023a();
                        Intrinsics.m151741g(x509TrustManagerM140022c);
                        qb1VarM140023a.getClass();
                        this.f154516p = qb1.m140021c(x509TrustManagerM140022c);
                        Intrinsics.m151741g(x509TrustManagerM140022c);
                        AbstractC22898zl abstractC22898zlM143592a = AbstractC22898zl.a.m143592a(x509TrustManagerM140022c);
                        this.f154522v = abstractC22898zlM143592a;
                        C21282am c21282amM138080d2 = builder.m138080d();
                        Intrinsics.m151741g(abstractC22898zlM143592a);
                        this.f154521u = c21282amM138080d2.m134015a(abstractC22898zlM143592a);
                    }
                }
            }
            this.f154516p = null;
            this.f154522v = null;
            this.f154517q = null;
            this.f154521u = C21282am.f149990c;
        }
        m138050y();
    }

    /* JADX INFO: renamed from: y */
    private final void m138050y() {
        List<yk0> list = this.f154504d;
        Intrinsics.m151742h(list, "null cannot be cast to non-null type kotlin.collections.List<com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f154504d).toString());
        }
        List<yk0> list2 = this.f154505e;
        Intrinsics.m151742h(list2, "null cannot be cast to non-null type kotlin.collections.List<com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f154505e).toString());
        }
        List<C21622fp> list3 = this.f154518r;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((C21622fp) it.next()).m136256a()) {
                    if (this.f154516p == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f154522v == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f154517q == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f154516p != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f154522v != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f154517q != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!Intrinsics.m151739e(this.f154521u, C21282am.f149990c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21803il.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public final oh1 mo137537a(@NotNull lj1 request) {
        Intrinsics.m151744j(request, "request");
        return new oh1(this, request, false);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC21605fg m138051c() {
        return this.f154508h;
    }

    @NotNull
    public final Object clone() {
        return super.clone();
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: d */
    public final C21282am m138052d() {
        return this.f154521u;
    }

    @JvmName
    /* JADX INFO: renamed from: e */
    public final int m138053e() {
        return this.f154523w;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: f */
    public final C21491dp m138054f() {
        return this.f154503c;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<C21622fp> m138055g() {
        return this.f154518r;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: h */
    public final InterfaceC21562eq m138056h() {
        return this.f154511k;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: i */
    public final C22864yy m138057i() {
        return this.f154502b;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: j */
    public final s00 m138058j() {
        return this.f154512l;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: k */
    public final i20.InterfaceC21766b m138059k() {
        return this.f154506f;
    }

    @JvmName
    /* JADX INFO: renamed from: l */
    public final boolean m138060l() {
        return this.f154509i;
    }

    @JvmName
    /* JADX INFO: renamed from: m */
    public final boolean m138061m() {
        return this.f154510j;
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final hm1 m138062n() {
        return this.f154526z;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: o */
    public final j81 m138063o() {
        return this.f154520t;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: p */
    public final List<yk0> m138064p() {
        return this.f154504d;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: q */
    public final List<yk0> m138065q() {
        return this.f154505e;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: r */
    public final List<fg1> m138066r() {
        return this.f154519s;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: s */
    public final InterfaceC21605fg m138067s() {
        return this.f154514n;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: t */
    public final ProxySelector m138068t() {
        return this.f154513m;
    }

    @JvmName
    /* JADX INFO: renamed from: u */
    public final int m138069u() {
        return this.f154524x;
    }

    @JvmName
    /* JADX INFO: renamed from: v */
    public final boolean m138070v() {
        return this.f154507g;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: w */
    public final SocketFactory m138071w() {
        return this.f154515o;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: x */
    public final SSLSocketFactory m138072x() {
        SSLSocketFactory sSLSocketFactory = this.f154516p;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    @JvmName
    /* JADX INFO: renamed from: z */
    public final int m138073z() {
        return this.f154525y;
    }
}
