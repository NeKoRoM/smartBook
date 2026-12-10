package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pc */
/* JADX INFO: loaded from: classes3.dex */
public class C20231Pc {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20256Qc f145894a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20280Rc f145895b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20191Nm f145896c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C20355Uc f145897d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20143M f145898e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C20524b3 f145899f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C20007Gd f145900g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C19943E f145901h;

    /* JADX INFO: renamed from: i */
    private boolean f145902i;

    /* JADX INFO: renamed from: j */
    private final Runnable f145903j;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pc$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20231Pc.this.m130946b();
            C20231Pc.this.m130944c();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pc$b */
    /* JADX INFO: loaded from: classes14.dex */
    class b implements InterfaceC20412Wj {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C20330Tc f145905a;

        b(C20231Pc c20231Pc, C20330Tc c20330Tc) {
            this.f145905a = c20330Tc;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20412Wj
        /* JADX INFO: renamed from: a */
        public void mo130949a(Collection<C20387Vj> collection) {
            this.f145905a.m131356a(C21166ym.m133474a(collection));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20231Pc(@NonNull C20256Qc c20256Qc) {
        Context context = c20256Qc.f145964a.f149373a;
        C20355Uc c20355Uc = c20256Qc.f145968e;
        this(c20256Qc, new C20007Gd(context, c20355Uc == null ? null : c20355Uc.f146409m));
    }

    private C20231Pc(@NonNull C20256Qc c20256Qc, @NonNull C20007Gd c20007Gd) {
        this(c20256Qc, new C20280Rc(c20256Qc.f145964a.f149373a), new C20191Nm(), C20219P0.m130902i().m130908d(), C20219P0.m130902i().m130907c(), C20524b3.m131844a(c20256Qc.f145964a.f149373a), c20007Gd, new C20268R0.c());
    }

    C20231Pc(@NonNull C20256Qc c20256Qc, @NonNull C20280Rc c20280Rc, @NonNull C20191Nm c20191Nm, @NonNull C20143M c20143m, @NonNull C19943E c19943e, @NonNull C20524b3 c20524b3, @NonNull C20007Gd c20007Gd, @NonNull C20268R0.c cVar) {
        this.f145903j = new a();
        this.f145894a = c20256Qc;
        this.f145895b = c20280Rc;
        this.f145896c = c20191Nm;
        this.f145897d = c20256Qc.f145968e;
        this.f145898e = c20143m;
        this.f145901h = c19943e;
        this.f145899f = c20524b3;
        this.f145900g = c20007Gd;
        c20524b3.m131848a().m130977a(cVar.m131139a(c20256Qc.f145964a.f149374b, c20007Gd, c20524b3.m131848a()));
    }

    /* JADX INFO: renamed from: a */
    private void m130942a() {
        C20355Uc c20355Uc = this.f145897d;
        boolean z2 = c20355Uc != null && c20355Uc.f146405i;
        if (this.f145902i != z2) {
            this.f145902i = z2;
            if (z2) {
                m130944c();
            } else {
                this.f145894a.f145964a.f149374b.m132897a(this.f145903j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m130944c() {
        C20355Uc c20355Uc = this.f145897d;
        if (c20355Uc != null) {
            long j3 = c20355Uc.f146404h;
            if (j3 > 0) {
                this.f145894a.f145964a.f149374b.m132898a(this.f145903j, j3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130945a(@Nullable C20355Uc c20355Uc) {
        this.f145897d = c20355Uc;
        this.f145900g.m130368a(c20355Uc == null ? null : c20355Uc.f146409m);
        m130942a();
    }

    /* JADX INFO: renamed from: b */
    public void m130946b() {
        C20330Tc c20330Tc = new C20330Tc();
        this.f145896c.getClass();
        c20330Tc.m131358b(System.currentTimeMillis());
        this.f145896c.getClass();
        c20330Tc.m131352a(SystemClock.elapsedRealtime());
        this.f145900g.m130369b();
        c20330Tc.m131359b(C20470Z2.m131699a(this.f145899f.m131848a().mo130931a()));
        this.f145894a.f145965b.mo131258a(new b(this, c20330Tc));
        c20330Tc.m131353a(this.f145898e.m130741b());
        c20330Tc.m131354a(C20405Wc.a.m131560a(this.f145901h.m130198c()));
        this.f145895b.m131170a(c20330Tc);
        this.f145894a.f145966c.mo130033a();
        this.f145894a.f145967d.m133431a();
    }

    /* JADX INFO: renamed from: d */
    public void m130947d() {
        m130942a();
    }

    /* JADX INFO: renamed from: e */
    public void m130948e() {
        this.f145894a.f145964a.f149374b.m132897a(this.f145903j);
    }
}
