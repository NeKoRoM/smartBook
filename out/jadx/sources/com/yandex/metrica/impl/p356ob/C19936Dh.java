package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dh */
/* JADX INFO: loaded from: classes6.dex */
public class C19936Dh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21188zh f144990a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20253Q9 f144991b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20270R2 f144992c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final InterfaceExecutorC21005sn f144993d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21089w.c f144994e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C21089w f144995f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C21161yh f144996g;

    /* JADX INFO: renamed from: h */
    private boolean f144997h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private C19937Di f144998i;

    /* JADX INFO: renamed from: j */
    private boolean f144999j;

    /* JADX INFO: renamed from: k */
    private long f145000k;

    /* JADX INFO: renamed from: l */
    private long f145001l;

    /* JADX INFO: renamed from: m */
    private long f145002m;

    /* JADX INFO: renamed from: n */
    private boolean f145003n;

    /* JADX INFO: renamed from: o */
    private boolean f145004o;

    /* JADX INFO: renamed from: p */
    private boolean f145005p;

    /* JADX INFO: renamed from: q */
    private final Object f145006q;

    public C19936Dh(@NonNull Context context, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this(new C21188zh(context, null, interfaceExecutorC21005sn), InterfaceC20154Ma.b.m130783a(C19961Eh.class).mo130781a(context), new C20270R2(), interfaceExecutorC21005sn, C20219P0.m130902i().m130903a());
    }

    @VisibleForTesting
    C19936Dh(@NonNull C21188zh c21188zh, @NonNull C20253Q9 c20253q9, @NonNull C20270R2 c20270r2, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21089w c21089w) {
        this.f145005p = false;
        this.f145006q = new Object();
        this.f144990a = c21188zh;
        this.f144991b = c20253q9;
        this.f144996g = new C21161yh(c20253q9, new C19886Bh(this));
        this.f144992c = c20270r2;
        this.f144993d = interfaceExecutorC21005sn;
        this.f144994e = new C19911Ch(this);
        this.f144995f = c21089w;
    }

    /* JADX INFO: renamed from: a */
    void m130182a() {
        if (this.f144997h) {
            return;
        }
        this.f144997h = true;
        if (this.f145005p) {
            this.f144990a.m133536a(this.f144996g);
        } else {
            this.f144995f.m133299a(this.f144998i.f145009c, this.f144993d, this.f144994e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130183a(@Nullable C20262Qi c20262Qi) {
        C19961Eh c19961Eh = (C19961Eh) this.f144991b.m130988b();
        this.f145002m = c19961Eh.f145077c;
        this.f145003n = c19961Eh.f145078d;
        this.f145004o = c19961Eh.f145079e;
        m130185b(c20262Qi);
    }

    /* JADX INFO: renamed from: b */
    void m130184b() {
        C19961Eh c19961Eh = (C19961Eh) this.f144991b.m130988b();
        this.f145002m = c19961Eh.f145077c;
        this.f145003n = c19961Eh.f145078d;
        this.f145004o = c19961Eh.f145079e;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX INFO: renamed from: b */
    public void m130185b(@Nullable C20262Qi c20262Qi) {
        boolean z2;
        C19937Di c19937Di;
        C19937Di c19937Di2;
        if (c20262Qi == null) {
            z2 = false;
        } else {
            z2 = true;
            if ((this.f144999j || !c20262Qi.m131054f().f148670e) && (c19937Di2 = this.f144998i) != null && c19937Di2.equals(c20262Qi.m131036K()) && this.f145000k == c20262Qi.m131027B() && this.f145001l == c20262Qi.m131064p() && !this.f144990a.m133537b(c20262Qi)) {
                z2 = false;
            }
        }
        synchronized (this.f145006q) {
            if (c20262Qi != null) {
                try {
                    this.f144999j = c20262Qi.m131054f().f148670e;
                    this.f144998i = c20262Qi.m131036K();
                    this.f145000k = c20262Qi.m131027B();
                    this.f145001l = c20262Qi.m131064p();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f144990a.m133535a(c20262Qi);
        }
        if (z2) {
            synchronized (this.f145006q) {
                try {
                    if (this.f144999j && (c19937Di = this.f144998i) != null) {
                        if (this.f145003n) {
                            if (this.f145004o) {
                                if (this.f144992c.m131143a(this.f145002m, c19937Di.f145010d, "should retry sdk collecting")) {
                                    m130182a();
                                }
                            } else if (this.f144992c.m131143a(this.f145002m, c19937Di.f145007a, "should collect sdk as usual")) {
                                m130182a();
                            }
                        } else if (this.f145000k - this.f145001l >= c19937Di.f145008b) {
                            m130182a();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
