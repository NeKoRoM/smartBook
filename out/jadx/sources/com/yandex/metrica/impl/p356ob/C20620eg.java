package com.yandex.metrica.impl.p356ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.eg */
/* JADX INFO: loaded from: classes3.dex */
public final class C20620eg extends AbstractC20603e {

    /* JADX INFO: renamed from: b */
    public boolean f147319b;

    /* JADX INFO: renamed from: c */
    public int f147320c;

    /* JADX INFO: renamed from: d */
    public int f147321d;

    /* JADX INFO: renamed from: e */
    public int[] f147322e;

    public C20620eg() {
        m132032b();
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    protected int mo130516a() {
        int iM131808a = C20520b.m131808a(1, this.f147319b) + C20520b.m131818c(2, this.f147320c) + C20520b.m131818c(3, this.f147321d);
        int[] iArr = this.f147322e;
        if (iArr == null || iArr.length <= 0) {
            return iM131808a;
        }
        int i3 = 0;
        int iM131802a = 0;
        while (true) {
            int[] iArr2 = this.f147322e;
            if (i3 >= iArr2.length) {
                return iM131808a + iM131802a + iArr2.length;
            }
            iM131802a += C20520b.m131802a(iArr2[i3]);
            i3++;
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public AbstractC20603e mo130517a(C20492a c20492a) throws IOException {
        while (true) {
            int iM131768l = c20492a.m131768l();
            if (iM131768l == 0) {
                break;
            }
            if (iM131768l == 8) {
                this.f147319b = c20492a.m131755c();
            } else if (iM131768l == 16) {
                this.f147320c = c20492a.m131764h();
            } else if (iM131768l == 24) {
                this.f147321d = c20492a.m131764h();
            } else if (iM131768l == 32) {
                int iM132135a = C20657g.m132135a(c20492a, 32);
                int[] iArr = this.f147322e;
                int length = iArr == null ? 0 : iArr.length;
                int i3 = iM132135a + length;
                int[] iArr2 = new int[i3];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i3 - 1) {
                    iArr2[length] = c20492a.m131764h();
                    c20492a.m131768l();
                    length++;
                }
                iArr2[length] = c20492a.m131764h();
                this.f147322e = iArr2;
            } else if (iM131768l == 34) {
                int iM131754c = c20492a.m131754c(c20492a.m131764h());
                int iM131752b = c20492a.m131752b();
                int i4 = 0;
                while (c20492a.m131749a() > 0) {
                    c20492a.m131764h();
                    i4++;
                }
                c20492a.m131759e(iM131752b);
                int[] iArr3 = this.f147322e;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i5 = i4 + length2;
                int[] iArr4 = new int[i5];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i5) {
                    iArr4[length2] = c20492a.m131764h();
                    length2++;
                }
                this.f147322e = iArr4;
                c20492a.m131753b(iM131754c);
            } else if (!c20492a.m131761f(iM131768l)) {
                break;
            }
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC20603e
    /* JADX INFO: renamed from: a */
    public void mo130518a(C20520b c20520b) throws IOException {
        c20520b.m131825b(1, this.f147319b);
        c20520b.m131835f(2, this.f147320c);
        c20520b.m131835f(3, this.f147321d);
        int[] iArr = this.f147322e;
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            int[] iArr2 = this.f147322e;
            if (i3 >= iArr2.length) {
                return;
            }
            c20520b.m131830d(4, iArr2[i3]);
            i3++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C20620eg m132032b() {
        this.f147319b = false;
        this.f147320c = 0;
        this.f147321d = 0;
        this.f147322e = C20657g.f147414a;
        this.f147241a = -1;
        return this;
    }
}
