package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes14.dex */
class PendingBuffer {

    /* JADX INFO: renamed from: a */
    protected byte[] f183900a;

    /* JADX INFO: renamed from: b */
    int f183901b;

    /* JADX INFO: renamed from: c */
    int f183902c;

    /* JADX INFO: renamed from: d */
    int f183903d;

    /* JADX INFO: renamed from: e */
    int f183904e;

    /* JADX INFO: renamed from: a */
    public final void m161672a() {
        int i3 = this.f183904e;
        if (i3 > 0) {
            byte[] bArr = this.f183900a;
            int i4 = this.f183902c;
            int i5 = i4 + 1;
            this.f183902c = i5;
            int i6 = this.f183903d;
            bArr[i4] = (byte) i6;
            if (i3 > 8) {
                this.f183902c = i4 + 2;
                bArr[i5] = (byte) (i6 >>> 8);
            }
        }
        this.f183903d = 0;
        this.f183904e = 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m161673b(byte[] bArr, int i3, int i4) {
        int i5 = this.f183904e;
        if (i5 >= 8) {
            byte[] bArr2 = this.f183900a;
            int i6 = this.f183902c;
            this.f183902c = i6 + 1;
            int i7 = this.f183903d;
            bArr2[i6] = (byte) i7;
            this.f183903d = i7 >>> 8;
            this.f183904e = i5 - 8;
        }
        int i8 = this.f183902c;
        int i9 = this.f183901b;
        if (i4 <= i8 - i9) {
            System.arraycopy(this.f183900a, i9, bArr, i3, i4);
            this.f183901b += i4;
            return i4;
        }
        int i10 = i8 - i9;
        System.arraycopy(this.f183900a, i9, bArr, i3, i10);
        this.f183901b = 0;
        this.f183902c = 0;
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m161674c() {
        return this.f183904e;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m161675d() {
        return this.f183902c == 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m161676e(int i3, int i4) {
        int i5 = this.f183903d;
        int i6 = this.f183904e;
        int i7 = (i3 << i6) | i5;
        this.f183903d = i7;
        int i8 = i6 + i4;
        this.f183904e = i8;
        if (i8 >= 16) {
            byte[] bArr = this.f183900a;
            int i9 = this.f183902c;
            int i10 = i9 + 1;
            this.f183902c = i10;
            bArr[i9] = (byte) i7;
            this.f183902c = i9 + 2;
            bArr[i10] = (byte) (i7 >>> 8);
            this.f183903d = i7 >>> 16;
            this.f183904e = i8 - 16;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m161677f(byte[] bArr, int i3, int i4) {
        System.arraycopy(bArr, i3, this.f183900a, this.f183902c, i4);
        this.f183902c += i4;
    }

    /* JADX INFO: renamed from: g */
    public final void m161678g(int i3) {
        byte[] bArr = this.f183900a;
        int i4 = this.f183902c;
        int i5 = i4 + 1;
        this.f183902c = i5;
        bArr[i4] = (byte) i3;
        this.f183902c = i4 + 2;
        bArr[i5] = (byte) (i3 >> 8);
    }

    /* JADX INFO: renamed from: h */
    public final void m161679h(int i3) {
        byte[] bArr = this.f183900a;
        int i4 = this.f183902c;
        int i5 = i4 + 1;
        this.f183902c = i5;
        bArr[i4] = (byte) (i3 >> 8);
        this.f183902c = i4 + 2;
        bArr[i5] = (byte) i3;
    }
}
