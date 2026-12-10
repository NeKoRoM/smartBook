package com.p346my.tracker.obfuscated;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.u0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C18252u0 {

    /* JADX INFO: renamed from: a */
    public static final Charset f130283a = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    static int m119041a(double d3, OutputStream outputStream) throws IOException {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d3);
        outputStream.write(((int) jDoubleToRawLongBits) & 255);
        outputStream.write(((int) (jDoubleToRawLongBits >> 8)) & 255);
        outputStream.write(((int) (jDoubleToRawLongBits >> 16)) & 255);
        outputStream.write(((int) (jDoubleToRawLongBits >> 24)) & 255);
        outputStream.write(((int) (jDoubleToRawLongBits >> 32)) & 255);
        outputStream.write(((int) (jDoubleToRawLongBits >> 40)) & 255);
        outputStream.write(((int) (jDoubleToRawLongBits >> 48)) & 255);
        outputStream.write(((int) (jDoubleToRawLongBits >> 56)) & 255);
        return 8;
    }

    /* JADX INFO: renamed from: a */
    static int m119042a(float f3, OutputStream outputStream) throws IOException {
        int iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        outputStream.write(iFloatToRawIntBits & 255);
        outputStream.write((iFloatToRawIntBits >> 8) & 255);
        outputStream.write((iFloatToRawIntBits >> 16) & 255);
        outputStream.write((iFloatToRawIntBits >> 24) & 255);
        return 4;
    }

    /* JADX INFO: renamed from: a */
    public static int m119043a(int i3, double d3, OutputStream outputStream) {
        return m119045a(i3, 1, outputStream) + m119041a(d3, outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static int m119044a(int i3, float f3, OutputStream outputStream) {
        return m119045a(i3, 5, outputStream) + m119042a(f3, outputStream);
    }

    /* JADX INFO: renamed from: a */
    static int m119045a(int i3, int i4, OutputStream outputStream) {
        return m119048a((i3 << 3) | i4, outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static int m119046a(int i3, long j3, OutputStream outputStream) {
        return m119045a(i3, 0, outputStream) + m119052a(j3, outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static int m119047a(int i3, ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) {
        if (byteArrayOutputStream == null) {
            return 0;
        }
        return m119045a(i3, 2, outputStream) + m119053a(byteArrayOutputStream, outputStream);
    }

    /* JADX INFO: renamed from: a */
    static int m119048a(int i3, OutputStream outputStream) throws IOException {
        int i4 = 0;
        while (true) {
            i4++;
            if ((i3 & (-128)) == 0) {
                outputStream.write(i3);
                return i4;
            }
            outputStream.write((i3 & 127) | 128);
            i3 >>>= 7;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m119049a(int i3, String str, OutputStream outputStream) {
        if (str == null) {
            return 0;
        }
        return m119045a(i3, 2, outputStream) + m119054a(str, outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static int m119050a(int i3, byte[] bArr, OutputStream outputStream) {
        if (bArr == null) {
            return 0;
        }
        return m119045a(i3, 2, outputStream) + m119055a(bArr, outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static int m119051a(int i3, String[] strArr, OutputStream outputStream) {
        if (strArr == null) {
            return 0;
        }
        int iM119049a = 0;
        for (String str : strArr) {
            iM119049a += m119049a(i3, str, outputStream);
        }
        return iM119049a;
    }

    /* JADX INFO: renamed from: a */
    static int m119052a(long j3, OutputStream outputStream) throws IOException {
        int i3 = 0;
        while (true) {
            i3++;
            if (((-128) & j3) == 0) {
                outputStream.write((int) j3);
                return i3;
            }
            outputStream.write(((int) (127 & j3)) | 128);
            j3 >>>= 7;
        }
    }

    /* JADX INFO: renamed from: a */
    static int m119053a(ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) throws IOException {
        int size = byteArrayOutputStream.size();
        int iM119057b = m119057b(size, outputStream) + size;
        byteArrayOutputStream.writeTo(outputStream);
        return iM119057b;
    }

    /* JADX INFO: renamed from: a */
    static int m119054a(String str, OutputStream outputStream) {
        return m119055a(str.getBytes(f130283a), outputStream);
    }

    /* JADX INFO: renamed from: a */
    static int m119055a(byte[] bArr, OutputStream outputStream) throws IOException {
        int iM119057b = m119057b(bArr.length, outputStream) + bArr.length;
        outputStream.write(bArr);
        return iM119057b;
    }

    /* JADX INFO: renamed from: b */
    public static int m119056b(int i3, int i4, OutputStream outputStream) {
        return m119045a(i3, 0, outputStream) + m119057b(i4, outputStream);
    }

    /* JADX INFO: renamed from: b */
    static int m119057b(int i3, OutputStream outputStream) {
        return i3 < 0 ? m119052a(i3, outputStream) : m119048a(i3, outputStream);
    }
}
