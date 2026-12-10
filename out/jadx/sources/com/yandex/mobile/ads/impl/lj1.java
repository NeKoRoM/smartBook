package com.yandex.mobile.ads.impl;

import com.json.C13293am;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class lj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final be0 f155152a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f155153b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final nb0 f155154c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final oj1 f155155d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Map<Class<?>, Object> f155156e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C22253pk f155157f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lj1$a */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public static class C22008a {

        /* JADX INFO: renamed from: a */
        @Nullable
        private be0 f155158a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private String f155159b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private nb0.C22120a f155160c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private oj1 f155161d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private Map<Class<?>, Object> f155162e;

        public C22008a() {
            this.f155162e = new LinkedHashMap();
            this.f155159b = C13293am.f99294a;
            this.f155160c = new nb0.C22120a();
        }

        public C22008a(@NotNull lj1 request) {
            Intrinsics.m151744j(request, "request");
            this.f155162e = new LinkedHashMap();
            this.f155158a = request.m138601g();
            this.f155159b = request.m138600f();
            this.f155161d = request.m138594a();
            this.f155162e = request.m138597c().isEmpty() ? new LinkedHashMap<>() : MapsKt.m151205F(request.m138597c());
            this.f155160c = request.m138598d().m139097b();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22008a m138602a(@NotNull be0 url) {
            Intrinsics.m151744j(url, "url");
            this.f155158a = url;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22008a m138603a(@NotNull nb0 headers) {
            Intrinsics.m151744j(headers, "headers");
            this.f155160c = headers.m139097b();
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22008a m138604a(@NotNull String method, @Nullable oj1 oj1Var) {
            Intrinsics.m151744j(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (oj1Var == null) {
                if (vd0.m141987b(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!vd0.m141986a(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.f155159b = method;
            this.f155161d = oj1Var;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22008a m138605a(@NotNull URL url) {
            Intrinsics.m151744j(url, "url");
            String string = url.toString();
            Intrinsics.m151743i(string, "toString(...)");
            Intrinsics.m151744j(string, "<this>");
            be0 url2 = new be0.C21333a().m134374a(null, string).m134375a();
            Intrinsics.m151744j(url2, "url");
            this.f155158a = url2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final lj1 m138606a() {
            Map mapUnmodifiableMap;
            be0 be0Var = this.f155158a;
            if (be0Var == null) {
                throw new IllegalStateException("url == null");
            }
            String str = this.f155159b;
            nb0 nb0VarM139102a = this.f155160c.m139102a();
            oj1 oj1Var = this.f155161d;
            Map<Class<?>, Object> map = this.f155162e;
            byte[] bArr = v12.f159682a;
            Intrinsics.m151744j(map, "<this>");
            if (map.isEmpty()) {
                mapUnmodifiableMap = MapsKt.m151206k();
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
                Intrinsics.m151741g(mapUnmodifiableMap);
            }
            return new lj1(be0Var, str, nb0VarM139102a, oj1Var, mapUnmodifiableMap);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138607a(@NotNull C22253pk cacheControl) {
            Intrinsics.m151744j(cacheControl, "cacheControl");
            String value = cacheControl.toString();
            if (value.length() == 0) {
                Intrinsics.m151744j("Cache-Control", "name");
                this.f155160c.m139101a("Cache-Control");
                return;
            }
            Intrinsics.m151744j("Cache-Control", "name");
            Intrinsics.m151744j(value, "value");
            nb0.C22120a c22120a = this.f155160c;
            c22120a.getClass();
            Intrinsics.m151744j("Cache-Control", "name");
            Intrinsics.m151744j(value, "value");
            nb0.C22121b.m139109b("Cache-Control");
            nb0.C22121b.m139110b(value, "Cache-Control");
            c22120a.m139101a("Cache-Control");
            c22120a.m139103a("Cache-Control", value);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138608a(@NotNull String name) {
            Intrinsics.m151744j(name, "name");
            this.f155160c.m139101a(name);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m138609a(@NotNull String name, @NotNull String value) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(value, "value");
            nb0.C22120a c22120a = this.f155160c;
            c22120a.getClass();
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(value, "value");
            nb0.C22121b.m139109b(name);
            nb0.C22121b.m139110b(value, name);
            c22120a.m139103a(name, value);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C22008a m138610b(@NotNull String name, @NotNull String value) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(value, "value");
            nb0.C22120a c22120a = this.f155160c;
            c22120a.getClass();
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(value, "value");
            nb0.C22121b.m139109b(name);
            nb0.C22121b.m139110b(value, name);
            c22120a.m139101a(name);
            c22120a.m139103a(name, value);
            return this;
        }
    }

    public lj1(@NotNull be0 url, @NotNull String method, @NotNull nb0 headers, @Nullable oj1 oj1Var, @NotNull Map<Class<?>, ? extends Object> tags) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(method, "method");
        Intrinsics.m151744j(headers, "headers");
        Intrinsics.m151744j(tags, "tags");
        this.f155152a = url;
        this.f155153b = method;
        this.f155154c = headers;
        this.f155155d = oj1Var;
        this.f155156e = tags;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: a */
    public final oj1 m138594a() {
        return this.f155155d;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m138595a(@NotNull String name) {
        Intrinsics.m151744j(name, "name");
        return this.f155154c.m139096a(name);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22253pk m138596b() {
        C22253pk c22253pk = this.f155157f;
        if (c22253pk != null) {
            return c22253pk;
        }
        int i3 = C22253pk.f156763n;
        C22253pk c22253pkM139835a = C22253pk.b.m139835a(this.f155154c);
        this.f155157f = c22253pkM139835a;
        return c22253pkM139835a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<Class<?>, Object> m138597c() {
        return this.f155156e;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: d */
    public final nb0 m138598d() {
        return this.f155154c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m138599e() {
        return this.f155152a.m134367h();
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m138600f() {
        return this.f155153b;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: g */
    public final be0 m138601g() {
        return this.f155152a;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.f155153b);
        sb.append(", url=");
        sb.append(this.f155152a);
        if (this.f155154c.size() != 0) {
            sb.append(", headers=[");
            int i3 = 0;
            for (Pair<? extends String, ? extends String> pair : this.f155154c) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String str = (String) pair2.getFirst();
                String str2 = (String) pair2.getSecond();
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i3 = i4;
            }
            sb.append(']');
        }
        if (!this.f155156e.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f155156e);
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
