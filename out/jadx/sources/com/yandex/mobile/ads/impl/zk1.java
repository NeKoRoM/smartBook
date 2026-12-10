package com.yandex.mobile.ads.impl;

import com.json.C13293am;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes13.dex */
public final class zk1 implements yk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k81 f161951a;

    public zk1(@NotNull k81 client) {
        Intrinsics.m151744j(client, "client");
        this.f161951a = client;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007b, code lost:
    
        if (r1.intValue() > 0) goto L41;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final lj1 m143590a(ik1 ik1Var, m20 m20Var) throws IOException {
        String link;
        be0.C21333a c21333aM134374a;
        String strM137503a;
        ph1 ph1VarM138775f;
        gm1 gm1VarM139827k = (m20Var == null || (ph1VarM138775f = m20Var.m138775f()) == null) ? null : ph1VarM138775f.m139827k();
        int iM137507d = ik1Var.m137507d();
        String method = ik1Var.m137518o().m138600f();
        if (iM137507d != 307 && iM137507d != 308) {
            if (iM137507d == 401) {
                return this.f161951a.m138051c().mo135786a(gm1VarM139827k, ik1Var);
            }
            if (iM137507d == 421) {
                ik1Var.m137518o().getClass();
                if (m20Var == null || !m20Var.m138778i()) {
                    return null;
                }
                m20Var.m138775f().m139825i();
                return ik1Var.m137518o();
            }
            if (iM137507d == 503) {
                ik1 ik1VarM137515l = ik1Var.m137515l();
                if ((ik1VarM137515l == null || ik1VarM137515l.m137507d() != 503) && (strM137503a = ik1.m137503a(ik1Var, "Retry-After")) != null && new Regex("\\d+").m157911i(strM137503a)) {
                    Integer numValueOf = Integer.valueOf(strM137503a);
                    Intrinsics.m151743i(numValueOf, "valueOf(...)");
                    if (numValueOf.intValue() == 0) {
                        return ik1Var.m137518o();
                    }
                }
                return null;
            }
            if (iM137507d == 407) {
                Intrinsics.m151741g(gm1VarM139827k);
                if (gm1VarM139827k.m136765b().type() == Proxy.Type.HTTP) {
                    return this.f161951a.m138067s().mo135786a(gm1VarM139827k, ik1Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iM137507d == 408) {
                if (!this.f161951a.m138070v()) {
                    return null;
                }
                ik1Var.m137518o().getClass();
                ik1 ik1VarM137515l2 = ik1Var.m137515l();
                if (ik1VarM137515l2 != null && ik1VarM137515l2.m137507d() == 408) {
                    return null;
                }
                String strM137503a2 = ik1.m137503a(ik1Var, "Retry-After");
                if (strM137503a2 != null) {
                    if (new Regex("\\d+").m157911i(strM137503a2)) {
                        Integer numValueOf2 = Integer.valueOf(strM137503a2);
                        Intrinsics.m151743i(numValueOf2, "valueOf(...)");
                    }
                    return null;
                }
                return ik1Var.m137518o();
            }
            switch (iM137507d) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.f161951a.m138060l() || (link = ik1.m137503a(ik1Var, HttpHeaders.LOCATION)) == null) {
            return null;
        }
        be0 be0VarM138601g = ik1Var.m137518o().m138601g();
        be0VarM138601g.getClass();
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(link, "link");
        try {
            c21333aM134374a = new be0.C21333a().m134374a(be0VarM138601g, link);
        } catch (IllegalArgumentException unused) {
            c21333aM134374a = null;
        }
        be0 other = c21333aM134374a != null ? c21333aM134374a.m134375a() : null;
        if (other == null) {
            return null;
        }
        if (!Intrinsics.m151739e(other.m134370k(), ik1Var.m137518o().m138601g().m134370k()) && !this.f161951a.m138061m()) {
            return null;
        }
        lj1 lj1VarM137518o = ik1Var.m137518o();
        lj1VarM137518o.getClass();
        lj1.C22008a c22008a = new lj1.C22008a(lj1VarM137518o);
        if (vd0.m141986a(method)) {
            int iM137507d2 = ik1Var.m137507d();
            Intrinsics.m151744j(method, "method");
            boolean z2 = Intrinsics.m151739e(method, "PROPFIND") || iM137507d2 == 308 || iM137507d2 == 307;
            Intrinsics.m151744j(method, "method");
            if (Intrinsics.m151739e(method, "PROPFIND") || iM137507d2 == 308 || iM137507d2 == 307) {
                c22008a.m138604a(method, z2 ? ik1Var.m137518o().m138594a() : null);
            } else {
                c22008a.m138604a(C13293am.f99294a, (oj1) null);
            }
            if (!z2) {
                c22008a.m138608a("Transfer-Encoding");
                c22008a.m138608a("Content-Length");
                c22008a.m138608a("Content-Type");
            }
        }
        be0 be0VarM138601g2 = ik1Var.m137518o().m138601g();
        Intrinsics.m151744j(be0VarM138601g2, "<this>");
        Intrinsics.m151744j(other, "other");
        if (!Intrinsics.m151739e(be0VarM138601g2.m134366g(), other.m134366g()) || be0VarM138601g2.m134368i() != other.m134368i() || !Intrinsics.m151739e(be0VarM138601g2.m134370k(), other.m134370k())) {
            c22008a.m138608a(HttpHeaders.AUTHORIZATION);
        }
        return c22008a.m138602a(other).m138606a();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m143591a(IOException iOException, oh1 oh1Var, lj1 lj1Var, boolean z2) {
        if (this.f161951a.m138070v()) {
            return !(z2 && (iOException instanceof FileNotFoundException)) && !(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) : !((iOException instanceof SocketTimeoutException) && !z2)) && oh1Var.m139460m();
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.yk0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ik1 mo134983a(@NotNull sh1 chain) throws IOException {
        Intrinsics.m151744j(chain, "chain");
        lj1 lj1VarM140738f = chain.m140738f();
        oh1 oh1VarM140734b = chain.m140734b();
        List listN = CollectionsKt.m151042n();
        ik1 ik1Var = null;
        boolean z2 = true;
        int i3 = 0;
        while (true) {
            oh1VarM140734b.m139443a(lj1VarM140738f, z2);
            try {
                if (oh1VarM140734b.m139457j()) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        ik1 ik1VarM140732a = chain.m140732a(lj1VarM140738f);
                        if (ik1Var != null) {
                            ik1VarM140732a = ik1VarM140732a.m137514k().m137536c(ik1Var.m137514k().m137527a((mk1) null).m137530a()).m137530a();
                        }
                        ik1Var = ik1VarM140732a;
                        m20 m20VarM139454g = oh1VarM140734b.m139454g();
                        lj1 lj1VarM143590a = m143590a(ik1Var, m20VarM139454g);
                        if (lj1VarM143590a == null) {
                            if (m20VarM139454g != null && m20VarM139454g.m138779j()) {
                                oh1VarM140734b.m139461n();
                            }
                            oh1VarM140734b.m139446a(false);
                            return ik1Var;
                        }
                        mk1 mk1VarM137504a = ik1Var.m137504a();
                        if (mk1VarM137504a != null) {
                            v12.m141843a(mk1VarM137504a);
                        }
                        i3++;
                        if (i3 > 20) {
                            throw new ProtocolException("Too many follow-up requests: " + i3);
                        }
                        oh1VarM140734b.m139446a(true);
                        lj1VarM140738f = lj1VarM143590a;
                        z2 = true;
                    } catch (IOException e3) {
                        if (!m143591a(e3, oh1VarM140734b, lj1VarM140738f, !(e3 instanceof C21561ep))) {
                            throw v12.m141837a(e3, listN);
                        }
                        listN = CollectionsKt.m151107U0(listN, e3);
                        oh1VarM140734b.m139446a(true);
                        z2 = false;
                    }
                } catch (im1 e4) {
                    if (!m143591a(e4.m137547b(), oh1VarM140734b, lj1VarM140738f, false)) {
                        throw v12.m141837a(e4.m137545a(), listN);
                    }
                    listN = CollectionsKt.m151107U0(listN, e4.m137545a());
                    oh1VarM140734b.m139446a(true);
                    z2 = false;
                }
            } catch (Throwable th) {
                oh1VarM140734b.m139446a(true);
                throw th;
            }
        }
    }
}
