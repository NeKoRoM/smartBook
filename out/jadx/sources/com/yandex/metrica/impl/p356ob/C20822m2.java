package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C20635f4;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m2 */
/* JADX INFO: loaded from: classes5.dex */
public class C20822m2<C extends C20635f4> extends C20246Q2<C> {

    /* JADX INFO: renamed from: e */
    private Runnable f148196e;

    /* JADX INFO: renamed from: f */
    private final InterfaceExecutorC21005sn f148197f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m2$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20822m2.this.m130983d();
        }
    }

    public C20822m2(@NonNull C c3, @NonNull InterfaceC20486Zi interfaceC20486Zi, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        super(c3, interfaceC20486Zi);
        this.f148196e = new a();
        this.f148197f = interfaceExecutorC21005sn;
    }

    @Override // com.yandex.metrica.impl.p356ob.C20246Q2
    /* JADX INFO: renamed from: c */
    void mo130982c() {
        ((C20978rn) this.f148197f).m132897a(this.f148196e);
    }

    @Override // com.yandex.metrica.impl.p356ob.C20246Q2
    /* JADX INFO: renamed from: f */
    void mo130985f() {
        super.mo130985f();
        C20756jh c20756jhM132096m = m130984e().m132096m();
        if (c20756jhM132096m.m132319G()) {
            String strM132315C = c20756jhM132096m.m132315C();
            if (TextUtils.isEmpty(strM132315C) || "-1".equals(strM132315C)) {
                return;
            }
            try {
                C20741j2 c20741j2 = new C20741j2(m130984e());
                C20269R1 c20269r1M130915l = C20219P0.m130902i().m130915l();
                if (c20269r1M130915l != null) {
                    c20269r1M130915l.m131141b(c20741j2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m132612g() {
        synchronized (this.f145925b) {
            try {
                if (!this.f145926c) {
                    mo130982c();
                    if (m130984e().m132096m().m132320H() > 0) {
                        ((C20978rn) this.f148197f).m132898a(this.f148196e, TimeUnit.SECONDS.toMillis(m130984e().m132096m().m132320H()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
