package com.yandex.mobile.ads.impl;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.GzipSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yj */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C22843yj implements yk0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21562eq f161450a;

    public C22843yj(@NotNull InterfaceC21562eq cookieJar) {
        Intrinsics.m151744j(cookieJar, "cookieJar");
        this.f161450a = cookieJar;
    }

    @Override // com.yandex.mobile.ads.impl.yk0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ik1 mo134983a(@NotNull sh1 chain) throws IOException {
        boolean z2;
        mk1 mk1VarM137504a;
        Intrinsics.m151744j(chain, "chain");
        lj1 lj1VarM140741i = chain.m140741i();
        lj1VarM140741i.getClass();
        lj1.C22008a c22008a = new lj1.C22008a(lj1VarM140741i);
        oj1 oj1VarM138594a = lj1VarM140741i.m138594a();
        if (oj1VarM138594a != null) {
            ks0 ks0VarMo139172b = oj1VarM138594a.mo139172b();
            if (ks0VarMo139172b != null) {
                c22008a.m138610b("Content-Type", ks0VarMo139172b.toString());
            }
            long jMo139170a = oj1VarM138594a.mo139170a();
            if (jMo139170a != -1) {
                c22008a.m138610b("Content-Length", String.valueOf(jMo139170a));
                c22008a.m138608a("Transfer-Encoding");
            } else {
                c22008a.m138610b("Transfer-Encoding", "chunked");
                c22008a.m138608a("Content-Length");
            }
        }
        int i3 = 0;
        if (lj1VarM140741i.m138595a("Host") == null) {
            c22008a.m138610b("Host", v12.m141838a(lj1VarM140741i.m138601g(), false));
        }
        if (lj1VarM140741i.m138595a("Connection") == null) {
            c22008a.m138610b("Connection", "Keep-Alive");
        }
        if (lj1VarM140741i.m138595a("Accept-Encoding") == null && lj1VarM140741i.m138595a(Command.HTTP_HEADER_RANGE) == null) {
            c22008a.m138610b("Accept-Encoding", "gzip");
            z2 = true;
        } else {
            z2 = false;
        }
        List<C21421cq> listMo135531a = this.f161450a.mo135531a(lj1VarM140741i.m138601g());
        if (!listMo135531a.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Object obj : listMo135531a) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                C21421cq c21421cq = (C21421cq) obj;
                if (i3 > 0) {
                    sb.append("; ");
                }
                sb.append(c21421cq.m135002e());
                sb.append(C13832nb.f102278T);
                sb.append(c21421cq.m135003f());
                i3 = i4;
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "toString(...)");
            c22008a.m138610b("Cookie", string);
        }
        if (lj1VarM140741i.m138595a("User-Agent") == null) {
            c22008a.m138610b("User-Agent", "okhttp/4.9.3");
        }
        ik1 ik1VarM140732a = chain.m140732a(c22008a.m138606a());
        td0.m141059a(this.f161450a, lj1VarM140741i.m138601g(), ik1VarM140732a.m137510g());
        ik1.C21802a c21802aM137526a = new ik1.C21802a(ik1VarM140732a).m137526a(lj1VarM140741i);
        if (z2 && StringsKt.m157954A("gzip", ik1.m137503a(ik1VarM140732a, "Content-Encoding"), true) && td0.m141061a(ik1VarM140732a) && (mk1VarM137504a = ik1VarM140732a.m137504a()) != null) {
            GzipSource gzipSource = new GzipSource(mk1VarM137504a.mo138617c());
            c21802aM137526a.m137528a(ik1VarM140732a.m137510g().m139097b().m139101a("Content-Encoding").m139101a("Content-Length").m139102a());
            c21802aM137526a.m137527a(new th1(ik1.m137503a(ik1VarM140732a, "Content-Type"), -1L, Okio.buffer(gzipSource)));
        }
        return c21802aM137526a.m137530a();
    }
}
