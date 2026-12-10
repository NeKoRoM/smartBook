package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.bh */
/* JADX INFO: loaded from: classes11.dex */
public final class C4214bh {

    /* JADX INFO: renamed from: a */
    private byte[] f53343a;

    /* JADX INFO: renamed from: b */
    private int f53344b;

    /* JADX INFO: renamed from: c */
    private int f53345c;

    /* JADX INFO: renamed from: d */
    private int f53346d;

    public C4214bh(byte[] bArr, int i3, int i4) {
        m46580a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private void m46577a() {
        int i3;
        int i4 = this.f53345c;
        AbstractC4198b1.m46369b(i4 >= 0 && (i4 < (i3 = this.f53344b) || (i4 == i3 && this.f53346d == 0)));
    }

    /* JADX INFO: renamed from: c */
    private boolean m46578c(int i3) {
        if (2 <= i3 && i3 < this.f53344b) {
            byte[] bArr = this.f53343a;
            if (bArr[i3] == 3 && bArr[i3 - 2] == 0 && bArr[i3 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private int m46579d() {
        int i3 = 0;
        while (!m46584c()) {
            i3++;
        }
        return ((1 << i3) - 1) + (i3 > 0 ? m46582b(i3) : 0);
    }

    /* JADX INFO: renamed from: a */
    public void m46580a(byte[] bArr, int i3, int i4) {
        this.f53343a = bArr;
        this.f53345c = i3;
        this.f53344b = i4;
        this.f53346d = 0;
        m46577a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m46581a(int i3) {
        int i4 = this.f53345c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        int i7 = (this.f53346d + i3) - (i5 * 8);
        if (i7 > 7) {
            i6++;
            i7 -= 8;
        }
        while (true) {
            int i8 = i4 + 1;
            if (i8 > i6 || i6 >= this.f53344b) {
                break;
            }
            if (m46578c(i8)) {
                i6++;
                i4 += 3;
            } else {
                i4 = i8;
            }
        }
        int i9 = this.f53344b;
        return i6 < i9 || (i6 == i9 && i7 == 0);
    }

    /* JADX INFO: renamed from: b */
    public int m46582b(int i3) {
        int i4;
        this.f53346d += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f53346d;
            int i6 = 2;
            if (i4 <= 8) {
                break;
            }
            int i7 = i4 - 8;
            this.f53346d = i7;
            byte[] bArr = this.f53343a;
            int i8 = this.f53345c;
            i5 |= (bArr[i8] & 255) << i7;
            if (!m46578c(i8 + 1)) {
                i6 = 1;
            }
            this.f53345c = i8 + i6;
        }
        byte[] bArr2 = this.f53343a;
        int i9 = this.f53345c;
        int i10 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i9] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f53346d = 0;
            this.f53345c = i9 + (m46578c(i9 + 1) ? 2 : 1);
        }
        m46577a();
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public boolean m46583b() {
        int i3 = this.f53345c;
        int i4 = this.f53346d;
        int i5 = 0;
        while (this.f53345c < this.f53344b && !m46584c()) {
            i5++;
        }
        boolean z2 = this.f53345c == this.f53344b;
        this.f53345c = i3;
        this.f53346d = i4;
        return !z2 && m46581a((i5 * 2) + 1);
    }

    /* JADX INFO: renamed from: c */
    public boolean m46584c() {
        boolean z2 = (this.f53343a[this.f53345c] & (128 >> this.f53346d)) != 0;
        m46588g();
        return z2;
    }

    /* JADX INFO: renamed from: d */
    public void m46585d(int i3) {
        int i4 = this.f53345c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        this.f53345c = i6;
        int i7 = this.f53346d + (i3 - (i5 * 8));
        this.f53346d = i7;
        if (i7 > 7) {
            this.f53345c = i6 + 1;
            this.f53346d = i7 - 8;
        }
        while (true) {
            i4++;
            if (i4 > this.f53345c) {
                m46577a();
                return;
            } else if (m46578c(i4)) {
                this.f53345c++;
                i4 += 2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public int m46586e() {
        int iM46579d = m46579d();
        return (iM46579d % 2 == 0 ? -1 : 1) * ((iM46579d + 1) / 2);
    }

    /* JADX INFO: renamed from: f */
    public int m46587f() {
        return m46579d();
    }

    /* JADX INFO: renamed from: g */
    public void m46588g() {
        int i3 = this.f53346d + 1;
        this.f53346d = i3;
        if (i3 == 8) {
            this.f53346d = 0;
            int i4 = this.f53345c;
            this.f53345c = i4 + (m46578c(i4 + 1) ? 2 : 1);
        }
        m46577a();
    }
}
