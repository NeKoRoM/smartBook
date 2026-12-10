package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.If */
/* JADX INFO: loaded from: classes6.dex */
public final class C20059If extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public C20234Pf f145388b;

    /* JADX INFO: renamed from: c */
    public C20234Pf[] f145389c;

    /* JADX INFO: renamed from: d */
    public String f145390d;

    public C20059If() {
        m130519b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        C20234Pf c20234Pf = this.f145388b;
        int i3 = 0;
        int iM131806a = c20234Pf != null ? C20520b.m131806a(1, c20234Pf) : 0;
        C20234Pf[] c20234PfArr = this.f145389c;
        if (c20234PfArr != null && c20234PfArr.length > 0) {
            while (true) {
                C20234Pf[] c20234PfArr2 = this.f145389c;
                if (i3 >= c20234PfArr2.length) {
                    break;
                }
                C20234Pf c20234Pf2 = c20234PfArr2[i3];
                if (c20234Pf2 != null) {
                    iM131806a += C20520b.m131806a(2, c20234Pf2);
                }
                i3++;
            }
        }
        return !this.f145390d.equals("") ? iM131806a + C20520b.m131807a(3, this.f145390d) : iM131806a;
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
                if (this.f145388b == null) {
                    this.f145388b = new C20234Pf();
                }
                c20492a.m131751a(this.f145388b);
            } else if (iM131768l == 18) {
                int iM132135a = C20657g.m132135a(c20492a, 18);
                C20234Pf[] c20234PfArr = this.f145389c;
                int length = c20234PfArr == null ? 0 : c20234PfArr.length;
                int i3 = iM132135a + length;
                C20234Pf[] c20234PfArr2 = new C20234Pf[i3];
                if (length != 0) {
                    System.arraycopy(c20234PfArr, 0, c20234PfArr2, 0, length);
                }
                while (length < i3 - 1) {
                    C20234Pf c20234Pf = new C20234Pf();
                    c20234PfArr2[length] = c20234Pf;
                    c20492a.m131751a(c20234Pf);
                    c20492a.m131768l();
                    length++;
                }
                C20234Pf c20234Pf2 = new C20234Pf();
                c20234PfArr2[length] = c20234Pf2;
                c20492a.m131751a(c20234Pf2);
                this.f145389c = c20234PfArr2;
            } else if (iM131768l == 26) {
                this.f145390d = c20492a.m131767k();
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        C20234Pf c20234Pf = this.f145388b;
        if (c20234Pf != null) {
            c20520b.m131823b(1, c20234Pf);
        }
        C20234Pf[] c20234PfArr = this.f145389c;
        if (c20234PfArr != null && c20234PfArr.length > 0) {
            int i3 = 0;
            while (true) {
                C20234Pf[] c20234PfArr2 = this.f145389c;
                if (i3 >= c20234PfArr2.length) {
                    break;
                }
                C20234Pf c20234Pf2 = c20234PfArr2[i3];
                if (c20234Pf2 != null) {
                    c20520b.m131823b(2, c20234Pf2);
                }
                i3++;
            }
        }
        if (this.f145390d.equals("")) {
            return;
        }
        c20520b.m131824b(3, this.f145390d);
    }

    /* JADX INFO: renamed from: b */
    public C20059If m130519b() {
        this.f145388b = null;
        this.f145389c = C20234Pf.m130961c();
        this.f145390d = "";
        this.f147241a = -1;
        return this;
    }
}
