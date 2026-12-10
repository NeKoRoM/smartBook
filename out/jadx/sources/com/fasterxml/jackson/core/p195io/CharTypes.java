package com.fasterxml.jackson.core.p195io;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class CharTypes {

    /* JADX INFO: renamed from: a */
    protected static final char[] f69617a;

    /* JADX INFO: renamed from: b */
    protected static final byte[] f69618b;

    /* JADX INFO: renamed from: c */
    protected static final int[] f69619c;

    /* JADX INFO: renamed from: d */
    protected static final int[] f69620d;

    /* JADX INFO: renamed from: e */
    protected static final int[] f69621e;

    /* JADX INFO: renamed from: f */
    protected static final int[] f69622f;

    /* JADX INFO: renamed from: g */
    protected static final int[] f69623g;

    /* JADX INFO: renamed from: h */
    protected static final int[] f69624h;

    /* JADX INFO: renamed from: i */
    protected static final int[] f69625i;

    /* JADX INFO: renamed from: j */
    protected static final int[] f69626j;

    private static class AltEscapes {

        /* JADX INFO: renamed from: b */
        public static final AltEscapes f69627b = new AltEscapes();

        /* JADX INFO: renamed from: a */
        private int[][] f69628a = new int[128][];

        private AltEscapes() {
        }

        /* JADX INFO: renamed from: a */
        public int[] m62234a(int i3) {
            int[] iArrCopyOf = this.f69628a[i3];
            if (iArrCopyOf == null) {
                iArrCopyOf = Arrays.copyOf(CharTypes.f69625i, 128);
                if (iArrCopyOf[i3] == 0) {
                    iArrCopyOf[i3] = -1;
                }
                this.f69628a[i3] = iArrCopyOf;
            }
            return iArrCopyOf;
        }
    }

    static {
        int i3;
        char[] charArray = "0123456789ABCDEF".toCharArray();
        f69617a = charArray;
        int length = charArray.length;
        f69618b = new byte[length];
        for (int i4 = 0; i4 < length; i4++) {
            f69618b[i4] = (byte) f69617a[i4];
        }
        int[] iArr = new int[256];
        for (int i5 = 0; i5 < 32; i5++) {
            iArr[i5] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        f69619c = iArr;
        int length2 = iArr.length;
        int[] iArr2 = new int[length2];
        System.arraycopy(iArr, 0, iArr2, 0, length2);
        for (int i6 = 128; i6 < 256; i6++) {
            if ((i6 & 224) == 192) {
                i3 = 2;
            } else if ((i6 & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                i3 = 3;
            } else {
                i3 = (i6 & 248) == 240 ? 4 : -1;
            }
            iArr2[i6] = i3;
        }
        f69620d = iArr2;
        int[] iArr3 = new int[256];
        Arrays.fill(iArr3, -1);
        for (int i7 = 33; i7 < 256; i7++) {
            if (Character.isJavaIdentifierPart((char) i7)) {
                iArr3[i7] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        f69621e = iArr3;
        int[] iArr4 = new int[256];
        System.arraycopy(iArr3, 0, iArr4, 0, 256);
        Arrays.fill(iArr4, 128, 128, 0);
        f69622f = iArr4;
        int[] iArr5 = new int[256];
        int[] iArr6 = f69620d;
        System.arraycopy(iArr6, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        f69623g = iArr5;
        int[] iArr7 = new int[256];
        System.arraycopy(iArr6, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        f69624h = iArr7;
        int[] iArr8 = new int[128];
        for (int i8 = 0; i8 < 32; i8++) {
            iArr8[i8] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f69625i = iArr8;
        int[] iArr9 = new int[256];
        f69626j = iArr9;
        Arrays.fill(iArr9, -1);
        for (int i9 = 0; i9 < 10; i9++) {
            f69626j[i9 + 48] = i9;
        }
        for (int i10 = 0; i10 < 6; i10++) {
            int[] iArr10 = f69626j;
            int i11 = i10 + 10;
            iArr10[i10 + 97] = i11;
            iArr10[i10 + 65] = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m62222a(StringBuilder sb, String str) {
        int[] iArr = f69625i;
        int length = iArr.length;
        int length2 = str.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt >= length || iArr[cCharAt] == 0) {
                sb.append(cCharAt);
            } else {
                sb.append('\\');
                int i4 = iArr[cCharAt];
                if (i4 < 0) {
                    sb.append('u');
                    sb.append('0');
                    sb.append('0');
                    char[] cArr = f69617a;
                    sb.append(cArr[cCharAt >> 4]);
                    sb.append(cArr[cCharAt & 15]);
                } else {
                    sb.append((char) i4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m62223b(int i3) {
        return f69626j[i3 & 255];
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m62224c() {
        return (byte[]) f69618b.clone();
    }

    /* JADX INFO: renamed from: d */
    public static char[] m62225d() {
        return (char[]) f69617a.clone();
    }

    /* JADX INFO: renamed from: e */
    public static int[] m62226e() {
        return f69625i;
    }

    /* JADX INFO: renamed from: f */
    public static int[] m62227f(int i3) {
        return i3 == 34 ? f69625i : AltEscapes.f69627b.m62234a(i3);
    }

    /* JADX INFO: renamed from: g */
    public static int[] m62228g() {
        return f69623g;
    }

    /* JADX INFO: renamed from: h */
    public static int[] m62229h() {
        return f69619c;
    }

    /* JADX INFO: renamed from: i */
    public static int[] m62230i() {
        return f69621e;
    }

    /* JADX INFO: renamed from: j */
    public static int[] m62231j() {
        return f69620d;
    }

    /* JADX INFO: renamed from: k */
    public static int[] m62232k() {
        return f69622f;
    }

    /* JADX INFO: renamed from: l */
    public static char m62233l(int i3) {
        return f69617a[i3];
    }
}
