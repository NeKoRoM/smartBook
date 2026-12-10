package androidx.media3.container;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class ParsableNalUnitBitArray {

    /* JADX INFO: renamed from: a */
    private byte[] f40023a;

    /* JADX INFO: renamed from: b */
    private int f40024b;

    /* JADX INFO: renamed from: c */
    private int f40025c;

    /* JADX INFO: renamed from: d */
    private int f40026d;

    public ParsableNalUnitBitArray(byte[] bArr, int i3, int i4) {
        m33095i(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private void m33086a() {
        int i3;
        int i4 = this.f40025c;
        Assertions.m32646g(i4 >= 0 && (i4 < (i3 = this.f40024b) || (i4 == i3 && this.f40026d == 0)));
    }

    /* JADX INFO: renamed from: f */
    private int m33087f() {
        int i3 = 0;
        while (!m33091d()) {
            i3++;
        }
        return ((1 << i3) - 1) + (i3 > 0 ? m33092e(i3) : 0);
    }

    /* JADX INFO: renamed from: j */
    private boolean m33088j(int i3) {
        if (2 <= i3 && i3 < this.f40024b) {
            byte[] bArr = this.f40023a;
            if (bArr[i3] == 3 && bArr[i3 - 2] == 0 && bArr[i3 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m33089b(int i3) {
        int i4 = this.f40025c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        int i7 = (this.f40026d + i3) - (i5 * 8);
        if (i7 > 7) {
            i6++;
            i7 -= 8;
        }
        while (true) {
            i4++;
            if (i4 > i6 || i6 >= this.f40024b) {
                break;
            }
            if (m33088j(i4)) {
                i6++;
                i4 += 2;
            }
        }
        int i8 = this.f40024b;
        if (i6 >= i8) {
            return i6 == i8 && i7 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m33090c() {
        int i3 = this.f40025c;
        int i4 = this.f40026d;
        int i5 = 0;
        while (this.f40025c < this.f40024b && !m33091d()) {
            i5++;
        }
        boolean z2 = this.f40025c == this.f40024b;
        this.f40025c = i3;
        this.f40026d = i4;
        return !z2 && m33089b((i5 * 2) + 1);
    }

    /* JADX INFO: renamed from: d */
    public boolean m33091d() {
        boolean z2 = (this.f40023a[this.f40025c] & (128 >> this.f40026d)) != 0;
        m33096k();
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public int m33092e(int i3) {
        int i4;
        this.f40026d += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f40026d;
            int i6 = 2;
            if (i4 <= 8) {
                break;
            }
            int i7 = i4 - 8;
            this.f40026d = i7;
            byte[] bArr = this.f40023a;
            int i8 = this.f40025c;
            i5 |= (bArr[i8] & 255) << i7;
            if (!m33088j(i8 + 1)) {
                i6 = 1;
            }
            this.f40025c = i8 + i6;
        }
        byte[] bArr2 = this.f40023a;
        int i9 = this.f40025c;
        int i10 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i9] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f40026d = 0;
            this.f40025c = i9 + (m33088j(i9 + 1) ? 2 : 1);
        }
        m33086a();
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public int m33093g() {
        int iM33087f = m33087f();
        return (iM33087f % 2 == 0 ? -1 : 1) * ((iM33087f + 1) / 2);
    }

    /* JADX INFO: renamed from: h */
    public int m33094h() {
        return m33087f();
    }

    /* JADX INFO: renamed from: i */
    public void m33095i(byte[] bArr, int i3, int i4) {
        this.f40023a = bArr;
        this.f40025c = i3;
        this.f40024b = i4;
        this.f40026d = 0;
        m33086a();
    }

    /* JADX INFO: renamed from: k */
    public void m33096k() {
        int i3 = this.f40026d + 1;
        this.f40026d = i3;
        if (i3 == 8) {
            this.f40026d = 0;
            int i4 = this.f40025c;
            this.f40025c = i4 + (m33088j(i4 + 1) ? 2 : 1);
        }
        m33086a();
    }

    /* JADX INFO: renamed from: l */
    public void m33097l(int i3) {
        int i4 = this.f40025c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        this.f40025c = i6;
        int i7 = this.f40026d + (i3 - (i5 * 8));
        this.f40026d = i7;
        if (i7 > 7) {
            this.f40025c = i6 + 1;
            this.f40026d = i7 - 8;
        }
        while (true) {
            i4++;
            if (i4 > this.f40025c) {
                m33086a();
                return;
            } else if (m33088j(i4)) {
                this.f40025c++;
                i4 += 2;
            }
        }
    }
}
