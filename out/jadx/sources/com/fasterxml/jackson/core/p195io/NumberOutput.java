package com.fasterxml.jackson.core.p195io;

import com.json.C14332zm;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes.dex */
public final class NumberOutput {

    /* JADX INFO: renamed from: a */
    private static int f69657a = 1000000;

    /* JADX INFO: renamed from: b */
    private static int f69658b = 1000000000;

    /* JADX INFO: renamed from: c */
    private static long f69659c = 1000000000;

    /* JADX INFO: renamed from: d */
    private static long f69660d = -2147483648L;

    /* JADX INFO: renamed from: e */
    private static long f69661e = 2147483647L;

    /* JADX INFO: renamed from: f */
    static final String f69662f = String.valueOf(Integer.MIN_VALUE);

    /* JADX INFO: renamed from: g */
    static final String f69663g = String.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: h */
    private static final int[] f69664h = new int[1000];

    /* JADX INFO: renamed from: i */
    private static final String[] f69665i;

    /* JADX INFO: renamed from: j */
    private static final String[] f69666j;

    static {
        int i3 = 0;
        for (int i4 = 0; i4 < 10; i4++) {
            for (int i5 = 0; i5 < 10; i5++) {
                int i6 = 0;
                while (i6 < 10) {
                    f69664h[i3] = ((i4 + 48) << 16) | ((i5 + 48) << 8) | (i6 + 48);
                    i6++;
                    i3++;
                }
            }
        }
        f69665i = new String[]{"0", "1", "2", "3", "4", CampaignEx.CLICKMODE_ON, "6", C14332zm.f104889e, "8", "9", "10"};
        f69666j = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    /* JADX INFO: renamed from: a */
    private static int m62302a(int i3, byte[] bArr, int i4) {
        int i5 = f69664h[i3];
        bArr[i4] = (byte) (i5 >> 16);
        int i6 = i4 + 2;
        bArr[i4 + 1] = (byte) (i5 >> 8);
        int i7 = i4 + 3;
        bArr[i6] = (byte) i5;
        return i7;
    }

    /* JADX INFO: renamed from: b */
    private static int m62303b(int i3, char[] cArr, int i4) {
        int i5 = f69664h[i3];
        cArr[i4] = (char) (i5 >> 16);
        int i6 = i4 + 2;
        cArr[i4 + 1] = (char) ((i5 >> 8) & 127);
        int i7 = i4 + 3;
        cArr[i6] = (char) (i5 & 127);
        return i7;
    }

    /* JADX INFO: renamed from: c */
    private static int m62304c(int i3, byte[] bArr, int i4) {
        int i5 = f69664h[i3];
        if (i3 > 9) {
            if (i3 > 99) {
                bArr[i4] = (byte) (i5 >> 16);
                i4++;
            }
            bArr[i4] = (byte) (i5 >> 8);
            i4++;
        }
        int i6 = i4 + 1;
        bArr[i4] = (byte) i5;
        return i6;
    }

    /* JADX INFO: renamed from: d */
    private static int m62305d(int i3, char[] cArr, int i4) {
        int i5 = f69664h[i3];
        if (i3 > 9) {
            if (i3 > 99) {
                cArr[i4] = (char) (i5 >> 16);
                i4++;
            }
            cArr[i4] = (char) ((i5 >> 8) & 127);
            i4++;
        }
        int i6 = i4 + 1;
        cArr[i4] = (char) (i5 & 127);
        return i6;
    }

    /* JADX INFO: renamed from: e */
    private static int m62306e(int i3, byte[] bArr, int i4) {
        int i5 = i3 / 1000;
        int i6 = i3 - (i5 * 1000);
        int i7 = i5 / 1000;
        int i8 = i5 - (i7 * 1000);
        int[] iArr = f69664h;
        int i9 = iArr[i7];
        bArr[i4] = (byte) (i9 >> 16);
        bArr[i4 + 1] = (byte) (i9 >> 8);
        bArr[i4 + 2] = (byte) i9;
        int i10 = iArr[i8];
        bArr[i4 + 3] = (byte) (i10 >> 16);
        bArr[i4 + 4] = (byte) (i10 >> 8);
        bArr[i4 + 5] = (byte) i10;
        int i11 = iArr[i6];
        bArr[i4 + 6] = (byte) (i11 >> 16);
        int i12 = i4 + 8;
        bArr[i4 + 7] = (byte) (i11 >> 8);
        int i13 = i4 + 9;
        bArr[i12] = (byte) i11;
        return i13;
    }

    /* JADX INFO: renamed from: f */
    private static int m62307f(int i3, char[] cArr, int i4) {
        int i5 = i3 / 1000;
        int i6 = i3 - (i5 * 1000);
        int i7 = i5 / 1000;
        int[] iArr = f69664h;
        int i8 = iArr[i7];
        cArr[i4] = (char) (i8 >> 16);
        cArr[i4 + 1] = (char) ((i8 >> 8) & 127);
        cArr[i4 + 2] = (char) (i8 & 127);
        int i9 = iArr[i5 - (i7 * 1000)];
        cArr[i4 + 3] = (char) (i9 >> 16);
        cArr[i4 + 4] = (char) ((i9 >> 8) & 127);
        cArr[i4 + 5] = (char) (i9 & 127);
        int i10 = iArr[i6];
        cArr[i4 + 6] = (char) (i10 >> 16);
        int i11 = i4 + 8;
        cArr[i4 + 7] = (char) ((i10 >> 8) & 127);
        int i12 = i4 + 9;
        cArr[i11] = (char) (i10 & 127);
        return i12;
    }

    /* JADX INFO: renamed from: g */
    private static int m62308g(byte[] bArr, int i3) {
        int length = f69662f.length();
        int i4 = 0;
        while (i4 < length) {
            bArr[i3] = (byte) f69662f.charAt(i4);
            i4++;
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: h */
    private static int m62309h(char[] cArr, int i3) {
        String str = f69662f;
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        return i3 + length;
    }

    /* JADX INFO: renamed from: i */
    private static int m62310i(byte[] bArr, int i3) {
        int length = f69663g.length();
        int i4 = 0;
        while (i4 < length) {
            bArr[i3] = (byte) f69663g.charAt(i4);
            i4++;
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    private static int m62311j(char[] cArr, int i3) {
        String str = f69663g;
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        return i3 + length;
    }

    /* JADX INFO: renamed from: k */
    private static int m62312k(int i3, byte[] bArr, int i4) {
        if (i3 < f69657a) {
            if (i3 < 1000) {
                return m62304c(i3, bArr, i4);
            }
            int i5 = i3 / 1000;
            return m62314m(bArr, i4, i5, i3 - (i5 * 1000));
        }
        int i6 = i3 / 1000;
        int i7 = i3 - (i6 * 1000);
        int i8 = i6 / 1000;
        int i9 = i6 - (i8 * 1000);
        int iM62304c = m62304c(i8, bArr, i4);
        int[] iArr = f69664h;
        int i10 = iArr[i9];
        bArr[iM62304c] = (byte) (i10 >> 16);
        bArr[iM62304c + 1] = (byte) (i10 >> 8);
        bArr[iM62304c + 2] = (byte) i10;
        int i11 = iArr[i7];
        bArr[iM62304c + 3] = (byte) (i11 >> 16);
        int i12 = iM62304c + 5;
        bArr[iM62304c + 4] = (byte) (i11 >> 8);
        int i13 = iM62304c + 6;
        bArr[i12] = (byte) i11;
        return i13;
    }

    /* JADX INFO: renamed from: l */
    private static int m62313l(int i3, char[] cArr, int i4) {
        if (i3 < f69657a) {
            if (i3 < 1000) {
                return m62305d(i3, cArr, i4);
            }
            int i5 = i3 / 1000;
            return m62315n(cArr, i4, i5, i3 - (i5 * 1000));
        }
        int i6 = i3 / 1000;
        int i7 = i3 - (i6 * 1000);
        int i8 = i6 / 1000;
        int i9 = i6 - (i8 * 1000);
        int iM62305d = m62305d(i8, cArr, i4);
        int[] iArr = f69664h;
        int i10 = iArr[i9];
        cArr[iM62305d] = (char) (i10 >> 16);
        cArr[iM62305d + 1] = (char) ((i10 >> 8) & 127);
        cArr[iM62305d + 2] = (char) (i10 & 127);
        int i11 = iArr[i7];
        cArr[iM62305d + 3] = (char) (i11 >> 16);
        int i12 = iM62305d + 5;
        cArr[iM62305d + 4] = (char) ((i11 >> 8) & 127);
        int i13 = iM62305d + 6;
        cArr[i12] = (char) (i11 & 127);
        return i13;
    }

    /* JADX INFO: renamed from: m */
    private static int m62314m(byte[] bArr, int i3, int i4, int i5) {
        int[] iArr = f69664h;
        int i6 = iArr[i4];
        if (i4 > 9) {
            if (i4 > 99) {
                bArr[i3] = (byte) (i6 >> 16);
                i3++;
            }
            bArr[i3] = (byte) (i6 >> 8);
            i3++;
        }
        bArr[i3] = (byte) i6;
        int i7 = iArr[i5];
        bArr[i3 + 1] = (byte) (i7 >> 16);
        int i8 = i3 + 3;
        bArr[i3 + 2] = (byte) (i7 >> 8);
        int i9 = i3 + 4;
        bArr[i8] = (byte) i7;
        return i9;
    }

    /* JADX INFO: renamed from: n */
    private static int m62315n(char[] cArr, int i3, int i4, int i5) {
        int[] iArr = f69664h;
        int i6 = iArr[i4];
        if (i4 > 9) {
            if (i4 > 99) {
                cArr[i3] = (char) (i6 >> 16);
                i3++;
            }
            cArr[i3] = (char) ((i6 >> 8) & 127);
            i3++;
        }
        cArr[i3] = (char) (i6 & 127);
        int i7 = iArr[i5];
        cArr[i3 + 1] = (char) (i7 >> 16);
        int i8 = i3 + 3;
        cArr[i3 + 2] = (char) ((i7 >> 8) & 127);
        int i9 = i3 + 4;
        cArr[i8] = (char) (i7 & 127);
        return i9;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m62316o(double d3) {
        return Double.isNaN(d3) || Double.isInfinite(d3);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m62317p(float f3) {
        return Float.isNaN(f3) || Float.isInfinite(f3);
    }

    /* JADX INFO: renamed from: q */
    public static int m62318q(int i3, byte[] bArr, int i4) {
        int i5;
        if (i3 < 0) {
            if (i3 == Integer.MIN_VALUE) {
                return m62308g(bArr, i4);
            }
            bArr[i4] = 45;
            i3 = -i3;
            i4++;
        }
        if (i3 < f69657a) {
            if (i3 >= 1000) {
                int i6 = i3 / 1000;
                return m62302a(i3 - (i6 * 1000), bArr, m62304c(i6, bArr, i4));
            }
            if (i3 >= 10) {
                return m62304c(i3, bArr, i4);
            }
            int i7 = i4 + 1;
            bArr[i4] = (byte) (i3 + 48);
            return i7;
        }
        int i8 = f69658b;
        if (i3 < i8) {
            int i9 = i3 / 1000;
            int i10 = i9 / 1000;
            return m62302a(i3 - (i9 * 1000), bArr, m62302a(i9 - (i10 * 1000), bArr, m62304c(i10, bArr, i4)));
        }
        int i11 = i3 - i8;
        if (i11 >= i8) {
            i11 -= i8;
            i5 = i4 + 1;
            bArr[i4] = 50;
        } else {
            i5 = i4 + 1;
            bArr[i4] = 49;
        }
        return m62306e(i11, bArr, i5);
    }

    /* JADX INFO: renamed from: r */
    public static int m62319r(int i3, char[] cArr, int i4) {
        int i5;
        if (i3 < 0) {
            if (i3 == Integer.MIN_VALUE) {
                return m62309h(cArr, i4);
            }
            cArr[i4] = '-';
            i3 = -i3;
            i4++;
        }
        if (i3 < f69657a) {
            if (i3 >= 1000) {
                int i6 = i3 / 1000;
                return m62303b(i3 - (i6 * 1000), cArr, m62305d(i6, cArr, i4));
            }
            if (i3 >= 10) {
                return m62305d(i3, cArr, i4);
            }
            cArr[i4] = (char) (i3 + 48);
            return i4 + 1;
        }
        int i7 = f69658b;
        if (i3 < i7) {
            int i8 = i3 / 1000;
            int i9 = i8 / 1000;
            return m62303b(i3 - (i8 * 1000), cArr, m62303b(i8 - (i9 * 1000), cArr, m62305d(i9, cArr, i4)));
        }
        int i10 = i3 - i7;
        if (i10 >= i7) {
            i10 -= i7;
            i5 = i4 + 1;
            cArr[i4] = '2';
        } else {
            i5 = i4 + 1;
            cArr[i4] = '1';
        }
        return m62307f(i10, cArr, i5);
    }

    /* JADX INFO: renamed from: s */
    public static int m62320s(long j3, byte[] bArr, int i3) {
        int iM62306e;
        if (j3 < 0) {
            if (j3 > f69660d) {
                return m62318q((int) j3, bArr, i3);
            }
            if (j3 == Long.MIN_VALUE) {
                return m62310i(bArr, i3);
            }
            bArr[i3] = 45;
            j3 = -j3;
            i3++;
        } else if (j3 <= f69661e) {
            return m62318q((int) j3, bArr, i3);
        }
        long j4 = f69659c;
        long j5 = j3 / j4;
        long j6 = j3 - (j5 * j4);
        if (j5 < j4) {
            iM62306e = m62312k((int) j5, bArr, i3);
        } else {
            long j7 = j5 / j4;
            int iM62304c = m62304c((int) j7, bArr, i3);
            iM62306e = m62306e((int) (j5 - (j4 * j7)), bArr, iM62304c);
        }
        return m62306e((int) j6, bArr, iM62306e);
    }

    /* JADX INFO: renamed from: t */
    public static int m62321t(long j3, char[] cArr, int i3) {
        int iM62307f;
        if (j3 < 0) {
            if (j3 > f69660d) {
                return m62319r((int) j3, cArr, i3);
            }
            if (j3 == Long.MIN_VALUE) {
                return m62311j(cArr, i3);
            }
            cArr[i3] = '-';
            j3 = -j3;
            i3++;
        } else if (j3 <= f69661e) {
            return m62319r((int) j3, cArr, i3);
        }
        long j4 = f69659c;
        long j5 = j3 / j4;
        long j6 = j3 - (j5 * j4);
        if (j5 < j4) {
            iM62307f = m62313l((int) j5, cArr, i3);
        } else {
            long j7 = j5 / j4;
            int iM62305d = m62305d((int) j7, cArr, i3);
            iM62307f = m62307f((int) (j5 - (j4 * j7)), cArr, iM62305d);
        }
        return m62307f((int) j6, cArr, iM62307f);
    }

    /* JADX INFO: renamed from: u */
    public static String m62322u(double d3) {
        return Double.toString(d3);
    }

    /* JADX INFO: renamed from: v */
    public static String m62323v(float f3) {
        return Float.toString(f3);
    }

    /* JADX INFO: renamed from: w */
    public static String m62324w(int i3) {
        String[] strArr = f69665i;
        if (i3 < strArr.length) {
            if (i3 >= 0) {
                return strArr[i3];
            }
            int i4 = (-i3) - 1;
            String[] strArr2 = f69666j;
            if (i4 < strArr2.length) {
                return strArr2[i4];
            }
        }
        return Integer.toString(i3);
    }

    /* JADX INFO: renamed from: x */
    public static String m62325x(long j3) {
        return (j3 > 2147483647L || j3 < -2147483648L) ? Long.toString(j3) : m62324w((int) j3);
    }
}
