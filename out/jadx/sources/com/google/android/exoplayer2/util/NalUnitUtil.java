package com.google.android.exoplayer2.util;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.video.ColorInfo;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class NalUnitUtil {

    /* JADX INFO: renamed from: a */
    public static final byte[] f80517a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f80518b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    private static final Object f80519c = new Object();

    /* JADX INFO: renamed from: d */
    private static int[] f80520d = new int[10];

    public static final class H265SpsData {

        /* JADX INFO: renamed from: a */
        public final int f80521a;

        /* JADX INFO: renamed from: b */
        public final boolean f80522b;

        /* JADX INFO: renamed from: c */
        public final int f80523c;

        /* JADX INFO: renamed from: d */
        public final int f80524d;

        /* JADX INFO: renamed from: e */
        public final int f80525e;

        /* JADX INFO: renamed from: f */
        public final int f80526f;

        /* JADX INFO: renamed from: g */
        public final int f80527g;

        /* JADX INFO: renamed from: h */
        public final int[] f80528h;

        /* JADX INFO: renamed from: i */
        public final int f80529i;

        /* JADX INFO: renamed from: j */
        public final int f80530j;

        /* JADX INFO: renamed from: k */
        public final int f80531k;

        /* JADX INFO: renamed from: l */
        public final int f80532l;

        /* JADX INFO: renamed from: m */
        public final float f80533m;

        /* JADX INFO: renamed from: n */
        public final int f80534n;

        /* JADX INFO: renamed from: o */
        public final int f80535o;

        /* JADX INFO: renamed from: p */
        public final int f80536p;

        public H265SpsData(int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int[] iArr, int i9, int i10, int i11, int i12, float f3, int i13, int i14, int i15) {
            this.f80521a = i3;
            this.f80522b = z2;
            this.f80523c = i4;
            this.f80524d = i5;
            this.f80525e = i6;
            this.f80526f = i7;
            this.f80527g = i8;
            this.f80528h = iArr;
            this.f80529i = i9;
            this.f80530j = i10;
            this.f80531k = i11;
            this.f80532l = i12;
            this.f80533m = f3;
            this.f80534n = i13;
            this.f80535o = i14;
            this.f80536p = i15;
        }
    }

    public static final class PpsData {

        /* JADX INFO: renamed from: a */
        public final int f80537a;

        /* JADX INFO: renamed from: b */
        public final int f80538b;

        /* JADX INFO: renamed from: c */
        public final boolean f80539c;

        public PpsData(int i3, int i4, boolean z2) {
            this.f80537a = i3;
            this.f80538b = i4;
            this.f80539c = z2;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class SpsData {

        /* JADX INFO: renamed from: a */
        public final int f80540a;

        /* JADX INFO: renamed from: b */
        public final int f80541b;

        /* JADX INFO: renamed from: c */
        public final int f80542c;

        /* JADX INFO: renamed from: d */
        public final int f80543d;

        /* JADX INFO: renamed from: e */
        public final int f80544e;

        /* JADX INFO: renamed from: f */
        public final int f80545f;

        /* JADX INFO: renamed from: g */
        public final int f80546g;

        /* JADX INFO: renamed from: h */
        public final float f80547h;

        /* JADX INFO: renamed from: i */
        public final boolean f80548i;

        /* JADX INFO: renamed from: j */
        public final boolean f80549j;

        /* JADX INFO: renamed from: k */
        public final int f80550k;

        /* JADX INFO: renamed from: l */
        public final int f80551l;

        /* JADX INFO: renamed from: m */
        public final int f80552m;

        /* JADX INFO: renamed from: n */
        public final boolean f80553n;

        /* JADX INFO: renamed from: o */
        public final int f80554o;

        /* JADX INFO: renamed from: p */
        public final int f80555p;

        /* JADX INFO: renamed from: q */
        public final int f80556q;

        public SpsData(int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f3, boolean z2, boolean z3, int i10, int i11, int i12, boolean z4, int i13, int i14, int i15) {
            this.f80540a = i3;
            this.f80541b = i4;
            this.f80542c = i5;
            this.f80543d = i6;
            this.f80544e = i7;
            this.f80545f = i8;
            this.f80546g = i9;
            this.f80547h = f3;
            this.f80548i = z2;
            this.f80549j = z3;
            this.f80550k = i10;
            this.f80551l = i11;
            this.f80552m = i12;
            this.f80553n = z4;
            this.f80554o = i13;
            this.f80555p = i14;
            this.f80556q = i15;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m73785a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: b */
    public static void m73786b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = i3 + 1;
            if (i5 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i6 = byteBuffer.get(i3) & 255;
            if (i4 == 3) {
                if (i6 == 1 && (byteBuffer.get(i5) & Ascii.f52492US) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i3 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i6 == 0) {
                i4++;
            }
            if (i6 != 0) {
                i4 = 0;
            }
            i3 = i5;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m73787c(byte[] bArr, int i3, int i4, boolean[] zArr) {
        int i5 = i4 - i3;
        Assertions.m73588g(i5 >= 0);
        if (i5 == 0) {
            return i4;
        }
        if (zArr[0]) {
            m73785a(zArr);
            return i3 - 3;
        }
        if (i5 > 1 && zArr[1] && bArr[i3] == 1) {
            m73785a(zArr);
            return i3 - 2;
        }
        if (i5 > 2 && zArr[2] && bArr[i3] == 0 && bArr[i3 + 1] == 1) {
            m73785a(zArr);
            return i3 - 1;
        }
        int i6 = i4 - 1;
        int i7 = i3 + 2;
        while (i7 < i6) {
            byte b3 = bArr[i7];
            if ((b3 & 254) == 0) {
                int i8 = i7 - 2;
                if (bArr[i8] == 0 && bArr[i7 - 1] == 0 && b3 == 1) {
                    m73785a(zArr);
                    return i8;
                }
                i7 -= 2;
            }
            i7 += 3;
        }
        zArr[0] = i5 <= 2 ? !(i5 != 2 ? !(zArr[1] && bArr[i6] == 1) : !(zArr[2] && bArr[i4 + (-2)] == 0 && bArr[i6] == 1)) : bArr[i4 + (-3)] == 0 && bArr[i4 + (-2)] == 0 && bArr[i6] == 1;
        zArr[1] = i5 <= 1 ? zArr[2] && bArr[i6] == 0 : bArr[i4 + (-2)] == 0 && bArr[i6] == 0;
        zArr[2] = bArr[i6] == 0;
        return i4;
    }

    /* JADX INFO: renamed from: d */
    private static int m73788d(byte[] bArr, int i3, int i4) {
        while (i3 < i4 - 2) {
            if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: e */
    public static int m73789e(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 126) >> 1;
    }

    /* JADX INFO: renamed from: f */
    public static int m73790f(byte[] bArr, int i3) {
        return bArr[i3 + 3] & Ascii.f52492US;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m73791g(String str, byte b3) {
        if ("video/avc".equals(str) && (b3 & Ascii.f52492US) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b3 & 126) >> 1) == 39;
    }

    /* JADX INFO: renamed from: h */
    public static H265SpsData m73792h(byte[] bArr, int i3, int i4) {
        return m73793i(bArr, i3 + 2, i4);
    }

    /* JADX INFO: renamed from: i */
    public static H265SpsData m73793i(byte[] bArr, int i3, int i4) {
        int i5;
        float f3;
        int i6;
        int i7;
        int i8;
        int iM74097i;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i3, i4);
        parsableNalUnitBitArray.m73889l(4);
        int iM73884e = parsableNalUnitBitArray.m73884e(3);
        parsableNalUnitBitArray.m73888k();
        int iM73884e2 = parsableNalUnitBitArray.m73884e(2);
        boolean zM73883d = parsableNalUnitBitArray.m73883d();
        int iM73884e3 = parsableNalUnitBitArray.m73884e(5);
        int i9 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (parsableNalUnitBitArray.m73883d()) {
                i9 |= 1 << i10;
            }
        }
        int[] iArr = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr[i11] = parsableNalUnitBitArray.m73884e(8);
        }
        int iM73884e4 = parsableNalUnitBitArray.m73884e(8);
        int i12 = 0;
        for (int i13 = 0; i13 < iM73884e; i13++) {
            if (parsableNalUnitBitArray.m73883d()) {
                i12 += 89;
            }
            if (parsableNalUnitBitArray.m73883d()) {
                i12 += 8;
            }
        }
        parsableNalUnitBitArray.m73889l(i12);
        if (iM73884e > 0) {
            parsableNalUnitBitArray.m73889l((8 - iM73884e) * 2);
        }
        int iM73886h = parsableNalUnitBitArray.m73886h();
        int iM73886h2 = parsableNalUnitBitArray.m73886h();
        if (iM73886h2 == 3) {
            parsableNalUnitBitArray.m73888k();
        }
        int iM73886h3 = parsableNalUnitBitArray.m73886h();
        int iM73886h4 = parsableNalUnitBitArray.m73886h();
        if (parsableNalUnitBitArray.m73883d()) {
            int iM73886h5 = parsableNalUnitBitArray.m73886h();
            int iM73886h6 = parsableNalUnitBitArray.m73886h();
            int iM73886h7 = parsableNalUnitBitArray.m73886h();
            int iM73886h8 = parsableNalUnitBitArray.m73886h();
            iM73886h3 -= ((iM73886h2 == 1 || iM73886h2 == 2) ? 2 : 1) * (iM73886h5 + iM73886h6);
            iM73886h4 -= (iM73886h2 == 1 ? 2 : 1) * (iM73886h7 + iM73886h8);
        }
        int i14 = iM73886h4;
        int i15 = iM73886h3;
        int i16 = i14;
        int iM73886h9 = parsableNalUnitBitArray.m73886h();
        int iM73886h10 = parsableNalUnitBitArray.m73886h();
        int iM73886h11 = parsableNalUnitBitArray.m73886h();
        for (int i17 = parsableNalUnitBitArray.m73883d() ? 0 : iM73884e; i17 <= iM73884e; i17++) {
            parsableNalUnitBitArray.m73886h();
            parsableNalUnitBitArray.m73886h();
            parsableNalUnitBitArray.m73886h();
        }
        parsableNalUnitBitArray.m73886h();
        parsableNalUnitBitArray.m73886h();
        parsableNalUnitBitArray.m73886h();
        parsableNalUnitBitArray.m73886h();
        parsableNalUnitBitArray.m73886h();
        parsableNalUnitBitArray.m73886h();
        if (parsableNalUnitBitArray.m73883d() && parsableNalUnitBitArray.m73883d()) {
            m73798n(parsableNalUnitBitArray);
        }
        parsableNalUnitBitArray.m73889l(2);
        if (parsableNalUnitBitArray.m73883d()) {
            parsableNalUnitBitArray.m73889l(8);
            parsableNalUnitBitArray.m73886h();
            parsableNalUnitBitArray.m73886h();
            parsableNalUnitBitArray.m73888k();
        }
        m73800p(parsableNalUnitBitArray);
        if (parsableNalUnitBitArray.m73883d()) {
            int iM73886h12 = parsableNalUnitBitArray.m73886h();
            for (int i18 = 0; i18 < iM73886h12; i18++) {
                parsableNalUnitBitArray.m73889l(iM73886h11 + 5);
            }
        }
        parsableNalUnitBitArray.m73889l(2);
        int iM74096h = -1;
        float f4 = 1.0f;
        if (parsableNalUnitBitArray.m73883d()) {
            if (parsableNalUnitBitArray.m73883d()) {
                int iM73884e5 = parsableNalUnitBitArray.m73884e(8);
                if (iM73884e5 == 255) {
                    int iM73884e6 = parsableNalUnitBitArray.m73884e(16);
                    int iM73884e7 = parsableNalUnitBitArray.m73884e(16);
                    if (iM73884e6 != 0 && iM73884e7 != 0) {
                        f4 = iM73884e6 / iM73884e7;
                    }
                } else {
                    float[] fArr = f80518b;
                    if (iM73884e5 < fArr.length) {
                        f4 = fArr[iM73884e5];
                    } else {
                        Log.m73742i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM73884e5);
                    }
                }
            }
            if (parsableNalUnitBitArray.m73883d()) {
                parsableNalUnitBitArray.m73888k();
            }
            if (parsableNalUnitBitArray.m73883d()) {
                parsableNalUnitBitArray.m73889l(3);
                i7 = parsableNalUnitBitArray.m73883d() ? 1 : 2;
                if (parsableNalUnitBitArray.m73883d()) {
                    int iM73884e8 = parsableNalUnitBitArray.m73884e(8);
                    int iM73884e9 = parsableNalUnitBitArray.m73884e(8);
                    parsableNalUnitBitArray.m73889l(8);
                    iM74096h = ColorInfo.m74096h(iM73884e8);
                    iM74097i = ColorInfo.m74097i(iM73884e9);
                } else {
                    iM74097i = -1;
                }
            } else {
                iM74097i = -1;
                i7 = -1;
            }
            if (parsableNalUnitBitArray.m73883d()) {
                parsableNalUnitBitArray.m73886h();
                parsableNalUnitBitArray.m73886h();
            }
            parsableNalUnitBitArray.m73888k();
            if (parsableNalUnitBitArray.m73883d()) {
                i16 *= 2;
            }
            i8 = iM74097i;
            i6 = iM74096h;
            f3 = f4;
            i5 = i16;
        } else {
            i5 = i16;
            f3 = 1.0f;
            i6 = -1;
            i7 = -1;
            i8 = -1;
        }
        return new H265SpsData(iM73884e2, zM73883d, iM73884e3, i9, iM73886h2, iM73886h9, iM73886h10, iArr, iM73884e4, iM73886h, i15, i5, f3, i6, i7, i8);
    }

    /* JADX INFO: renamed from: j */
    public static PpsData m73794j(byte[] bArr, int i3, int i4) {
        return m73795k(bArr, i3 + 1, i4);
    }

    /* JADX INFO: renamed from: k */
    public static PpsData m73795k(byte[] bArr, int i3, int i4) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i3, i4);
        int iM73886h = parsableNalUnitBitArray.m73886h();
        int iM73886h2 = parsableNalUnitBitArray.m73886h();
        parsableNalUnitBitArray.m73888k();
        return new PpsData(iM73886h, iM73886h2, parsableNalUnitBitArray.m73883d());
    }

    /* JADX INFO: renamed from: l */
    public static SpsData m73796l(byte[] bArr, int i3, int i4) {
        return m73797m(bArr, i3 + 1, i4);
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01b7 A[PHI: r16
      0x01b7: PHI (r16v5 float) = (r16v4 float), (r16v9 float) binds: [B:72:0x0133, B:89:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: m */
    public static SpsData m73797m(byte[] bArr, int i3, int i4) {
        int iM73886h;
        boolean zM73883d;
        boolean z2;
        int iM73886h2;
        int iM74096h;
        int i5;
        int iM74097i;
        int i6;
        int i7;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i3, i4);
        int iM73884e = parsableNalUnitBitArray.m73884e(8);
        int iM73884e2 = parsableNalUnitBitArray.m73884e(8);
        int iM73884e3 = parsableNalUnitBitArray.m73884e(8);
        int iM73886h3 = parsableNalUnitBitArray.m73886h();
        if (iM73884e == 100 || iM73884e == 110 || iM73884e == 122 || iM73884e == 244 || iM73884e == 44 || iM73884e == 83 || iM73884e == 86 || iM73884e == 118 || iM73884e == 128 || iM73884e == 138) {
            iM73886h = parsableNalUnitBitArray.m73886h();
            zM73883d = iM73886h == 3 ? parsableNalUnitBitArray.m73883d() : false;
            parsableNalUnitBitArray.m73886h();
            parsableNalUnitBitArray.m73886h();
            parsableNalUnitBitArray.m73888k();
            if (parsableNalUnitBitArray.m73883d()) {
                int i8 = iM73886h != 3 ? 8 : 12;
                int i9 = 0;
                while (i9 < i8) {
                    if (parsableNalUnitBitArray.m73883d()) {
                        m73799o(parsableNalUnitBitArray, i9 < 6 ? 16 : 64);
                    }
                    i9++;
                }
            }
        } else {
            iM73886h = 1;
            zM73883d = false;
        }
        int iM73886h4 = parsableNalUnitBitArray.m73886h() + 4;
        int iM73886h5 = parsableNalUnitBitArray.m73886h();
        if (iM73886h5 == 0) {
            iM73886h = iM73886h;
            zM73883d = zM73883d;
            iM73886h2 = parsableNalUnitBitArray.m73886h() + 4;
            z2 = false;
        } else {
            if (iM73886h5 == 1) {
                boolean zM73883d2 = parsableNalUnitBitArray.m73883d();
                parsableNalUnitBitArray.m73885g();
                parsableNalUnitBitArray.m73885g();
                long jM73886h = parsableNalUnitBitArray.m73886h();
                for (int i10 = 0; i10 < jM73886h; i10++) {
                    parsableNalUnitBitArray.m73886h();
                }
                z2 = zM73883d2;
            } else {
                z2 = false;
            }
            iM73886h2 = 0;
        }
        int iM73886h6 = parsableNalUnitBitArray.m73886h();
        parsableNalUnitBitArray.m73888k();
        int iM73886h7 = parsableNalUnitBitArray.m73886h() + 1;
        int iM73886h8 = parsableNalUnitBitArray.m73886h() + 1;
        boolean zM73883d3 = parsableNalUnitBitArray.m73883d();
        int i11 = (2 - (zM73883d3 ? 1 : 0)) * iM73886h8;
        if (!zM73883d3) {
            parsableNalUnitBitArray.m73888k();
        }
        parsableNalUnitBitArray.m73888k();
        int i12 = iM73886h7 * 16;
        int i13 = i11 * 16;
        if (parsableNalUnitBitArray.m73883d()) {
            int iM73886h9 = parsableNalUnitBitArray.m73886h();
            int iM73886h10 = parsableNalUnitBitArray.m73886h();
            int iM73886h11 = parsableNalUnitBitArray.m73886h();
            int iM73886h12 = parsableNalUnitBitArray.m73886h();
            if (iM73886h == 0) {
                i7 = 2 - (zM73883d3 ? 1 : 0);
                i6 = 1;
            } else {
                int i14 = iM73886h;
                i6 = i14 == 3 ? 1 : 2;
                i7 = (i14 == 1 ? 2 : 1) * (2 - (zM73883d3 ? 1 : 0));
            }
            i12 -= (iM73886h9 + iM73886h10) * i6;
            i13 -= (iM73886h11 + iM73886h12) * i7;
        }
        int i15 = i12;
        float f3 = 1.0f;
        if (parsableNalUnitBitArray.m73883d()) {
            if (parsableNalUnitBitArray.m73883d()) {
                int iM73884e4 = parsableNalUnitBitArray.m73884e(8);
                if (iM73884e4 == 255) {
                    int iM73884e5 = parsableNalUnitBitArray.m73884e(16);
                    int iM73884e6 = parsableNalUnitBitArray.m73884e(16);
                    if (iM73884e5 != 0 && iM73884e6 != 0) {
                        f3 = iM73884e5 / iM73884e6;
                    }
                } else {
                    float[] fArr = f80518b;
                    if (iM73884e4 < fArr.length) {
                        f3 = fArr[iM73884e4];
                    } else {
                        Log.m73742i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM73884e4);
                    }
                }
            }
            if (parsableNalUnitBitArray.m73883d()) {
                parsableNalUnitBitArray.m73888k();
            }
            if (parsableNalUnitBitArray.m73883d()) {
                parsableNalUnitBitArray.m73889l(3);
                int i16 = parsableNalUnitBitArray.m73883d() ? 1 : 2;
                if (parsableNalUnitBitArray.m73883d()) {
                    int iM73884e7 = parsableNalUnitBitArray.m73884e(8);
                    int iM73884e8 = parsableNalUnitBitArray.m73884e(8);
                    parsableNalUnitBitArray.m73889l(8);
                    iM74096h = ColorInfo.m74096h(iM73884e7);
                    iM74097i = ColorInfo.m74097i(iM73884e8);
                    i5 = i16;
                } else {
                    i5 = i16;
                    iM74096h = -1;
                }
            } else {
                iM74096h = -1;
                i5 = -1;
            }
            iM74097i = -1;
        } else {
            iM74096h = -1;
            i5 = -1;
            iM74097i = -1;
        }
        return new SpsData(iM73884e, iM73884e2, iM73884e3, iM73886h3, iM73886h6, i15, i13, f3, zM73883d, zM73883d3, iM73886h4, iM73886h5, iM73886h2, z2, iM74096h, i5, iM74097i);
    }

    /* JADX INFO: renamed from: n */
    private static void m73798n(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = 0;
            while (i4 < 6) {
                int i5 = 1;
                if (parsableNalUnitBitArray.m73883d()) {
                    int iMin = Math.min(64, 1 << ((i3 << 1) + 4));
                    if (i3 > 1) {
                        parsableNalUnitBitArray.m73885g();
                    }
                    for (int i6 = 0; i6 < iMin; i6++) {
                        parsableNalUnitBitArray.m73885g();
                    }
                } else {
                    parsableNalUnitBitArray.m73886h();
                }
                if (i3 == 3) {
                    i5 = 3;
                }
                i4 += i5;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private static void m73799o(ParsableNalUnitBitArray parsableNalUnitBitArray, int i3) {
        int iM73885g = 8;
        int i4 = 8;
        for (int i5 = 0; i5 < i3; i5++) {
            if (iM73885g != 0) {
                iM73885g = ((parsableNalUnitBitArray.m73885g() + i4) + 256) % 256;
            }
            if (iM73885g != 0) {
                i4 = iM73885g;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m73800p(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int iM73886h = parsableNalUnitBitArray.m73886h();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < iM73886h; i5++) {
            if (i5 == 0 || !parsableNalUnitBitArray.m73883d()) {
                int iM73886h2 = parsableNalUnitBitArray.m73886h();
                int iM73886h3 = parsableNalUnitBitArray.m73886h();
                int[] iArr2 = new int[iM73886h2];
                int i6 = 0;
                while (i6 < iM73886h2) {
                    iArr2[i6] = (i6 > 0 ? iArr2[i6 - 1] : 0) - (parsableNalUnitBitArray.m73886h() + 1);
                    parsableNalUnitBitArray.m73888k();
                    i6++;
                }
                int[] iArr3 = new int[iM73886h3];
                int i7 = 0;
                while (i7 < iM73886h3) {
                    iArr3[i7] = (i7 > 0 ? iArr3[i7 - 1] : 0) + parsableNalUnitBitArray.m73886h() + 1;
                    parsableNalUnitBitArray.m73888k();
                    i7++;
                }
                i3 = iM73886h2;
                iArr = iArr2;
                i4 = iM73886h3;
                iArrCopyOf = iArr3;
            } else {
                int i8 = i3 + i4;
                int iM73886h4 = (1 - ((parsableNalUnitBitArray.m73883d() ? 1 : 0) * 2)) * (parsableNalUnitBitArray.m73886h() + 1);
                int i9 = i8 + 1;
                boolean[] zArr = new boolean[i9];
                for (int i10 = 0; i10 <= i8; i10++) {
                    if (parsableNalUnitBitArray.m73883d()) {
                        zArr[i10] = true;
                    } else {
                        zArr[i10] = parsableNalUnitBitArray.m73883d();
                    }
                }
                int[] iArr4 = new int[i9];
                int[] iArr5 = new int[i9];
                int i11 = 0;
                for (int i12 = i4 - 1; i12 >= 0; i12--) {
                    int i13 = iArrCopyOf[i12] + iM73886h4;
                    if (i13 < 0 && zArr[i3 + i12]) {
                        iArr4[i11] = i13;
                        i11++;
                    }
                }
                if (iM73886h4 < 0 && zArr[i8]) {
                    iArr4[i11] = iM73886h4;
                    i11++;
                }
                for (int i14 = 0; i14 < i3; i14++) {
                    int i15 = iArr[i14] + iM73886h4;
                    if (i15 < 0 && zArr[i14]) {
                        iArr4[i11] = i15;
                        i11++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i11);
                int i16 = 0;
                for (int i17 = i3 - 1; i17 >= 0; i17--) {
                    int i18 = iArr[i17] + iM73886h4;
                    if (i18 > 0 && zArr[i17]) {
                        iArr5[i16] = i18;
                        i16++;
                    }
                }
                if (iM73886h4 > 0 && zArr[i8]) {
                    iArr5[i16] = iM73886h4;
                    i16++;
                }
                for (int i19 = 0; i19 < i4; i19++) {
                    int i20 = iArrCopyOf[i19] + iM73886h4;
                    if (i20 > 0 && zArr[i3 + i19]) {
                        iArr5[i16] = i20;
                        i16++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i16);
                iArr = iArrCopyOf2;
                i3 = i11;
                i4 = i16;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m73801q(byte[] bArr, int i3) {
        int i4;
        synchronized (f80519c) {
            int iM73788d = 0;
            int i5 = 0;
            while (iM73788d < i3) {
                try {
                    iM73788d = m73788d(bArr, iM73788d, i3);
                    if (iM73788d < i3) {
                        int[] iArr = f80520d;
                        if (iArr.length <= i5) {
                            f80520d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f80520d[i5] = iM73788d;
                        iM73788d += 3;
                        i5++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i4 = i3 - i5;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                int i9 = f80520d[i8] - i7;
                System.arraycopy(bArr, i7, bArr, i6, i9);
                int i10 = i6 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i6 = i10 + 2;
                bArr[i11] = 0;
                i7 += i9 + 3;
            }
            System.arraycopy(bArr, i7, bArr, i6, i4 - i6);
        }
        return i4;
    }
}
