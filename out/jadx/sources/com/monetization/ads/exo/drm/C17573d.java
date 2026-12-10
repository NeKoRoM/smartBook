package com.monetization.ads.exo.drm;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import com.yandex.mobile.ads.impl.C21572ex;
import com.yandex.mobile.ads.impl.b10;
import com.yandex.mobile.ads.impl.rr0;
import com.yandex.mobile.ads.impl.sl0;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.z02;
import java.util.Map;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C17573d implements b10 {

    /* JADX INFO: renamed from: a */
    private final Object f127439a = new Object();

    /* JADX INFO: renamed from: b */
    @GuardedBy
    private rr0.C22398d f127440b;

    /* JADX INFO: renamed from: c */
    @GuardedBy
    private C17571c f127441c;

    @RequiresApi
    /* JADX INFO: renamed from: a */
    private static C17571c m116169a(rr0.C22398d c22398d) {
        C21572ex.a aVarM136007b = new C21572ex.a().m136007b();
        Uri uri = c22398d.f157910b;
        C17594o c17594o = new C17594o(uri == null ? null : uri.toString(), c22398d.f157914f, aVarM136007b);
        z02<Map.Entry<String, String>> it = c22398d.f157911c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            c17594o.m116237a(next.getKey(), next.getValue());
        }
        C17571c c17571cM116152a = new C17571c.a().m116149a(c22398d.f157909a, C17593n.f127468e).m116150a(c22398d.f157912d).m116153b(c22398d.f157913e).m116151a(sl0.m140782a(c22398d.f157915g)).m116152a(c17594o);
        c17571cM116152a.m116147a(c22398d.m140464a());
        return c17571cM116152a;
    }

    @Override // com.yandex.mobile.ads.impl.b10
    /* JADX INFO: renamed from: a */
    public final InterfaceC17579g mo116170a(rr0 rr0Var) {
        C17571c c17571c;
        rr0Var.f157883c.getClass();
        rr0.C22398d c22398d = rr0Var.f157883c.f157933c;
        if (c22398d == null || u12.f159069a < 18) {
            return InterfaceC17579g.f127456a;
        }
        synchronized (this.f127439a) {
            try {
                if (!u12.m141302a(c22398d, this.f127440b)) {
                    this.f127440b = c22398d;
                    this.f127441c = m116169a(c22398d);
                }
                c17571c = this.f127441c;
                c17571c.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17571c;
    }
}
