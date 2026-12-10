package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class ParsableNalUnitBitArray {

    /* JADX INFO: renamed from: a */
    private byte[] f80572a;

    /* JADX INFO: renamed from: b */
    private int f80573b;

    /* JADX INFO: renamed from: c */
    private int f80574c;

    /* JADX INFO: renamed from: d */
    private int f80575d;

    public ParsableNalUnitBitArray(byte[] bArr, int i3, int i4) {
        m73887i(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private void m73878a() {
        int i3;
        int i4 = this.f80574c;
        Assertions.m73588g(i4 >= 0 && (i4 < (i3 = this.f80573b) || (i4 == i3 && this.f80575d == 0)));
    }

    /* JADX INFO: renamed from: f */
    private int m73879f() {
        int i3 = 0;
        while (!m73883d()) {
            i3++;
        }
        return ((1 << i3) - 1) + (i3 > 0 ? m73884e(i3) : 0);
    }

    /* JADX INFO: renamed from: j */
    private boolean m73880j(int i3) {
        if (2 <= i3 && i3 < this.f80573b) {
            byte[] bArr = this.f80572a;
            if (bArr[i3] == 3 && bArr[i3 - 2] == 0 && bArr[i3 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m73881b(int i3) {
        int i4 = this.f80574c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        int i7 = (this.f80575d + i3) - (i5 * 8);
        if (i7 > 7) {
            i6++;
            i7 -= 8;
        }
        while (true) {
            i4++;
            if (i4 > i6 || i6 >= this.f80573b) {
                break;
            }
            if (m73880j(i4)) {
                i6++;
                i4 += 2;
            }
        }
        int i8 = this.f80573b;
        if (i6 >= i8) {
            return i6 == i8 && i7 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m73882c() {
        int i3 = this.f80574c;
        int i4 = this.f80575d;
        int i5 = 0;
        while (this.f80574c < this.f80573b && !m73883d()) {
            i5++;
        }
        boolean z2 = this.f80574c == this.f80573b;
        this.f80574c = i3;
        this.f80575d = i4;
        return !z2 && m73881b((i5 * 2) + 1);
    }

    /* JADX INFO: renamed from: d */
    public boolean m73883d() {
        boolean z2 = (this.f80572a[this.f80574c] & (128 >> this.f80575d)) != 0;
        m73888k();
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public int m73884e(int i3) {
        int i4;
        this.f80575d += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f80575d;
            int i6 = 2;
            if (i4 <= 8) {
                break;
            }
            int i7 = i4 - 8;
            this.f80575d = i7;
            byte[] bArr = this.f80572a;
            int i8 = this.f80574c;
            i5 |= (bArr[i8] & 255) << i7;
            if (!m73880j(i8 + 1)) {
                i6 = 1;
            }
            this.f80574c = i8 + i6;
        }
        byte[] bArr2 = this.f80572a;
        int i9 = this.f80574c;
        int i10 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i9] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f80575d = 0;
            this.f80574c = i9 + (m73880j(i9 + 1) ? 2 : 1);
        }
        m73878a();
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public int m73885g() {
        int iM73879f = m73879f();
        return (iM73879f % 2 == 0 ? -1 : 1) * ((iM73879f + 1) / 2);
    }

    /* JADX INFO: renamed from: h */
    public int m73886h() {
        return m73879f();
    }

    /* JADX INFO: renamed from: i */
    public void m73887i(byte[] bArr, int i3, int i4) {
        this.f80572a = bArr;
        this.f80574c = i3;
        this.f80573b = i4;
        this.f80575d = 0;
        m73878a();
    }

    /* JADX INFO: renamed from: k */
    public void m73888k() {
        int i3 = this.f80575d + 1;
        this.f80575d = i3;
        if (i3 == 8) {
            this.f80575d = 0;
            int i4 = this.f80574c;
            this.f80574c = i4 + (m73880j(i4 + 1) ? 2 : 1);
        }
        m73878a();
    }

    /* JADX INFO: renamed from: l */
    public void m73889l(int i3) {
        int i4 = this.f80574c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        this.f80574c = i6;
        int i7 = this.f80575d + (i3 - (i5 * 8));
        this.f80575d = i7;
        if (i7 > 7) {
            this.f80574c = i6 + 1;
            this.f80575d = i7 - 8;
        }
        while (true) {
            i4++;
            if (i4 > this.f80574c) {
                m73878a();
                return;
            } else if (m73880j(i4)) {
                this.f80574c++;
                i4 += 2;
            }
        }
    }
}
