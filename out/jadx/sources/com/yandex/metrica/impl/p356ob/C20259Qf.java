package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qf */
/* JADX INFO: loaded from: classes13.dex */
public final class C20259Qf extends AbstractC20603e {

    /* JADX INFO: renamed from: g */
    private static volatile C20259Qf[] f145971g;

    /* JADX INFO: renamed from: b */
    public String f145972b;

    /* JADX INFO: renamed from: c */
    public String f145973c;

    /* JADX INFO: renamed from: d */
    public C20209Of[] f145974d;

    /* JADX INFO: renamed from: e */
    public C20259Qf f145975e;

    /* JADX INFO: renamed from: f */
    public C20259Qf[] f145976f;

    public C20259Qf() {
        m131023b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131807a = C20520b.m131807a(1, this.f145972b);
        if (!this.f145973c.equals("")) {
            iM131807a += C20520b.m131807a(2, this.f145973c);
        }
        C20209Of[] c20209OfArr = this.f145974d;
        int i3 = 0;
        if (c20209OfArr != null && c20209OfArr.length > 0) {
            int i4 = 0;
            while (true) {
                C20209Of[] c20209OfArr2 = this.f145974d;
                if (i4 >= c20209OfArr2.length) {
                    break;
                }
                C20209Of c20209Of = c20209OfArr2[i4];
                if (c20209Of != null) {
                    iM131807a += C20520b.m131806a(3, c20209Of);
                }
                i4++;
            }
        }
        C20259Qf c20259Qf = this.f145975e;
        if (c20259Qf != null) {
            iM131807a += C20520b.m131806a(4, c20259Qf);
        }
        C20259Qf[] c20259QfArr = this.f145976f;
        if (c20259QfArr != null && c20259QfArr.length > 0) {
            while (true) {
                C20259Qf[] c20259QfArr2 = this.f145976f;
                if (i3 >= c20259QfArr2.length) {
                    break;
                }
                C20259Qf c20259Qf2 = c20259QfArr2[i3];
                if (c20259Qf2 != null) {
                    iM131807a += C20520b.m131806a(5, c20259Qf2);
                }
                i3++;
            }
        }
        return iM131807a;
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
                this.f145972b = c20492a.m131767k();
            } else if (iM131768l == 18) {
                this.f145973c = c20492a.m131767k();
            } else if (iM131768l == 26) {
                int iM132135a = C20657g.m132135a(c20492a, 26);
                C20209Of[] c20209OfArr = this.f145974d;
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
                this.f145974d = c20209OfArr2;
            } else if (iM131768l == 34) {
                if (this.f145975e == null) {
                    this.f145975e = new C20259Qf();
                }
                c20492a.m131751a(this.f145975e);
            } else if (iM131768l == 42) {
                int iM132135a2 = C20657g.m132135a(c20492a, 42);
                C20259Qf[] c20259QfArr = this.f145976f;
                int length2 = c20259QfArr == null ? 0 : c20259QfArr.length;
                int i4 = iM132135a2 + length2;
                C20259Qf[] c20259QfArr2 = new C20259Qf[i4];
                if (length2 != 0) {
                    System.arraycopy(c20259QfArr, 0, c20259QfArr2, 0, length2);
                }
                while (length2 < i4 - 1) {
                    C20259Qf c20259Qf = new C20259Qf();
                    c20259QfArr2[length2] = c20259Qf;
                    c20492a.m131751a(c20259Qf);
                    c20492a.m131768l();
                    length2++;
                }
                C20259Qf c20259Qf2 = new C20259Qf();
                c20259QfArr2[length2] = c20259Qf2;
                c20492a.m131751a(c20259Qf2);
                this.f145976f = c20259QfArr2;
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        c20520b.m131824b(1, this.f145972b);
        if (!this.f145973c.equals("")) {
            c20520b.m131824b(2, this.f145973c);
        }
        C20209Of[] c20209OfArr = this.f145974d;
        int i3 = 0;
        if (c20209OfArr != null && c20209OfArr.length > 0) {
            int i4 = 0;
            while (true) {
                C20209Of[] c20209OfArr2 = this.f145974d;
                if (i4 >= c20209OfArr2.length) {
                    break;
                }
                C20209Of c20209Of = c20209OfArr2[i4];
                if (c20209Of != null) {
                    c20520b.m131823b(3, c20209Of);
                }
                i4++;
            }
        }
        C20259Qf c20259Qf = this.f145975e;
        if (c20259Qf != null) {
            c20520b.m131823b(4, c20259Qf);
        }
        C20259Qf[] c20259QfArr = this.f145976f;
        if (c20259QfArr == null || c20259QfArr.length <= 0) {
            return;
        }
        while (true) {
            C20259Qf[] c20259QfArr2 = this.f145976f;
            if (i3 >= c20259QfArr2.length) {
                return;
            }
            C20259Qf c20259Qf2 = c20259QfArr2[i3];
            if (c20259Qf2 != null) {
                c20520b.m131823b(5, c20259Qf2);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20259Qf m131023b() {
        this.f145972b = "";
        this.f145973c = "";
        this.f145974d = C20209Of.m130875c();
        this.f145975e = null;
        if (f145971g == null) {
            synchronized (C20548c.f147122a) {
                try {
                    if (f145971g == null) {
                        f145971g = new C20259Qf[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f145976f = f145971g;
        this.f147241a = -1;
        return this;
    }
}
