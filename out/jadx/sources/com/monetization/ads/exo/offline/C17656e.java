package com.monetization.ads.exo.offline;

import androidx.annotation.Nullable;
import com.yandex.mobile.ads.impl.C21415cl;
import com.yandex.mobile.ads.impl.C21884jt;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.C22376rk;
import com.yandex.mobile.ads.impl.lm1;
import com.yandex.mobile.ads.impl.rr0;
import com.yandex.mobile.ads.impl.u12;
import com.yandex.mobile.ads.impl.ze1;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.monetization.ads.exo.offline.e */
/* JADX INFO: loaded from: classes10.dex */
public final class C17656e implements InterfaceC17655d {

    /* JADX INFO: renamed from: a */
    private final Executor f127676a;

    /* JADX INFO: renamed from: b */
    private final C21884jt f127677b;

    /* JADX INFO: renamed from: c */
    private final C22376rk f127678c;

    /* JADX INFO: renamed from: d */
    private final C21415cl f127679d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private InterfaceC17655d.a f127680e;

    /* JADX INFO: renamed from: f */
    private volatile lm1<Void, IOException> f127681f;

    /* JADX INFO: renamed from: g */
    private volatile boolean f127682g;

    /* JADX INFO: renamed from: com.monetization.ads.exo.offline.e$a */
    /* JADX INFO: loaded from: classes3.dex */
    final class a extends lm1<Void, IOException> {
        a() {
        }

        @Override // com.yandex.mobile.ads.impl.lm1
        /* JADX INFO: renamed from: b */
        protected final void mo116333b() {
            C17656e.this.f127679d.m134964b();
        }

        @Override // com.yandex.mobile.ads.impl.lm1
        /* JADX INFO: renamed from: c */
        protected final void mo116334c() throws Exception {
            C17656e.this.f127679d.m134963a();
        }
    }

    public C17656e(rr0 rr0Var, C22376rk.a aVar, Executor executor) {
        this.f127676a = (Executor) C21988le.m138527a(executor);
        C21988le.m138527a(rr0Var.f157883c);
        C21884jt c21884jtM137841a = new C21884jt.a().m137837a(rr0Var.f157883c.f157931a).m137838a(rr0Var.f157883c.f157935e).m137835a(4).m137841a();
        this.f127677b = c21884jtM137841a;
        C22376rk c22376rkM140359b = aVar.m140359b();
        this.f127678c = c22376rkM140359b;
        this.f127679d = new C21415cl(c22376rkM140359b, c21884jtM137841a, new C21415cl.a() { // from class: com.monetization.ads.exo.offline.m
            @Override // com.yandex.mobile.ads.impl.C21415cl.a
            /* JADX INFO: renamed from: a */
            public final void mo116337a(long j3, long j4, long j5) {
                this.f127686a.m116330a(j3, j4, j5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m116330a(long j3, long j4, long j5) {
        InterfaceC17655d.a aVar = this.f127680e;
        if (aVar == null) {
            return;
        }
        ((C17654c.d) aVar).m116327a(j3, j4, (j3 == -1 || j3 == 0) ? -1.0f : (j4 * 100.0f) / j3);
    }

    @Override // com.monetization.ads.exo.offline.InterfaceC17655d
    /* JADX INFO: renamed from: a */
    public final void mo116329a(@Nullable InterfaceC17655d.a aVar) throws InterruptedException, IOException {
        this.f127680e = aVar;
        this.f127681f = new a();
        boolean z2 = false;
        while (!z2) {
            try {
                if (this.f127682g) {
                    break;
                }
                this.f127676a.execute(this.f127681f);
                try {
                    this.f127681f.get();
                    z2 = true;
                } catch (ExecutionException e3) {
                    Throwable cause = e3.getCause();
                    cause.getClass();
                    if (!(cause instanceof ze1)) {
                        if (cause instanceof IOException) {
                            throw ((IOException) cause);
                        }
                        int i3 = u12.f159069a;
                        throw cause;
                    }
                }
            } catch (Throwable th) {
                this.f127681f.m138621a();
                throw th;
            }
        }
        this.f127681f.m138621a();
    }

    @Override // com.monetization.ads.exo.offline.InterfaceC17655d
    public final void cancel() {
        this.f127682g = true;
        lm1<Void, IOException> lm1Var = this.f127681f;
        if (lm1Var != null) {
            lm1Var.cancel(true);
        }
    }

    @Override // com.monetization.ads.exo.offline.InterfaceC17655d
    public final void remove() {
        this.f127678c.m140355f().mo139176a(this.f127678c.m140356g().mo141805a(this.f127677b));
    }
}
