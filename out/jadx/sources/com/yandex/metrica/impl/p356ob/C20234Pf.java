package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pf */
/* JADX INFO: loaded from: classes13.dex */
public final class C20234Pf extends AbstractC20603e {

    /* JADX INFO: renamed from: h */
    private static volatile C20234Pf[] f145912h;

    /* JADX INFO: renamed from: b */
    public String f145913b;

    /* JADX INFO: renamed from: c */
    public int f145914c;

    /* JADX INFO: renamed from: d */
    public long f145915d;

    /* JADX INFO: renamed from: e */
    public String f145916e;

    /* JADX INFO: renamed from: f */
    public int f145917f;

    /* JADX INFO: renamed from: g */
    public C20209Of[] f145918g;

    public C20234Pf() {
        m130962b();
    }

    /* JADX INFO: renamed from: c */
    public static C20234Pf[] m130961c() {
        if (f145912h == null) {
            synchronized (C20548c.f147122a) {
                try {
                    if (f145912h == null) {
                        f145912h = new C20234Pf[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f145912h;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131807a = C20520b.m131807a(1, this.f145913b) + C20520b.m131815b(2, this.f145914c);
        long j3 = this.f145915d;
        int iM131817c = iM131807a + C20520b.m131817c(3) + C20520b.m131810a((j3 >> 63) ^ (j3 << 1));
        if (!this.f145916e.equals("")) {
            iM131817c += C20520b.m131807a(4, this.f145916e);
        }
        int i3 = this.f145917f;
        if (i3 != 0) {
            iM131817c += C20520b.m131818c(5, i3);
        }
        C20209Of[] c20209OfArr = this.f145918g;
        if (c20209OfArr != null && c20209OfArr.length > 0) {
            int i4 = 0;
            while (true) {
                C20209Of[] c20209OfArr2 = this.f145918g;
                if (i4 >= c20209OfArr2.length) {
                    break;
                }
                C20209Of c20209Of = c20209OfArr2[i4];
                if (c20209Of != null) {
                    iM131817c += C20520b.m131806a(6, c20209Of);
                }
                i4++;
            }
        }
        return iM131817c;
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
                this.f145913b = c20492a.m131767k();
            } else if (iM131768l == 16) {
                this.f145914c = c20492a.m131766j();
            } else if (iM131768l == 24) {
                long jM131765i = c20492a.m131765i();
                this.f145915d = (-(jM131765i & 1)) ^ (jM131765i >>> 1);
            } else if (iM131768l == 34) {
                this.f145916e = c20492a.m131767k();
            } else if (iM131768l == 40) {
                this.f145917f = c20492a.m131764h();
            } else if (iM131768l == 50) {
                int iM132135a = C20657g.m132135a(c20492a, 50);
                C20209Of[] c20209OfArr = this.f145918g;
                int length = c20209OfArr == null ? 0 : c20209OfArr.length;
                int i3 = iM132135a + length;
                C20209Of[] c20209OfArr2 = new C20209Of[i3];
                if (length != 0) {
                    System.arraycopy(c20209OfArr, 0, c20209OfArr2, 0, length);
                }
                while (length < i3 - 1) {
                    C20209Of c20209Of = new C20209Of();
                    c20209OfArr2[length] = c20209Of;
                    c20492a.m131751a(c20209Of);
                    c20492a.m131768l();
                    length++;
                }
                C20209Of c20209Of2 = new C20209Of();
                c20209OfArr2[length] = c20209Of2;
                c20492a.m131751a(c20209Of2);
                this.f145918g = c20209OfArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        c20520b.m131824b(1, this.f145913b);
        c20520b.m131833e(2, this.f145914c);
        c20520b.m131831d(3, this.f145915d);
        if (!this.f145916e.equals("")) {
            c20520b.m131824b(4, this.f145916e);
        }
        int i3 = this.f145917f;
        if (i3 != 0) {
            c20520b.m131835f(5, i3);
        }
        C20209Of[] c20209OfArr = this.f145918g;
        if (c20209OfArr == null || c20209OfArr.length <= 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            C20209Of[] c20209OfArr2 = this.f145918g;
            if (i4 >= c20209OfArr2.length) {
                return;
            }
            C20209Of c20209Of = c20209OfArr2[i4];
            if (c20209Of != null) {
                c20520b.m131823b(6, c20209Of);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20234Pf m130962b() {
        this.f145913b = "";
        this.f145914c = 0;
        this.f145915d = 0L;
        this.f145916e = "";
        this.f145917f = 0;
        this.f145918g = C20209Of.m130875c();
        this.f147241a = -1;
        return this;
    }
}
