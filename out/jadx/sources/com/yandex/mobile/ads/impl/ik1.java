package com.yandex.mobile.ads.impl;

import java.io.Closeable;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class ik1 implements Closeable {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lj1 f153808b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final fg1 f153809c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f153810d;

    /* JADX INFO: renamed from: e */
    private final int f153811e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final fb0 f153812f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final nb0 f153813g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final mk1 f153814h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final ik1 f153815i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final ik1 f153816j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private final ik1 f153817k;

    /* JADX INFO: renamed from: l */
    private final long f153818l;

    /* JADX INFO: renamed from: m */
    private final long f153819m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private final m20 f153820n;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ik1$a */
    /* JADX INFO: loaded from: classes5.dex */
    @SourceDebugExtension
    public static class C21802a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private lj1 f153821a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private fg1 f153822b;

        /* JADX INFO: renamed from: c */
        private int f153823c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private String f153824d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private fb0 f153825e;

        /* JADX INFO: renamed from: f */
        @NotNull
        private nb0.C22120a f153826f;

        /* JADX INFO: renamed from: g */
        @Nullable
        private mk1 f153827g;

        /* JADX INFO: renamed from: h */
        @Nullable
        private ik1 f153828h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private ik1 f153829i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private ik1 f153830j;

        /* JADX INFO: renamed from: k */
        private long f153831k;

        /* JADX INFO: renamed from: l */
        private long f153832l;

        /* JADX INFO: renamed from: m */
        @Nullable
        private m20 f153833m;

        public C21802a() {
            this.f153823c = -1;
            this.f153826f = new nb0.C22120a();
        }

        public C21802a(@NotNull ik1 response) {
            Intrinsics.m151744j(response, "response");
            this.f153823c = -1;
            this.f153821a = response.m137518o();
            this.f153822b = response.m137516m();
            this.f153823c = response.m137507d();
            this.f153824d = response.m137512i();
            this.f153825e = response.m137509f();
            this.f153826f = response.m137510g().m139097b();
            this.f153827g = response.m137504a();
            this.f153828h = response.m137513j();
            this.f153829i = response.m137505b();
            this.f153830j = response.m137515l();
            this.f153831k = response.m137519p();
            this.f153832l = response.m137517n();
            this.f153833m = response.m137508e();
        }

        /* JADX INFO: renamed from: a */
        private static void m137520a(ik1 ik1Var, String str) {
            if (ik1Var != null) {
                if (ik1Var.m137504a() != null) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (ik1Var.m137513j() != null) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (ik1Var.m137505b() != null) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (ik1Var.m137515l() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137521a(int i3) {
            this.f153823c = i3;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137522a(long j3) {
            this.f153832l = j3;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137523a(@Nullable fb0 fb0Var) {
            this.f153825e = fb0Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137524a(@NotNull fg1 protocol) {
            Intrinsics.m151744j(protocol, "protocol");
            this.f153822b = protocol;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137525a(@Nullable ik1 ik1Var) {
            m137520a(ik1Var, "cacheResponse");
            this.f153829i = ik1Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137526a(@NotNull lj1 request) {
            Intrinsics.m151744j(request, "request");
            this.f153821a = request;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137527a(@Nullable mk1 mk1Var) {
            this.f153827g = mk1Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137528a(@NotNull nb0 headers) {
            Intrinsics.m151744j(headers, "headers");
            this.f153826f = headers.m139097b();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21802a m137529a(@NotNull String message) {
            Intrinsics.m151744j(message, "message");
            this.f153824d = message;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final ik1 m137530a() {
            int i3 = this.f153823c;
            if (i3 < 0) {
                throw new IllegalStateException(("code < 0: " + i3).toString());
            }
            lj1 lj1Var = this.f153821a;
            if (lj1Var == null) {
                throw new IllegalStateException("request == null");
            }
            fg1 fg1Var = this.f153822b;
            if (fg1Var == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f153824d;
            if (str != null) {
                return new ik1(lj1Var, fg1Var, str, i3, this.f153825e, this.f153826f.m139102a(), this.f153827g, this.f153828h, this.f153829i, this.f153830j, this.f153831k, this.f153832l, this.f153833m);
            }
            throw new IllegalStateException("message == null");
        }

        /* JADX INFO: renamed from: a */
        public final void m137531a(@NotNull m20 deferredTrailers) {
            Intrinsics.m151744j(deferredTrailers, "deferredTrailers");
            this.f153833m = deferredTrailers;
        }

        /* JADX INFO: renamed from: b */
        public final int m137532b() {
            return this.f153823c;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21802a m137533b(long j3) {
            this.f153831k = j3;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21802a m137534b(@Nullable ik1 ik1Var) {
            m137520a(ik1Var, "networkResponse");
            this.f153828h = ik1Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21802a m137535c() {
            Intrinsics.m151744j("Proxy-Authenticate", "name");
            Intrinsics.m151744j("OkHttp-Preemptive", "value");
            nb0.C22120a c22120a = this.f153826f;
            c22120a.getClass();
            Intrinsics.m151744j("Proxy-Authenticate", "name");
            Intrinsics.m151744j("OkHttp-Preemptive", "value");
            nb0.C22121b.m139109b("Proxy-Authenticate");
            nb0.C22121b.m139110b("OkHttp-Preemptive", "Proxy-Authenticate");
            c22120a.m139101a("Proxy-Authenticate");
            c22120a.m139103a("Proxy-Authenticate", "OkHttp-Preemptive");
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C21802a m137536c(@Nullable ik1 ik1Var) {
            if (ik1Var.m137504a() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
            this.f153830j = ik1Var;
            return this;
        }
    }

    public ik1(@NotNull lj1 request, @NotNull fg1 protocol, @NotNull String message, int i3, @Nullable fb0 fb0Var, @NotNull nb0 headers, @Nullable mk1 mk1Var, @Nullable ik1 ik1Var, @Nullable ik1 ik1Var2, @Nullable ik1 ik1Var3, long j3, long j4, @Nullable m20 m20Var) {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(protocol, "protocol");
        Intrinsics.m151744j(message, "message");
        Intrinsics.m151744j(headers, "headers");
        this.f153808b = request;
        this.f153809c = protocol;
        this.f153810d = message;
        this.f153811e = i3;
        this.f153812f = fb0Var;
        this.f153813g = headers;
        this.f153814h = mk1Var;
        this.f153815i = ik1Var;
        this.f153816j = ik1Var2;
        this.f153817k = ik1Var3;
        this.f153818l = j3;
        this.f153819m = j4;
        this.f153820n = m20Var;
    }

    /* JADX INFO: renamed from: a */
    public static String m137503a(ik1 ik1Var, String name) {
        ik1Var.getClass();
        Intrinsics.m151744j(name, "name");
        String strM139096a = ik1Var.f153813g.m139096a(name);
        if (strM139096a == null) {
            return null;
        }
        return strM139096a;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: a */
    public final mk1 m137504a() {
        return this.f153814h;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: b */
    public final ik1 m137505b() {
        return this.f153816j;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<C21353bm> m137506c() {
        String str;
        nb0 nb0Var = this.f153813g;
        int i3 = this.f153811e;
        if (i3 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i3 != 407) {
                return CollectionsKt.m151042n();
            }
            str = "Proxy-Authenticate";
        }
        return td0.m141058a(nb0Var, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        mk1 mk1Var = this.f153814h;
        if (mk1Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        v12.m141843a((Closeable) mk1Var.mo138617c());
    }

    @JvmName
    /* JADX INFO: renamed from: d */
    public final int m137507d() {
        return this.f153811e;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: e */
    public final m20 m137508e() {
        return this.f153820n;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: f */
    public final fb0 m137509f() {
        return this.f153812f;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: g */
    public final nb0 m137510g() {
        return this.f153813g;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m137511h() {
        int i3 = this.f153811e;
        return 200 <= i3 && i3 < 300;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: i */
    public final String m137512i() {
        return this.f153810d;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: j */
    public final ik1 m137513j() {
        return this.f153815i;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final C21802a m137514k() {
        return new C21802a(this);
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: l */
    public final ik1 m137515l() {
        return this.f153817k;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: m */
    public final fg1 m137516m() {
        return this.f153809c;
    }

    @JvmName
    /* JADX INFO: renamed from: n */
    public final long m137517n() {
        return this.f153819m;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: o */
    public final lj1 m137518o() {
        return this.f153808b;
    }

    @JvmName
    /* JADX INFO: renamed from: p */
    public final long m137519p() {
        return this.f153818l;
    }

    @NotNull
    public final String toString() {
        return "Response{protocol=" + this.f153809c + ", code=" + this.f153811e + ", message=" + this.f153810d + ", url=" + this.f153808b.m138601g() + "}";
    }
}
