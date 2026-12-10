package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.core.network.model.HttpRequest;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C22620v9 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s00 f159814a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final SocketFactory f159815b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final SSLSocketFactory f159816c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final HostnameVerifier f159817d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final C21282am f159818e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final InterfaceC21605fg f159819f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final Proxy f159820g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final ProxySelector f159821h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final be0 f159822i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final List<fg1> f159823j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final List<C21622fp> f159824k;

    public C22620v9(@NotNull String uriHost, int i3, @NotNull s00 dns, @NotNull SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable j81 j81Var, @Nullable C21282am c21282am, @NotNull InterfaceC21605fg proxyAuthenticator, @NotNull List protocols, @NotNull List connectionSpecs, @NotNull ProxySelector proxySelector) {
        Intrinsics.m151744j(uriHost, "uriHost");
        Intrinsics.m151744j(dns, "dns");
        Intrinsics.m151744j(socketFactory, "socketFactory");
        Intrinsics.m151744j(proxyAuthenticator, "proxyAuthenticator");
        Intrinsics.m151744j(protocols, "protocols");
        Intrinsics.m151744j(connectionSpecs, "connectionSpecs");
        Intrinsics.m151744j(proxySelector, "proxySelector");
        this.f159814a = dns;
        this.f159815b = socketFactory;
        this.f159816c = sSLSocketFactory;
        this.f159817d = j81Var;
        this.f159818e = c21282am;
        this.f159819f = proxyAuthenticator;
        this.f159820g = null;
        this.f159821h = proxySelector;
        this.f159822i = new be0.C21333a().m134381c(sSLSocketFactory != null ? HttpRequest.DEFAULT_SCHEME : "http").m134377b(uriHost).m134373a(i3).m134375a();
        this.f159823j = v12.m141854b(protocols);
        this.f159824k = v12.m141854b(connectionSpecs);
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C21282am m141953a() {
        return this.f159818e;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141954a(@NotNull C22620v9 that) {
        Intrinsics.m151744j(that, "that");
        return Intrinsics.m151739e(this.f159814a, that.f159814a) && Intrinsics.m151739e(this.f159819f, that.f159819f) && Intrinsics.m151739e(this.f159823j, that.f159823j) && Intrinsics.m151739e(this.f159824k, that.f159824k) && Intrinsics.m151739e(this.f159821h, that.f159821h) && Intrinsics.m151739e(this.f159820g, that.f159820g) && Intrinsics.m151739e(this.f159816c, that.f159816c) && Intrinsics.m151739e(this.f159817d, that.f159817d) && Intrinsics.m151739e(this.f159818e, that.f159818e) && this.f159822i.m134368i() == that.f159822i.m134368i();
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C21622fp> m141955b() {
        return this.f159824k;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: c */
    public final s00 m141956c() {
        return this.f159814a;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: d */
    public final HostnameVerifier m141957d() {
        return this.f159817d;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<fg1> m141958e() {
        return this.f159823j;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof C22620v9) {
            C22620v9 c22620v9 = (C22620v9) obj;
            if (Intrinsics.m151739e(this.f159822i, c22620v9.f159822i) && m141954a(c22620v9)) {
                return true;
            }
        }
        return false;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: f */
    public final Proxy m141959f() {
        return this.f159820g;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: g */
    public final InterfaceC21605fg m141960g() {
        return this.f159819f;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: h */
    public final ProxySelector m141961h() {
        return this.f159821h;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f159818e) + ((Objects.hashCode(this.f159817d) + ((Objects.hashCode(this.f159816c) + ((Objects.hashCode(this.f159820g) + ((this.f159821h.hashCode() + C22677w8.m142350a(this.f159824k, C22677w8.m142350a(this.f159823j, (this.f159819f.hashCode() + ((this.f159814a.hashCode() + ((this.f159822i.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: i */
    public final SocketFactory m141962i() {
        return this.f159815b;
    }

    @JvmName
    @Nullable
    /* JADX INFO: renamed from: j */
    public final SSLSocketFactory m141963j() {
        return this.f159816c;
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: k */
    public final be0 m141964k() {
        return this.f159822i;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb;
        String str;
        String strM134366g = this.f159822i.m134366g();
        int iM134368i = this.f159822i.m134368i();
        Object obj = this.f159820g;
        if (obj != null) {
            sb = new StringBuilder();
            str = "proxy=";
        } else {
            obj = this.f159821h;
            sb = new StringBuilder();
            str = "proxySelector=";
        }
        sb.append(str);
        sb.append(obj);
        return "Address{" + strM134366g + StringUtils.PROCESS_POSTFIX_DELIMITER + iM134368i + ", " + sb.toString() + "}";
    }
}
