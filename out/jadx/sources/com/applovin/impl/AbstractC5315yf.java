package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.yf */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC5315yf {

    /* JADX INFO: renamed from: a */
    public static final byte[] f60657a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f60658b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    private static final Object f60659c = new Object();

    /* JADX INFO: renamed from: d */
    private static int[] f60660d = new int[10];

    /* JADX INFO: renamed from: com.applovin.impl.yf$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f60661a;

        /* JADX INFO: renamed from: b */
        public final int f60662b;

        /* JADX INFO: renamed from: c */
        public final boolean f60663c;

        public a(int i3, int i4, boolean z2) {
            this.f60661a = i3;
            this.f60662b = i4;
            this.f60663c = z2;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.yf$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f60664a;

        /* JADX INFO: renamed from: b */
        public final int f60665b;

        /* JADX INFO: renamed from: c */
        public final int f60666c;

        /* JADX INFO: renamed from: d */
        public final int f60667d;

        /* JADX INFO: renamed from: e */
        public final int f60668e;

        /* JADX INFO: renamed from: f */
        public final int f60669f;

        /* JADX INFO: renamed from: g */
        public final float f60670g;

        /* JADX INFO: renamed from: h */
        public final boolean f60671h;

        /* JADX INFO: renamed from: i */
        public final boolean f60672i;

        /* JADX INFO: renamed from: j */
        public final int f60673j;

        /* JADX INFO: renamed from: k */
        public final int f60674k;

        /* JADX INFO: renamed from: l */
        public final int f60675l;

        /* JADX INFO: renamed from: m */
        public final boolean f60676m;

        public b(int i3, int i4, int i5, int i6, int i7, int i8, float f3, boolean z2, boolean z3, int i9, int i10, int i11, boolean z4) {
            this.f60664a = i3;
            this.f60665b = i4;
            this.f60666c = i5;
            this.f60667d = i6;
            this.f60668e = i7;
            this.f60669f = i8;
            this.f60670g = f3;
            this.f60671h = z2;
            this.f60672i = z3;
            this.f60673j = i9;
            this.f60674k = i10;
            this.f60675l = i11;
            this.f60676m = z4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m54155a(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 126) >> 1;
    }

    /* JADX INFO: renamed from: a */
    private static int m54156a(byte[] bArr, int i3, int i4) {
        while (i3 < i4 - 2) {
            if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static int m54157a(byte[] bArr, int i3, int i4, boolean[] zArr) {
        int i5 = i4 - i3;
        AbstractC4198b1.m46369b(i5 >= 0);
        if (i5 == 0) {
            return i4;
        }
        if (zArr[0]) {
            m54160a(zArr);
            return i3 - 3;
        }
        if (i5 > 1 && zArr[1] && bArr[i3] == 1) {
            m54160a(zArr);
            return i3 - 2;
        }
        if (i5 > 2 && zArr[2] && bArr[i3] == 0 && bArr[i3 + 1] == 1) {
            m54160a(zArr);
            return i3 - 1;
        }
        int i6 = i4 - 1;
        int i7 = i3 + 2;
        while (i7 < i6) {
            byte b3 = bArr[i7];
            if ((b3 & 254) == 0) {
                int i8 = i7 - 2;
                if (bArr[i8] == 0 && bArr[i7 - 1] == 0 && b3 == 1) {
                    m54160a(zArr);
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

    /* JADX INFO: renamed from: a */
    private static void m54158a(C4214bh c4214bh, int i3) {
        int iM46586e = 8;
        int i4 = 8;
        for (int i5 = 0; i5 < i3; i5++) {
            if (iM46586e != 0) {
                iM46586e = ((c4214bh.m46586e() + i4) + 256) % 256;
            }
            if (iM46586e != 0) {
                i4 = iM46586e;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54159a(ByteBuffer byteBuffer) {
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

    /* JADX INFO: renamed from: a */
    public static void m54160a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54161a(String str, byte b3) {
        if ("video/avc".equals(str) && (b3 & Ascii.f52492US) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b3 & 126) >> 1) == 39;
    }

    /* JADX INFO: renamed from: b */
    public static int m54162b(byte[] bArr, int i3) {
        return bArr[i3 + 3] & Ascii.f52492US;
    }

    /* JADX INFO: renamed from: b */
    public static a m54163b(byte[] bArr, int i3, int i4) {
        C4214bh c4214bh = new C4214bh(bArr, i3, i4);
        c4214bh.m46585d(8);
        int iM46587f = c4214bh.m46587f();
        int iM46587f2 = c4214bh.m46587f();
        c4214bh.m46588g();
        return new a(iM46587f, iM46587f2, c4214bh.m46584c());
    }

    /* JADX INFO: renamed from: c */
    public static int m54164c(byte[] bArr, int i3) {
        int i4;
        synchronized (f60659c) {
            int iM54156a = 0;
            int i5 = 0;
            while (iM54156a < i3) {
                try {
                    iM54156a = m54156a(bArr, iM54156a, i3);
                    if (iM54156a < i3) {
                        int[] iArr = f60660d;
                        if (iArr.length <= i5) {
                            f60660d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f60660d[i5] = iM54156a;
                        iM54156a += 3;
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
                int i9 = f60660d[i8] - i6;
                System.arraycopy(bArr, i6, bArr, i7, i9);
                int i10 = i7 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i7 = i10 + 2;
                bArr[i11] = 0;
                i6 += i9 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i7, i4 - i7);
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0110  */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    /* JADX INFO: renamed from: c */
    public static b m54165c(byte[] bArr, int i3, int i4) {
        int iM46587f;
        boolean zM46584c;
        int iM46587f2;
        boolean z2;
        boolean zM46584c2;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        int i9;
        C4214bh c4214bh = new C4214bh(bArr, i3, i4);
        c4214bh.m46585d(8);
        int iM46582b = c4214bh.m46582b(8);
        int iM46582b2 = c4214bh.m46582b(8);
        int iM46582b3 = c4214bh.m46582b(8);
        int iM46587f3 = c4214bh.m46587f();
        int i10 = 1;
        if (iM46582b == 100 || iM46582b == 110 || iM46582b == 122 || iM46582b == 244 || iM46582b == 44 || iM46582b == 83 || iM46582b == 86 || iM46582b == 118 || iM46582b == 128 || iM46582b == 138) {
            iM46587f = c4214bh.m46587f();
            zM46584c = iM46587f == 3 ? c4214bh.m46584c() : false;
            c4214bh.m46587f();
            c4214bh.m46587f();
            c4214bh.m46588g();
            if (c4214bh.m46584c()) {
                int i11 = iM46587f != 3 ? 8 : 12;
                int i12 = 0;
                while (i12 < i11) {
                    if (c4214bh.m46584c()) {
                        m54158a(c4214bh, i12 < 6 ? 16 : 64);
                    }
                    i12++;
                }
            }
        } else {
            iM46587f = 1;
            zM46584c = false;
        }
        int iM46587f4 = c4214bh.m46587f() + 4;
        int iM46587f5 = c4214bh.m46587f();
        if (iM46587f5 != 0) {
            if (iM46587f5 == 1) {
                boolean zM46584c3 = c4214bh.m46584c();
                c4214bh.m46586e();
                c4214bh.m46586e();
                zM46584c = zM46584c;
                long jM46587f = c4214bh.m46587f();
                iM46587f = iM46587f;
                for (int i13 = 0; i13 < jM46587f; i13++) {
                    c4214bh.m46587f();
                }
                z2 = zM46584c3;
                iM46587f2 = 0;
            } else {
                iM46587f2 = 0;
            }
            c4214bh.m46587f();
            c4214bh.m46588g();
            int iM46587f6 = c4214bh.m46587f() + 1;
            int iM46587f7 = c4214bh.m46587f() + 1;
            zM46584c2 = c4214bh.m46584c();
            i5 = 2 - (zM46584c2 ? 1 : 0);
            int i14 = iM46587f7 * i5;
            if (!zM46584c2) {
                c4214bh.m46588g();
            }
            c4214bh.m46588g();
            i6 = iM46587f6 * 16;
            i7 = i14 * 16;
            if (c4214bh.m46584c()) {
                int iM46587f8 = c4214bh.m46587f();
                int iM46587f9 = c4214bh.m46587f();
                int iM46587f10 = c4214bh.m46587f();
                int iM46587f11 = c4214bh.m46587f();
                if (iM46587f != 0) {
                    i8 = iM46587f;
                    if (i8 == 3) {
                        i9 = 1;
                    } else {
                        i9 = 2;
                    }
                    i5 *= i8 == 1 ? 2 : 1;
                    i10 = i9;
                }
                i6 -= (iM46587f8 + iM46587f9) * i10;
                i7 -= (iM46587f10 + iM46587f11) * i5;
            }
            int i15 = i6;
            int i16 = i7;
            if (c4214bh.m46584c() || !c4214bh.m46584c()) {
                f3 = 1.0f;
            } else {
                int iM46582b4 = c4214bh.m46582b(8);
                if (iM46582b4 == 255) {
                    int iM46582b5 = c4214bh.m46582b(16);
                    int iM46582b6 = c4214bh.m46582b(16);
                    if (iM46582b5 == 0 || iM46582b6 == 0) {
                        f3 = 1.0f;
                    } else {
                        f3 = iM46582b5 / iM46582b6;
                    }
                } else {
                    float[] fArr = f60658b;
                    if (iM46582b4 < fArr.length) {
                        f3 = fArr[iM46582b4];
                    } else {
                        AbstractC4791oc.m50452d("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM46582b4);
                        f3 = 1.0f;
                    }
                }
            }
            return new b(iM46582b, iM46582b2, iM46582b3, iM46587f3, i15, i16, f3, zM46584c, zM46584c2, iM46587f4, iM46587f5, iM46587f2, z2);
        }
        iM46587f2 = c4214bh.m46587f() + 4;
        z2 = false;
        c4214bh.m46587f();
        c4214bh.m46588g();
        int iM46587f12 = c4214bh.m46587f() + 1;
        int iM46587f13 = c4214bh.m46587f() + 1;
        zM46584c2 = c4214bh.m46584c();
        i5 = 2 - (zM46584c2 ? 1 : 0);
        int i17 = iM46587f13 * i5;
        if (!zM46584c2) {
            c4214bh.m46588g();
        }
        c4214bh.m46588g();
        i6 = iM46587f12 * 16;
        i7 = i17 * 16;
        if (c4214bh.m46584c()) {
            int iM46587f14 = c4214bh.m46587f();
            int iM46587f15 = c4214bh.m46587f();
            int iM46587f16 = c4214bh.m46587f();
            int iM46587f17 = c4214bh.m46587f();
            if (iM46587f != 0) {
                i8 = iM46587f;
                if (i8 == 3) {
                    i9 = 1;
                } else {
                    i9 = 2;
                }
                i5 *= i8 == 1 ? 2 : 1;
                i10 = i9;
            }
            i6 -= (iM46587f14 + iM46587f15) * i10;
            i7 -= (iM46587f16 + iM46587f17) * i5;
        }
        int i18 = i6;
        int i19 = i7;
        if (c4214bh.m46584c()) {
            f3 = 1.0f;
        } else {
            f3 = 1.0f;
        }
        return new b(iM46582b, iM46582b2, iM46582b3, iM46587f3, i18, i19, f3, zM46584c, zM46584c2, iM46587f4, iM46587f5, iM46587f2, z2);
    }
}
