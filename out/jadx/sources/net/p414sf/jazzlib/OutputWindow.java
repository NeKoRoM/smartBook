package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes3.dex */
class OutputWindow {

    /* JADX INFO: renamed from: a */
    private final int f183895a = 32768;

    /* JADX INFO: renamed from: b */
    private final int f183896b = 32767;

    /* JADX INFO: renamed from: c */
    private final byte[] f183897c = new byte[32768];

    /* JADX INFO: renamed from: d */
    private int f183898d = 0;

    /* JADX INFO: renamed from: e */
    private int f183899e = 0;

    OutputWindow() {
    }

    /* JADX INFO: renamed from: g */
    private final void m161664g(int i3, int i4, int i5) {
        while (true) {
            int i6 = i4 - 1;
            if (i4 <= 0) {
                return;
            }
            byte[] bArr = this.f183897c;
            int i7 = this.f183898d;
            int i8 = i7 + 1;
            this.f183898d = i8;
            bArr[i7] = bArr[i3];
            this.f183898d = i8 & 32767;
            i3 = (i3 + 1) & 32767;
            i4 = i6;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m161665a(byte[] bArr, int i3, int i4) {
        int i5;
        int i6 = this.f183898d;
        int i7 = this.f183899e;
        if (i4 > i7) {
            i4 = i7;
        } else {
            i6 = ((i6 - i7) + i4) & 32767;
        }
        int i8 = i4 - i6;
        if (i8 > 0) {
            System.arraycopy(this.f183897c, 32768 - i8, bArr, i3, i8);
            i3 += i8;
            i5 = i6;
        } else {
            i5 = i4;
        }
        System.arraycopy(this.f183897c, i6 - i5, bArr, i3, i5);
        int i9 = this.f183899e - i4;
        this.f183899e = i9;
        if (i9 >= 0) {
            return i4;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: b */
    public int m161666b(StreamManipulator streamManipulator, int i3) {
        int iM161680a;
        int iMin = Math.min(Math.min(i3, 32768 - this.f183899e), streamManipulator.m161683d());
        int i4 = this.f183898d;
        int i5 = 32768 - i4;
        if (iMin > i5) {
            iM161680a = streamManipulator.m161680a(this.f183897c, i4, i5);
            if (iM161680a == i5) {
                iM161680a += streamManipulator.m161680a(this.f183897c, 0, iMin - i5);
            }
        } else {
            iM161680a = streamManipulator.m161680a(this.f183897c, i4, iMin);
        }
        this.f183898d = (this.f183898d + iM161680a) & 32767;
        this.f183899e += iM161680a;
        return iM161680a;
    }

    /* JADX INFO: renamed from: c */
    public int m161667c() {
        return this.f183899e;
    }

    /* JADX INFO: renamed from: d */
    public int m161668d() {
        return 32768 - this.f183899e;
    }

    /* JADX INFO: renamed from: e */
    public void m161669e(int i3, int i4) {
        int i5 = this.f183899e + i3;
        this.f183899e = i5;
        if (i5 > 32768) {
            throw new IllegalStateException("Window full");
        }
        int i6 = this.f183898d;
        int i7 = (i6 - i4) & 32767;
        int i8 = 32768 - i3;
        if (i7 > i8 || i6 >= i8) {
            m161664g(i7, i3, i4);
            return;
        }
        if (i3 <= i4) {
            byte[] bArr = this.f183897c;
            System.arraycopy(bArr, i7, bArr, i6, i3);
            this.f183898d += i3;
            return;
        }
        while (true) {
            int i9 = i3 - 1;
            if (i3 <= 0) {
                return;
            }
            byte[] bArr2 = this.f183897c;
            int i10 = this.f183898d;
            this.f183898d = i10 + 1;
            bArr2[i10] = bArr2[i7];
            i3 = i9;
            i7++;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m161670f() {
        this.f183898d = 0;
        this.f183899e = 0;
    }

    /* JADX INFO: renamed from: h */
    public void m161671h(int i3) {
        int i4 = this.f183899e;
        this.f183899e = i4 + 1;
        if (i4 == 32768) {
            throw new IllegalStateException("Window full");
        }
        byte[] bArr = this.f183897c;
        int i5 = this.f183898d;
        int i6 = i5 + 1;
        this.f183898d = i6;
        bArr[i5] = (byte) i3;
        this.f183898d = i6 & 32767;
    }
}
