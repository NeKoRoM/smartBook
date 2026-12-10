package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class id0 implements n20 {

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final List<String> f153729g = v12.m141841a("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h */
    @NotNull
    private static final List<String> f153730h = v12.m141841a("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ph1 f153731a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final sh1 f153732b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final dd0 f153733c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private volatile kd0 f153734d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final fg1 f153735e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f153736f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.id0$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C21786a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ik1.C21802a m137429a(@NotNull nb0 headerBlock, @NotNull fg1 protocol) throws IOException {
            Intrinsics.m151744j(headerBlock, "headerBlock");
            Intrinsics.m151744j(protocol, "protocol");
            nb0.C22120a c22120a = new nb0.C22120a();
            int size = headerBlock.size();
            rv1 rv1VarM140511a = null;
            for (int i3 = 0; i3 < size; i3++) {
                String strM139095a = headerBlock.m139095a(i3);
                String strM139098b = headerBlock.m139098b(i3);
                if (Intrinsics.m151739e(strM139095a, ":status")) {
                    rv1VarM140511a = rv1.C22409a.m140511a("HTTP/1.1 " + strM139098b);
                } else if (!id0.f153730h.contains(strM139095a)) {
                    c22120a.m139103a(strM139095a, strM139098b);
                }
            }
            if (rv1VarM140511a != null) {
                return new ik1.C21802a().m137524a(protocol).m137521a(rv1VarM140511a.f158016b).m137529a(rv1VarM140511a.f158017c).m137528a(c22120a.m139102a());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
    }

    public id0(@NotNull k81 client, @NotNull ph1 connection, @NotNull sh1 chain, @NotNull dd0 http2Connection) {
        Intrinsics.m151744j(client, "client");
        Intrinsics.m151744j(connection, "connection");
        Intrinsics.m151744j(chain, "chain");
        Intrinsics.m151744j(http2Connection, "http2Connection");
        this.f153731a = connection;
        this.f153732b = chain;
        this.f153733c = http2Connection;
        List<fg1> listM138066r = client.m138066r();
        fg1 fg1Var = fg1.f152395h;
        this.f153735e = listM138066r.contains(fg1Var) ? fg1Var : fg1.f152394g;
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ik1.C21802a mo134336a(boolean z2) throws IOException {
        kd0 kd0Var = this.f153734d;
        Intrinsics.m151741g(kd0Var);
        ik1.C21802a c21802aM137429a = C21786a.m137429a(kd0Var.m138160s(), this.f153735e);
        if (z2 && c21802aM137429a.m137532b() == 100) {
            return null;
        }
        return c21802aM137429a;
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Sink mo134337a(@NotNull lj1 request, long j3) {
        Intrinsics.m151744j(request, "request");
        kd0 kd0Var = this.f153734d;
        Intrinsics.m151741g(kd0Var);
        return kd0Var.m138151j();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Source mo134338a(@NotNull ik1 response) {
        Intrinsics.m151744j(response, "response");
        kd0 kd0Var = this.f153734d;
        Intrinsics.m151741g(kd0Var);
        return kd0Var.m138153l();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: a */
    public final void mo134339a() throws IOException {
        kd0 kd0Var = this.f153734d;
        Intrinsics.m151741g(kd0Var);
        kd0Var.m138151j().close();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: a */
    public final void mo134340a(@NotNull lj1 request) throws IOException {
        Intrinsics.m151744j(request, "request");
        if (this.f153734d != null) {
            return;
        }
        boolean z2 = request.m138594a() != null;
        Intrinsics.m151744j(request, "request");
        nb0 nb0VarM138598d = request.m138598d();
        ArrayList arrayList = new ArrayList(nb0VarM138598d.size() + 4);
        arrayList.add(new ib0(ib0.f153696f, request.m138600f()));
        arrayList.add(new ib0(ib0.f153697g, rj1.m140351a(request.m138601g())));
        String strM138595a = request.m138595a("Host");
        if (strM138595a != null) {
            arrayList.add(new ib0(ib0.f153699i, strM138595a));
        }
        arrayList.add(new ib0(ib0.f153698h, request.m138601g().m134370k()));
        int size = nb0VarM138598d.size();
        for (int i3 = 0; i3 < size; i3++) {
            String strM139095a = nb0VarM138598d.m139095a(i3);
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            String lowerCase = strM139095a.toLowerCase(US);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (!f153729g.contains(lowerCase) || (Intrinsics.m151739e(lowerCase, "te") && Intrinsics.m151739e(nb0VarM138598d.m139098b(i3), "trailers"))) {
                arrayList.add(new ib0(lowerCase, nb0VarM138598d.m139098b(i3)));
            }
        }
        this.f153734d = this.f153733c.m135380a(arrayList, z2);
        if (this.f153736f) {
            kd0 kd0Var = this.f153734d;
            Intrinsics.m151741g(kd0Var);
            kd0Var.m138135a(g20.f152620i);
            throw new IOException("Canceled");
        }
        kd0 kd0Var2 = this.f153734d;
        Intrinsics.m151741g(kd0Var2);
        kd0.C21924c c21924cM138159r = kd0Var2.m138159r();
        long jM140737e = this.f153732b.m140737e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c21924cM138159r.timeout(jM140737e, timeUnit);
        kd0 kd0Var3 = this.f153734d;
        Intrinsics.m151741g(kd0Var3);
        kd0Var3.m138162u().timeout(this.f153732b.m140739g(), timeUnit);
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: b */
    public final long mo134342b(@NotNull ik1 response) {
        Intrinsics.m151744j(response, "response");
        if (td0.m141061a(response)) {
            return v12.m141833a(response);
        }
        return 0L;
    }

    @Override // com.yandex.mobile.ads.impl.n20
    /* JADX INFO: renamed from: b */
    public final void mo134343b() throws IOException {
        this.f153733c.flush();
    }

    @Override // com.yandex.mobile.ads.impl.n20
    @NotNull
    /* JADX INFO: renamed from: c */
    public final ph1 mo134344c() {
        return this.f153731a;
    }

    @Override // com.yandex.mobile.ads.impl.n20
    public final void cancel() {
        this.f153736f = true;
        kd0 kd0Var = this.f153734d;
        if (kd0Var != null) {
            kd0Var.m138135a(g20.f152620i);
        }
    }
}
