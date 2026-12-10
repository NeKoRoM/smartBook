package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class VorbisBitArray {

    /* JADX INFO: renamed from: a */
    private final byte[] f44112a;

    /* JADX INFO: renamed from: b */
    private final int f44113b;

    /* JADX INFO: renamed from: c */
    private int f44114c;

    /* JADX INFO: renamed from: d */
    private int f44115d;

    public VorbisBitArray(byte[] bArr) {
        this.f44112a = bArr;
        this.f44113b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    private void m37328a() {
        int i3;
        int i4 = this.f44114c;
        Assertions.m32646g(i4 >= 0 && (i4 < (i3 = this.f44113b) || (i4 == i3 && this.f44115d == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m37329b() {
        return (this.f44114c * 8) + this.f44115d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m37330c() {
        boolean z2 = (((this.f44112a[this.f44114c] & 255) >> this.f44115d) & 1) == 1;
        m37332e(1);
        return z2;
    }

    /* JADX INFO: renamed from: d */
    public int m37331d(int i3) {
        int i4 = this.f44114c;
        int iMin = Math.min(i3, 8 - this.f44115d);
        int i5 = i4 + 1;
        int i6 = ((this.f44112a[i4] & 255) >> this.f44115d) & (255 >> (8 - iMin));
        while (iMin < i3) {
            i6 |= (this.f44112a[i5] & 255) << iMin;
            iMin += 8;
            i5++;
        }
        int i7 = i6 & ((-1) >>> (32 - i3));
        m37332e(i3);
        return i7;
    }

    /* JADX INFO: renamed from: e */
    public void m37332e(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f44114c + i4;
        this.f44114c = i5;
        int i6 = this.f44115d + (i3 - (i4 * 8));
        this.f44115d = i6;
        if (i6 > 7) {
            this.f44114c = i5 + 1;
            this.f44115d = i6 - 8;
        }
        m37328a();
    }
}
