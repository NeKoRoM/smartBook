package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xf */
/* JADX INFO: loaded from: classes11.dex */
public final class C20433Xf extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public byte[] f146770b;

    /* JADX INFO: renamed from: c */
    public long f146771c;

    /* JADX INFO: renamed from: d */
    public long f146772d;

    /* JADX INFO: renamed from: e */
    public int f146773e;

    public C20433Xf() {
        m131597b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131809a = C20520b.m131809a(1, this.f146770b);
        long j3 = this.f146771c;
        if (j3 != 0) {
            iM131809a += C20520b.m131816b(2, j3);
        }
        long j4 = this.f146772d;
        if (j4 != 0) {
            iM131809a += C20520b.m131816b(3, j4);
        }
        int i3 = this.f146773e;
        return i3 != 0 ? iM131809a + C20520b.m131804a(4, i3) : iM131809a;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            if (iM131768l == 0) {
                break;
            }
            if (iM131768l == 10) {
                this.f146770b = c20492a.m131756d();
            } else if (iM131768l == 16) {
                this.f146771c = c20492a.m131765i();
            } else if (iM131768l == 24) {
                this.f146772d = c20492a.m131765i();
            } else if (iM131768l == 32) {
                int iM131764h = c20492a.m131764h();
                if (iM131764h == 0 || iM131764h == 1 || iM131764h == 2) {
                    this.f146773e = iM131764h;
                }
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        c20520b.m131826b(1, this.f146770b);
        long j3 = this.f146771c;
        if (j3 != 0) {
            c20520b.m131834e(2, j3);
        }
        long j4 = this.f146772d;
        if (j4 != 0) {
            c20520b.m131834e(3, j4);
        }
        int i3 = this.f146773e;
        if (i3 != 0) {
            c20520b.m131830d(4, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public C20433Xf m131597b() {
        this.f146770b = C20657g.f147417d;
        this.f146771c = 0L;
        this.f146772d = 0L;
        this.f146773e = 0;
        this.f147241a = -1;
        return this;
    }
}
