package com.yandex.mobile.ads.impl;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yk */
/* JADX INFO: loaded from: classes12.dex */
public final class C22844yk implements yk0 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yk$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static final ik1 m143258a(ik1 ik1Var) {
            if ((ik1Var != null ? ik1Var.m137504a() : null) == null) {
                return ik1Var;
            }
            ik1Var.getClass();
            return new ik1.C21802a(ik1Var).m137527a((mk1) null).m137530a();
        }

        /* JADX INFO: renamed from: a */
        public static final nb0 m143259a(nb0 nb0Var, nb0 nb0Var2) {
            nb0.C22120a c22120a = new nb0.C22120a();
            int size = nb0Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                String strM139095a = nb0Var.m139095a(i3);
                String strM139098b = nb0Var.m139098b(i3);
                if ((!StringsKt.m157954A("Warning", strM139095a, true) || !StringsKt.m157971R(strM139098b, "1", false, 2, null)) && (StringsKt.m157954A("Content-Length", strM139095a, true) || StringsKt.m157954A("Content-Encoding", strM139095a, true) || StringsKt.m157954A("Content-Type", strM139095a, true) || !m143260a(strM139095a) || nb0Var2.m139096a(strM139095a) == null)) {
                    c22120a.m139103a(strM139095a, strM139098b);
                }
            }
            int size2 = nb0Var2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                String strM139095a2 = nb0Var2.m139095a(i4);
                if (!StringsKt.m157954A("Content-Length", strM139095a2, true) && !StringsKt.m157954A("Content-Encoding", strM139095a2, true) && !StringsKt.m157954A("Content-Type", strM139095a2, true) && m143260a(strM139095a2)) {
                    c22120a.m139103a(strM139095a2, nb0Var2.m139098b(i4));
                }
            }
            return c22120a.m139102a();
        }

        /* JADX INFO: renamed from: a */
        private static boolean m143260a(String str) {
            return (StringsKt.m157954A("Connection", str, true) || StringsKt.m157954A("Keep-Alive", str, true) || StringsKt.m157954A("Proxy-Authenticate", str, true) || StringsKt.m157954A("Proxy-Authorization", str, true) || StringsKt.m157954A("TE", str, true) || StringsKt.m157954A("Trailers", str, true) || StringsKt.m157954A("Transfer-Encoding", str, true) || StringsKt.m157954A("Upgrade", str, true)) ? false : true;
        }
    }

    @Override // com.yandex.mobile.ads.impl.yk0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ik1 mo134983a(@NotNull sh1 chain) throws IOException {
        i20 i20VarM139452e;
        Intrinsics.m151744j(chain, "chain");
        oh1 call = chain.m140733a();
        C21350bl c21350blM134530a = new C21350bl.a(System.currentTimeMillis(), chain.m140741i()).m134530a();
        lj1 lj1VarM134529b = c21350blM134530a.m134529b();
        ik1 cachedResponse = c21350blM134530a.m134528a();
        oh1 oh1Var = call instanceof oh1 ? call : null;
        if (oh1Var == null || (i20VarM139452e = oh1Var.m139452e()) == null) {
            i20VarM139452e = i20.f153435a;
        }
        if (lj1VarM134529b == null && cachedResponse == null) {
            ik1 response = new ik1.C21802a().m137526a(chain.m140741i()).m137524a(fg1.f152392e).m137521a(PglCryptUtils.BASE64_FAILED).m137529a("Unsatisfiable Request (only-if-cached)").m137527a(v12.f159684c).m137533b(-1L).m137522a(System.currentTimeMillis()).m137530a();
            i20VarM139452e.getClass();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(response, "response");
            return response;
        }
        if (lj1VarM134529b == null) {
            Intrinsics.m151741g(cachedResponse);
            cachedResponse.getClass();
            ik1 response2 = new ik1.C21802a(cachedResponse).m137525a(a.m143258a(cachedResponse)).m137530a();
            i20VarM139452e.getClass();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(response2, "response");
            return response2;
        }
        if (cachedResponse != null) {
            i20VarM139452e.getClass();
            Intrinsics.m151744j(call, "call");
            Intrinsics.m151744j(cachedResponse, "cachedResponse");
        }
        ik1 ik1VarM140732a = chain.m140732a(lj1VarM134529b);
        if (cachedResponse != null) {
            if (ik1VarM140732a.m137507d() == 304) {
                new ik1.C21802a(cachedResponse).m137528a(a.m143259a(cachedResponse.m137510g(), ik1VarM140732a.m137510g())).m137533b(ik1VarM140732a.m137519p()).m137522a(ik1VarM140732a.m137517n()).m137525a(a.m143258a(cachedResponse)).m137534b(a.m143258a(ik1VarM140732a)).m137530a();
                mk1 mk1VarM137504a = ik1VarM140732a.m137504a();
                Intrinsics.m151741g(mk1VarM137504a);
                v12.m141843a((Closeable) mk1VarM137504a.mo138617c());
                Intrinsics.m151741g(null);
                throw null;
            }
            mk1 mk1VarM137504a2 = cachedResponse.m137504a();
            if (mk1VarM137504a2 != null) {
                v12.m141843a(mk1VarM137504a2);
            }
        }
        Intrinsics.m151741g(ik1VarM140732a);
        return new ik1.C21802a(ik1VarM140732a).m137525a(a.m143258a(cachedResponse)).m137534b(a.m143258a(ik1VarM140732a)).m137530a();
    }
}
