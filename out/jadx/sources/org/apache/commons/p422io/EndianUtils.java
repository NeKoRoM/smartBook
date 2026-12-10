package org.apache.commons.p422io;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class EndianUtils {
    /* JADX INFO: renamed from: a */
    private static int m162181a(InputStream inputStream) throws IOException {
        int i3 = inputStream.read();
        if (-1 != i3) {
            return i3;
        }
        throw new EOFException("Unexpected EOF reached");
    }

    /* JADX INFO: renamed from: b */
    public static double m162182b(InputStream inputStream) {
        return Double.longBitsToDouble(m162186f(inputStream));
    }

    /* JADX INFO: renamed from: c */
    public static float m162183c(InputStream inputStream) {
        return Float.intBitsToFloat(m162184d(inputStream));
    }

    /* JADX INFO: renamed from: d */
    public static int m162184d(InputStream inputStream) throws IOException {
        return (m162181a(inputStream) & 255) + ((m162181a(inputStream) & 255) << 8) + ((m162181a(inputStream) & 255) << 16) + ((m162181a(inputStream) & 255) << 24);
    }

    /* JADX INFO: renamed from: e */
    public static int m162185e(byte[] bArr, int i3) {
        return (bArr[i3] & 255) + ((bArr[i3 + 1] & 255) << 8) + ((bArr[i3 + 2] & 255) << 16) + ((bArr[i3 + 3] & 255) << 24);
    }

    /* JADX INFO: renamed from: f */
    public static long m162186f(InputStream inputStream) {
        byte[] bArr = new byte[8];
        for (int i3 = 0; i3 < 8; i3++) {
            bArr[i3] = (byte) m162181a(inputStream);
        }
        return m162187g(bArr, 0);
    }

    /* JADX INFO: renamed from: g */
    public static long m162187g(byte[] bArr, int i3) {
        return (((long) m162185e(bArr, i3 + 4)) << 32) + (((long) m162185e(bArr, i3)) & 4294967295L);
    }

    /* JADX INFO: renamed from: h */
    public static short m162188h(InputStream inputStream) {
        return (short) ((m162181a(inputStream) & 255) + ((m162181a(inputStream) & 255) << 8));
    }

    /* JADX INFO: renamed from: i */
    public static int m162189i(InputStream inputStream) throws IOException {
        return (m162181a(inputStream) & 255) + ((m162181a(inputStream) & 255) << 8);
    }
}
