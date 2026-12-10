package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes11.dex */
public final class ca1 {

    /* JADX INFO: renamed from: a */
    private byte[] f150862a;

    /* JADX INFO: renamed from: b */
    private int f150863b;

    /* JADX INFO: renamed from: c */
    private int f150864c;

    public ca1() {
        this.f150862a = u12.f159074f;
    }

    public ca1(int i3) {
        this.f150862a = new byte[i3];
        this.f150864c = i3;
    }

    public ca1(int i3, byte[] bArr) {
        this.f150862a = bArr;
        this.f150864c = i3;
    }

    public ca1(byte[] bArr) {
        this.f150862a = bArr;
        this.f150864c = bArr.length;
    }

    /* JADX INFO: renamed from: A */
    public final long m134752A() {
        int i3;
        int i4;
        long j3 = this.f150862a[this.f150863b];
        int i5 = 7;
        while (true) {
            if (i5 >= 0) {
                int i6 = 1 << i5;
                if ((((long) i6) & j3) == 0) {
                    if (i5 < 6) {
                        j3 &= (long) (i6 - 1);
                        i4 = 7 - i5;
                        break;
                    }
                    if (i5 == 7) {
                        i4 = 1;
                        break;
                    }
                } else {
                    i5--;
                }
            }
            i4 = 0;
            break;
        }
        if (i4 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j3);
        }
        for (i3 = 1; i3 < i4; i3++) {
            byte b3 = this.f150862a[this.f150863b + i3];
            if ((b3 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j3);
            }
            j3 = (j3 << 6) | ((long) (b3 & Utf8.REPLACEMENT_BYTE));
        }
        this.f150863b += i4;
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public final int m134753a() {
        return this.f150864c - this.f150863b;
    }

    /* JADX INFO: renamed from: a */
    public final String m134754a(int i3, Charset charset) {
        String str = new String(this.f150862a, this.f150863b, i3, charset);
        this.f150863b += i3;
        return str;
    }

    /* JADX INFO: renamed from: a */
    public final void m134755a(int i3) {
        byte[] bArr = this.f150862a;
        if (i3 > bArr.length) {
            this.f150862a = Arrays.copyOf(bArr, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134756a(int i3, byte[] bArr) {
        this.f150862a = bArr;
        this.f150864c = i3;
        this.f150863b = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m134757a(byte[] bArr) {
        int length = bArr.length;
        this.f150862a = bArr;
        this.f150864c = length;
        this.f150863b = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m134758a(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.f150862a, this.f150863b, bArr, i3, i4);
        this.f150863b += i4;
    }

    /* JADX INFO: renamed from: b */
    public final int m134759b() {
        return this.f150862a.length;
    }

    /* JADX INFO: renamed from: b */
    public final String m134760b(int i3) {
        if (i3 == 0) {
            return "";
        }
        int i4 = this.f150863b;
        int i5 = (i4 + i3) - 1;
        String strM141294a = u12.m141294a(this.f150862a, i4, (i5 >= this.f150864c || this.f150862a[i5] != 0) ? i3 : i3 - 1);
        this.f150863b += i3;
        return strM141294a;
    }

    /* JADX INFO: renamed from: c */
    public final void m134761c(int i3) {
        byte[] bArr = this.f150862a;
        if (bArr.length < i3) {
            bArr = new byte[i3];
        }
        this.f150862a = bArr;
        this.f150864c = i3;
        this.f150863b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m134762c() {
        return this.f150862a;
    }

    /* JADX INFO: renamed from: d */
    public final int m134763d() {
        return this.f150863b;
    }

    /* JADX INFO: renamed from: d */
    public final void m134764d(int i3) {
        if (i3 < 0 || i3 > this.f150862a.length) {
            throw new IllegalArgumentException();
        }
        this.f150864c = i3;
    }

    /* JADX INFO: renamed from: e */
    public final int m134765e() {
        return this.f150864c;
    }

    /* JADX INFO: renamed from: e */
    public final void m134766e(int i3) {
        if (i3 < 0 || i3 > this.f150864c) {
            throw new IllegalArgumentException();
        }
        this.f150863b = i3;
    }

    /* JADX INFO: renamed from: f */
    public final char m134767f() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        return (char) ((bArr[i3 + 1] & 255) | ((bArr[i3] & 255) << 8));
    }

    /* JADX INFO: renamed from: f */
    public final void m134768f(int i3) {
        m134766e(this.f150863b + i3);
    }

    /* JADX INFO: renamed from: g */
    public final int m134769g() {
        return this.f150862a[this.f150863b] & 255;
    }

    /* JADX INFO: renamed from: h */
    public final int m134770h() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24);
        int i5 = i3 + 3;
        int i6 = i4 | ((bArr[i3 + 2] & 255) << 8);
        this.f150863b = i3 + 4;
        return (bArr[i5] & 255) | i6;
    }

    /* JADX INFO: renamed from: i */
    public final int m134771i() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 2;
        int i5 = ((bArr[i3 + 1] & 255) << 8) | (((bArr[i3] & 255) << 24) >> 8);
        this.f150863b = i3 + 3;
        return (bArr[i4] & 255) | i5;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final String m134772j() {
        int i3 = this.f150864c;
        int i4 = this.f150863b;
        if (i3 - i4 == 0) {
            return null;
        }
        while (i4 < this.f150864c) {
            byte b3 = this.f150862a[i4];
            int i5 = u12.f159069a;
            if (b3 == 10 || b3 == 13) {
                break;
            }
            i4++;
        }
        int i6 = this.f150863b;
        if (i4 - i6 >= 3) {
            byte[] bArr = this.f150862a;
            if (bArr[i6] == -17 && bArr[i6 + 1] == -69 && bArr[i6 + 2] == -65) {
                this.f150863b = i6 + 3;
            }
        }
        byte[] bArr2 = this.f150862a;
        int i7 = this.f150863b;
        String strM141294a = u12.m141294a(bArr2, i7, i4 - i7);
        this.f150863b = i4;
        int i8 = this.f150864c;
        if (i4 == i8) {
            return strM141294a;
        }
        byte[] bArr3 = this.f150862a;
        if (bArr3[i4] == 13) {
            int i9 = i4 + 1;
            this.f150863b = i9;
            if (i9 == i8) {
                return strM141294a;
            }
        }
        int i10 = this.f150863b;
        if (bArr3[i10] == 10) {
            this.f150863b = i10 + 1;
        }
        return strM141294a;
    }

    /* JADX INFO: renamed from: k */
    public final int m134773k() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = ((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255);
        int i5 = i3 + 3;
        int i6 = i4 | ((bArr[i3 + 2] & 255) << 16);
        this.f150863b = i3 + 4;
        return ((bArr[i5] & 255) << 24) | i6;
    }

    /* JADX INFO: renamed from: l */
    public final long m134774l() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 7;
        long j3 = (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        this.f150863b = i3 + 8;
        return ((((long) bArr[i4]) & 255) << 56) | j3;
    }

    /* JADX INFO: renamed from: m */
    public final short m134775m() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 1;
        int i5 = bArr[i3] & 255;
        this.f150863b = i3 + 2;
        return (short) (((bArr[i4] & 255) << 8) | i5);
    }

    /* JADX INFO: renamed from: n */
    public final long m134776n() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 3;
        long j3 = (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16);
        this.f150863b = i3 + 4;
        return ((((long) bArr[i4]) & 255) << 24) | j3;
    }

