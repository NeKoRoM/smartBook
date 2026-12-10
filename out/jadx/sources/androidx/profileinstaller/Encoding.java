package androidx.profileinstaller;

import androidx.annotation.RequiresApi;
import com.json.mediationsdk.metadata.C13781a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
class Encoding {
    /* JADX INFO: renamed from: a */
    static int m39447a(int i3) {
        return ((i3 + 7) & (-8)) / 8;
    }

    /* JADX INFO: renamed from: b */
    static byte[] m39448b(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: c */
    static RuntimeException m39449c(String str) {
        return new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: d */
    static byte[] m39450d(InputStream inputStream, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        int i4 = 0;
        while (i4 < i3) {
            int i5 = inputStream.read(bArr, i4, i3 - i4);
            if (i5 < 0) {
                throw m39449c("Not enough bytes to read: " + i3);
            }
            i4 += i5;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    static byte[] m39451e(InputStream inputStream, int i3, int i4) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i4];
            byte[] bArr2 = new byte[C13781a.f101803n];
            int i5 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i5 < i3) {
                int i6 = inputStream.read(bArr2);
                if (i6 < 0) {
                    throw m39449c("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i3 + " bytes");
                }
                inflater.setInput(bArr2, 0, i6);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i4 - iInflate);
                    i5 += i6;
                } catch (DataFormatException e3) {
                    throw m39449c(e3.getMessage());
                }
            }
            if (i5 == i3) {
                if (!inflater.finished()) {
                    throw m39449c("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw m39449c("Didn't read enough bytes during decompression. expected=" + i3 + " actual=" + i5);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    static String m39452f(InputStream inputStream, int i3) {
        return new String(m39450d(inputStream, i3), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: g */
    static long m39453g(InputStream inputStream, int i3) throws IOException {
        byte[] bArrM39450d = m39450d(inputStream, i3);
        long j3 = 0;
        for (int i4 = 0; i4 < i3; i4++) {
            j3 += ((long) (bArrM39450d[i4] & 255)) << (i4 * 8);
        }
        return j3;
    }

    /* JADX INFO: renamed from: h */
    static int m39454h(InputStream inputStream) {
        return (int) m39453g(inputStream, 2);
    }

    /* JADX INFO: renamed from: i */
    static long m39455i(InputStream inputStream) {
        return m39453g(inputStream, 4);
    }

    /* JADX INFO: renamed from: j */
    static int m39456j(InputStream inputStream) {
        return (int) m39453g(inputStream, 1);
    }

    /* JADX INFO: renamed from: k */
    static int m39457k(String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    /* JADX INFO: renamed from: l */
    static void m39458l(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[512];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i3);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    static void m39459m(OutputStream outputStream, byte[] bArr) throws IOException {
        m39463q(outputStream, bArr.length);
        byte[] bArrM39448b = m39448b(bArr);
        m39463q(outputStream, bArrM39448b.length);
        outputStream.write(bArrM39448b);
    }

    /* JADX INFO: renamed from: n */
    static void m39460n(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: o */
    static void m39461o(OutputStream outputStream, long j3, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i4] = (byte) ((j3 >> (i4 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: p */
    static void m39462p(OutputStream outputStream, int i3) throws IOException {
        m39461o(outputStream, i3, 2);
    }

    /* JADX INFO: renamed from: q */
    static void m39463q(OutputStream outputStream, long j3) throws IOException {
        m39461o(outputStream, j3, 4);
    }

    /* JADX INFO: renamed from: r */
    static void m39464r(OutputStream outputStream, int i3) throws IOException {
        m39461o(outputStream, i3, 1);
    }
}
