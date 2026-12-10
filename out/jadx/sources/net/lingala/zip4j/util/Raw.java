package net.lingala.zip4j.util;

import java.io.DataInput;
import java.io.IOException;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes9.dex */
public class Raw {
    /* JADX INFO: renamed from: a */
    public static byte m161542a(int[] iArr) throws ZipException {
        if (iArr == null) {
            throw new ZipException("bit array is null, cannot calculate byte from bits");
        }
        if (iArr.length != 8) {
            throw new ZipException("invalid bit array length, cannot calculate byte");
        }
        if (!m161543b(iArr)) {
            throw new ZipException("invalid bits provided, bits contain other values than 0 or 1");
        }
        int iPow = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iPow = (int) (((double) iPow) + (Math.pow(2.0d, i3) * ((double) iArr[i3])));
        }
        return (byte) iPow;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m161543b(int[] iArr) {
        for (int i3 : iArr) {
            if (i3 != 0 && i3 != 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static int m161544c(byte[] bArr, int i3) {
        return ((((bArr[i3 + 3] & 255) << 8) | (bArr[i3 + 2] & 255)) << 16) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8);
    }

    /* JADX INFO: renamed from: d */
    public static int m161545d(DataInput dataInput, byte[] bArr) throws ZipException {
        try {
            dataInput.readFully(bArr, 0, 4);
            return (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 16);
        } catch (IOException e3) {
            throw new ZipException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static long m161546e(byte[] bArr, int i3) {
        return ((long) (bArr[i3] & 255)) | (((((((((((((((long) (bArr[i3 + 7] & 255)) << 8) | ((long) (bArr[i3 + 6] & 255))) << 8) | ((long) (bArr[i3 + 5] & 255))) << 8) | ((long) (bArr[i3 + 4] & 255))) << 8) | ((long) (bArr[i3 + 3] & 255))) << 8) | ((long) (bArr[i3 + 2] & 255))) << 8) | ((long) (bArr[i3 + 1] & 255))) << 8);
    }

    /* JADX INFO: renamed from: f */
    public static final short m161547f(byte[] bArr, int i3) {
        return (short) ((bArr[i3 + 1] & 255) | ((short) (((short) (bArr[i3] & 255)) << 8)));
    }

    /* JADX INFO: renamed from: g */
    public static int m161548g(byte[] bArr, int i3) {
        return ((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255);
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m161549h(int i3) {
        return new byte[]{(byte) i3, (byte) (i3 >> 8), (byte) (i3 >> 16), (byte) (i3 >> 24)};
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m161550i(int i3, int i4) {
        byte[] bArr = new byte[i4];
        byte[] bArrM161549h = m161549h(i3);
        for (int i5 = 0; i5 < bArrM161549h.length && i5 < i4; i5++) {
            bArr[i5] = bArrM161549h[i5];
        }
        return bArr;
    }

    /* JADX INFO: renamed from: j */
    public static final void m161551j(byte[] bArr, int i3, int i4) {
        bArr[i3 + 3] = (byte) (i4 >>> 24);
        bArr[i3 + 2] = (byte) (i4 >>> 16);
        bArr[i3 + 1] = (byte) (i4 >>> 8);
        bArr[i3] = (byte) (i4 & 255);
    }

    /* JADX INFO: renamed from: k */
    public static void m161552k(byte[] bArr, int i3, long j3) {
        bArr[i3 + 7] = (byte) (j3 >>> 56);
        bArr[i3 + 6] = (byte) (j3 >>> 48);
        bArr[i3 + 5] = (byte) (j3 >>> 40);
        bArr[i3 + 4] = (byte) (j3 >>> 32);
        bArr[i3 + 3] = (byte) (j3 >>> 24);
        bArr[i3 + 2] = (byte) (j3 >>> 16);
        bArr[i3 + 1] = (byte) (j3 >>> 8);
        bArr[i3] = (byte) (j3 & 255);
    }

    /* JADX INFO: renamed from: l */
    public static final void m161553l(byte[] bArr, int i3, short s2) {
        bArr[i3 + 1] = (byte) (s2 >>> 8);
        bArr[i3] = (byte) (s2 & 255);
    }
}
