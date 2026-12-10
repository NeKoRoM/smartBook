package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lm */
/* JADX INFO: loaded from: classes.dex */
public class C20141Lm implements InterfaceC20494a1 {

    /* JADX INFO: renamed from: a */
    private volatile long f145622a;

    /* JADX INFO: renamed from: b */
    private C20053I9 f145623b;

    /* JADX INFO: renamed from: c */
    private InterfaceC20216Om f145624c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Lm$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        static C20141Lm f145625a = new C20141Lm();
    }

    private C20141Lm() {
    }

    /* JADX INFO: renamed from: c */
    public static C20141Lm m130726c() {
        return b.f145625a;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20494a1
    /* JADX INFO: renamed from: a */
    public synchronized long mo130527a() {
        return this.f145622a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130727a(long j3, @Nullable Long l2) {
        try {
            this.f145622a = (j3 - this.f145624c.mo130849a()) / 1000;
            boolean z2 = true;
            if (this.f145623b.m130487a(true)) {
                if (l2 != null) {
                    long jAbs = Math.abs(j3 - this.f145624c.mo130849a());
                    C20053I9 c20053i9 = this.f145623b;
                    if (jAbs <= TimeUnit.SECONDS.toMillis(l2.longValue())) {
                        z2 = false;
                    }
                    c20053i9.m130495c(z2);
                } else {
                    this.f145623b.m130495c(false);
                }
            }
            this.f145623b.m130512l(this.f145622a);
            this.f145623b.m130433c();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m130728b() {
        this.f145623b.m130495c(false);
        this.f145623b.m130433c();
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m130729d() {
        C20053I9 c20053i9M130924u = C20219P0.m130902i().m130924u();
        C20191Nm c20191Nm = new C20191Nm();
        this.f145623b = c20053i9M130924u;
        this.f145622a = c20053i9M130924u.m130488b(0);
        this.f145624c = c20191Nm;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m130730e() {
        return this.f145623b.m130487a(true);
    }
}
