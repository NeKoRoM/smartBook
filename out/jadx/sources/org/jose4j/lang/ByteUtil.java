package org.jose4j.lang;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;
import org.jose4j.base64url.Base64Url;

/* JADX INFO: loaded from: classes12.dex */
public class ByteUtil {

    /* JADX INFO: renamed from: a */
    public static final byte[] f186483a = new byte[0];

    /* JADX INFO: renamed from: a */
    public static int m164060a(int i3) {
        if (i3 <= 268435455 && i3 >= 0) {
            return i3 * 8;
        }
        throw new UncheckedJoseException("Invalid byte length (" + i3 + ") for converting to bit length");
    }

    /* JADX INFO: renamed from: b */
    public static int m164061b(byte[] bArr) {
        return m164060a(bArr.length);
    }

    /* JADX INFO: renamed from: c */
    public static int m164062c(int i3) {
        return i3 / 8;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m164063d(byte[]... bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (byte[] bArr2 : bArr) {
                byteArrayOutputStream.write(bArr2);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e3) {
            throw new IllegalStateException("IOEx from ByteArrayOutputStream?!", e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int[] m164064e(byte[] bArr) {
        int[] iArr = new int[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            iArr[i3] = m164066g(bArr[i3]);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m164065f(int i3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i3);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: g */
    public static int m164066g(byte b3) {
        return b3 >= 0 ? b3 : 256 - (~(b3 - 1));
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m164067h(byte[] bArr) {
        return m164072m(bArr, 0, bArr.length / 2);
    }

    /* JADX INFO: renamed from: i */
    public static byte[] m164068i(int i3) {
        return m164069j(i3, null);
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m164069j(int i3, SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
        }
        byte[] bArr = new byte[i3];
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m164070k(byte[] bArr) {
        int length = bArr.length / 2;
        return m164072m(bArr, length, length);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m164071l(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            bArr = f186483a;
        }
        if (bArr2 == null) {
            bArr2 = f186483a;
        }
        int iMin = Math.min(bArr.length, bArr2.length);
        int iMax = Math.max(bArr.length, bArr2.length);
        int i3 = 0;
        for (int i4 = 0; i4 < iMin; i4++) {
            i3 |= bArr[i4] ^ bArr2[i4];
        }
        return i3 == 0 && iMin == iMax;
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m164072m(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        return bArr2;
    }

    /* JADX INFO: renamed from: n */
    public static String m164073n(byte[] bArr) {
        String strM163818e = new Base64Url().m163818e(bArr);
        int[] iArrM164064e = m164064e(bArr);
        return Arrays.toString(iArrM164064e) + "(" + iArrM164064e.length + "bytes/" + m164060a(iArrM164064e.length) + "bits) | base64url encoded: " + strM163818e;
    }
}