    /* JADX INFO: renamed from: o */
    public final int m134777o() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 1;
        int i5 = bArr[i3] & 255;
        this.f150863b = i3 + 2;
        return ((bArr[i4] & 255) << 8) | i5;
    }

    /* JADX INFO: renamed from: p */
    public final long m134778p() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 7;
        long j3 = ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
        this.f150863b = i3 + 8;
        return (((long) bArr[i4]) & 255) | j3;
    }

    @Nullable
    /* JADX INFO: renamed from: q */
    public final String m134779q() {
        int i3 = this.f150864c;
        int i4 = this.f150863b;
        if (i3 - i4 == 0) {
            return null;
        }
        while (i4 < this.f150864c && this.f150862a[i4] != 0) {
            i4++;
        }
        byte[] bArr = this.f150862a;
        int i5 = this.f150863b;
        String strM141294a = u12.m141294a(bArr, i5, i4 - i5);
        this.f150863b = i4;
        if (i4 >= this.f150864c) {
            return strM141294a;
        }
        this.f150863b = i4 + 1;
        return strM141294a;
    }

    /* JADX INFO: renamed from: r */
    public final short m134780r() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 1;
        int i5 = (bArr[i3] & 255) << 8;
        this.f150863b = i3 + 2;
        return (short) ((bArr[i4] & 255) | i5);
    }

    /* JADX INFO: renamed from: s */
    public final int m134781s() {
        return (m134782t() << 21) | (m134782t() << 14) | (m134782t() << 7) | m134782t();
    }

    /* JADX INFO: renamed from: t */
    public final int m134782t() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        this.f150863b = i3 + 1;
        return bArr[i3] & 255;
    }

    /* JADX INFO: renamed from: u */
    public final int m134783u() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = (bArr[i3 + 1] & 255) | ((bArr[i3] & 255) << 8);
        this.f150863b = i3 + 4;
        return i4;
    }

    /* JADX INFO: renamed from: v */
    public final long m134784v() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 3;
        long j3 = ((((long) bArr[i3]) & 255) << 24) | ((((long) bArr[i3 + 1]) & 255) << 16) | ((((long) bArr[i3 + 2]) & 255) << 8);
        this.f150863b = i3 + 4;
        return (((long) bArr[i4]) & 255) | j3;
    }

    /* JADX INFO: renamed from: w */
    public final int m134785w() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 2;
        int i5 = ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3] & 255) << 16);
        this.f150863b = i3 + 3;
        return (bArr[i4] & 255) | i5;
    }

    /* JADX INFO: renamed from: x */
    public final int m134786x() {
        int iM134770h = m134770h();
        if (iM134770h >= 0) {
            return iM134770h;
        }
        throw new IllegalStateException(C22550uc.m141386a("Top bit not zero: ", iM134770h));
    }

    /* JADX INFO: renamed from: y */
    public final long m134787y() {
        long jM134778p = m134778p();
        if (jM134778p >= 0) {
            return jM134778p;
        }
        throw new IllegalStateException("Top bit not zero: " + jM134778p);
    }

    /* JADX INFO: renamed from: z */
    public final int m134788z() {
        byte[] bArr = this.f150862a;
        int i3 = this.f150863b;
        int i4 = i3 + 1;
        int i5 = (bArr[i3] & 255) << 8;
        this.f150863b = i3 + 2;
        return (bArr[i4] & 255) | i5;
    }
}
