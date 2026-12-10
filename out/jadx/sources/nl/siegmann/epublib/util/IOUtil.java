package nl.siegmann.epublib.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes10.dex */
public class IOUtil {
    /* JADX INFO: renamed from: a */
    protected static int m161888a(int i3, int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 > Integer.MAX_VALUE - i3) {
            return -1;
        }
        return i4 + i3;
    }

    /* JADX INFO: renamed from: b */
    public static int m161889b(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        int iM161888a = 0;
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 < 0) {
                outputStream.flush();
                return iM161888a;
            }
            outputStream.write(bArr, 0, i3);
            iM161888a = m161888a(i3, iM161888a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m161890c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m161889b(inputStream, byteArrayOutputStream);
        byteArrayOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m161891d(InputStream inputStream, int i3) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = i3 > 0 ? new ByteArrayOutputStream(i3) : new ByteArrayOutputStream();
            m161889b(inputStream, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
