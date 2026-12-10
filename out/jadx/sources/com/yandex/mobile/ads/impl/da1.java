package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes12.dex */
public final class da1 {

    /* JADX INFO: renamed from: a */
    private byte[] f151358a;

    /* JADX INFO: renamed from: b */
    private int f151359b;

    /* JADX INFO: renamed from: c */
    private int f151360c;

    /* JADX INFO: renamed from: d */
    private int f151361d;

    public da1(byte[] bArr, int i3, int i4) {
        m135299a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    private void m135297a() {
        int i3 = this.f151360c;
        if (i3 >= 0) {
            int i4 = this.f151359b;
            if (i3 < i4) {
                return;
            }
            if (i3 == i4 && this.f151361d == 0) {
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: c */
    private boolean m135298c(int i3) {
        if (2 <= i3 && i3 < this.f151359b) {
            byte[] bArr = this.f151358a;
            if (bArr[i3] == 3 && bArr[i3 - 2] == 0 && bArr[i3 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m135299a(byte[] bArr, int i3, int i4) {
        this.f151358a = bArr;
        this.f151360c = i3;
        this.f151359b = i4;
        this.f151361d = 0;
        m135297a();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m135300a(int i3) {
        int i4 = this.f151360c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        int i7 = (this.f151361d + i3) - (i5 * 8);
        if (i7 > 7) {
            i6++;
            i7 -= 8;
        }
        while (true) {
            int i8 = i4 + 1;
            if (i8 > i6 || i6 >= this.f151359b) {
                break;
            }
            if (m135298c(i8)) {
                i6++;
                i4 += 3;
            } else {
                i4 = i8;
            }
        }
        int i9 = this.f151359b;
        return i6 < i9 || (i6 == i9 && i7 == 0);
    }

    /* JADX INFO: renamed from: b */
    public final int m135301b(int i3) {
        int i4;
        this.f151361d += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f151361d;
            int i6 = 2;
            if (i4 <= 8) {
                break;
            }
            int i7 = i4 - 8;
            this.f151361d = i7;
            byte[] bArr = this.f151358a;
            int i8 = this.f151360c;
            i5 |= (bArr[i8] & 255) << i7;
            if (!m135298c(i8 + 1)) {
                i6 = 1;
            }
            this.f151360c = i8 + i6;
        }
        byte[] bArr2 = this.f151358a;
        int i9 = this.f151360c;
        int i10 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i9] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f151361d = 0;
            this.f151360c = i9 + (m135298c(i9 + 1) ? 2 : 1);
        }
        m135297a();
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m135302b() {
        int i3 = this.f151360c;
        int i4 = this.f151361d;
        int i5 = 0;
        while (this.f151360c < this.f151359b && !m135303c()) {
            i5++;
        }
        boolean z2 = this.f151360c == this.f151359b;
        this.f151360c = i3;
        this.f151361d = i4;
        return !z2 && m135300a((i5 * 2) + 1);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m135303c() {
        boolean z2 = (this.f151358a[this.f151360c] & (128 >> this.f151361d)) != 0;
        m135307f();
        return z2;
    }

    /* JADX INFO: renamed from: d */
    public final int m135304d() {
        int i3 = 0;
        while (!m135303c()) {
            i3++;
        }
        int iM135301b = ((1 << i3) - 1) + (i3 > 0 ? m135301b(i3) : 0);
        return ((iM135301b + 1) / 2) * (iM135301b % 2 == 0 ? -1 : 1);
    }

    /* JADX INFO: renamed from: d */
    public final void m135305d(int i3) {
        int i4 = this.f151360c;
        int i5 = i3 / 8;
        int i6 = i4 + i5;
        this.f151360c = i6;
        int i7 = (i3 - (i5 * 8)) + this.f151361d;
        this.f151361d = i7;
        if (i7 > 7) {
            this.f151360c = i6 + 1;
            this.f151361d = i7 - 8;
        }
        while (true) {
            int i8 = i4 + 1;
            if (i8 > this.f151360c) {
                m135297a();
                return;
            } else if (m135298c(i8)) {
                this.f151360c++;
                i4 += 3;
            } else {
                i4 = i8;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m135306e() {
        int i3 = 0;
        while (!m135303c()) {
            i3++;
        }
        return ((1 << i3) - 1) + (i3 > 0 ? m135301b(i3) : 0);
    }

    /* JADX INFO: renamed from: f */
    public final void m135307f() {
        int i3 = this.f151361d + 1;
        this.f151361d = i3;
        if (i3 == 8) {
            this.f151361d = 0;
            int i4 = this.f151360c;
            this.f151360c = i4 + (m135298c(i4 + 1) ? 2 : 1);
        }
        m135297a();
    }
}
