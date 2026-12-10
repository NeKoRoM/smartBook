package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.vi */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC5207vi {

    /* JADX INFO: renamed from: a */
    private static final byte[] f59844a = {-83, -98, -53, -112, -29, -118, 55, 117, 59, 8, -12, -15, 73, 110, -67, 57, 117, 4, -26, 97, 66, -12, 125, 91, -119, -103, -30, 114, 123, 54, 51, -77};

    /* JADX INFO: renamed from: b */
    private static final byte[] f59845b;

    /* JADX INFO: renamed from: com.applovin.impl.vi$a */
    /* JADX INFO: loaded from: classes9.dex */
    public enum a {
        NONE(-1),
        DEFAULT(0),
        V2(1);


        /* JADX INFO: renamed from: a */
        private final int f59850a;

        a(int i3) {
            this.f59850a = i3;
        }

        /* JADX INFO: renamed from: a */
        public static a m53191a(int i3) {
            if (i3 != 0 && i3 == 1) {
                return V2;
            }
            return DEFAULT;
        }

        /* JADX INFO: renamed from: b */
        public int m53193b() {
            return this.f59850a;
        }
    }

    static {
        byte[] bArr = new byte[32];
        f59845b = bArr;
        System.arraycopy(new byte[]{Ascii.DC2, Ascii.f52482FF, Ascii.f52483FS, Ascii.DC4, 17, Ascii.ETB, Ascii.SUB, 9, Ascii.NAK, 3, Ascii.f52490SO, Ascii.f52484GS, 4, 0, 2, 7, 10, Ascii.f52484GS, 6, Ascii.DC4, 1}, 0, bArr, 0, 21);
    }

    /* JADX INFO: renamed from: a */
    private static int m53174a(byte[] bArr, byte b3) {
        if (bArr != null && bArr.length != 0) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                if (bArr[i3] == b3) {
                    return i3;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static String m53175a(String str) {
        return str.replace('-', '+').replace('_', '/').replace('*', C13832nb.f102278T);
    }

    /* JADX INFO: renamed from: a */
    private static String m53176a(String str, String str2, C5018j c5018j) {
        String str3;
        String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        char c3 = 0;
        try {
            try {
                if (!"1".equals(strArrSplit[0])) {
                    return null;
                }
                try {
                    if (strArrSplit.length != 4) {
                        return null;
                    }
                    String str4 = strArrSplit[1];
                    String str5 = strArrSplit[2];
                    byte[] bArrM53188b = m53188b(strArrSplit[3]);
                    if (!str2.endsWith(str5)) {
                        return null;
                    }
                    byte[] bArr = f59844a;
                    if (!m53178a(bArr, c5018j).equals(str4)) {
                        return null;
                    }
                    char c4 = ' ';
                    byte[] bArrM53183a = m53183a(str2.substring(0, 32), bArr, c5018j);
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM53188b);
                    char c5 = '\b';
                    long j3 = (((long) ((byteArrayInputStream.read() ^ bArrM53183a[1]) & 255)) << 8) | ((long) ((byteArrayInputStream.read() ^ bArrM53183a[0]) & 255)) | (((long) ((byteArrayInputStream.read() ^ bArrM53183a[2]) & 255)) << 16) | (((long) ((byteArrayInputStream.read() ^ bArrM53183a[3]) & 255)) << 24) | (((long) ((byteArrayInputStream.read() ^ bArrM53183a[4]) & 255)) << 32) | (((long) ((byteArrayInputStream.read() ^ bArrM53183a[5]) & 255)) << 40) | (((long) ((byteArrayInputStream.read() ^ bArrM53183a[6]) & 255)) << 48) | (((long) ((byteArrayInputStream.read() ^ bArrM53183a[7]) & 255)) << 56);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[8];
                    int i3 = byteArrayInputStream.read(bArr2);
                    int i4 = 0;
                    while (i3 >= 0) {
                        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                        long j4 = ((long) i4) + j3;
                        long j5 = (j4 ^ (j4 >> 33)) * (-4417276706812531889L);
                        long j6 = (j5 ^ (j5 >> 29)) * (-8796714831421723037L);
                        long j7 = j6 ^ (j6 >> c4);
                        byteArrayOutputStream.write((byte) (((long) (bArr2[c3] ^ bArrM53183a[i4 % bArrM53183a.length])) ^ (j7 & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrM53183a[(i4 + 1) % bArrM53183a.length] ^ bArr2[1])) ^ ((j7 >> c5) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrM53183a[(i4 + 2) % bArrM53183a.length] ^ bArr2[2])) ^ ((j7 >> 16) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArr2[3] ^ bArrM53183a[(i4 + 3) % bArrM53183a.length])) ^ ((j7 >> 24) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrM53183a[(i4 + 4) % bArrM53183a.length] ^ bArr2[4])) ^ ((j7 >> 32) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrM53183a[(i4 + 5) % bArrM53183a.length] ^ bArr2[5])) ^ ((j7 >> 40) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrM53183a[(i4 + 6) % bArrM53183a.length] ^ bArr2[6])) ^ ((j7 >> 48) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArr2[7] ^ bArrM53183a[(i4 + 7) % bArrM53183a.length])) ^ ((j7 >> 56) & 255)));
                        i4 += 8;
                        byteArrayInputStream = byteArrayInputStream2;
                        i3 = byteArrayInputStream2.read(bArr2);
                        j3 = j3;
                        c5 = '\b';
                        c3 = 0;
                        c4 = ' ';
                    }
                    return new String(byteArrayOutputStream.toByteArray(), C16907C.UTF8_NAME).trim();
                } catch (IOException e3) {
                    e = e3;
                    str3 = null;
                    C5030n.m52218b("AppLovinSdk", "Failed to read bytes", e);
                    c5018j.m51997D().m49517a("AppLovinSdk", "decode", e);
                    return str3;
                }
            } catch (IOException e4) {
                e = e4;
                str3 = null;
            }
        } catch (UnsupportedEncodingException e5) {
            c5018j.m51997D().m49517a("AppLovinSdk", "decode", e5);
            throw new RuntimeException("UTF-8 encoding not found", e5);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m53177a(byte[] bArr) {
        return new String(bArr, C16907C.UTF8_NAME).replace('+', '-').replace('/', '_').replace(C13832nb.f102278T, '*');
    }

    /* JADX INFO: renamed from: a */
    private static String m53178a(byte[] bArr, C5018j c5018j) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.update(bArr);
            return com.applovin.impl.sdk.utils.StringUtils.toHexString(messageDigest.digest());
        } catch (NoSuchAlgorithmException e3) {
            c5018j.m51997D().m49517a("AppLovinSdk", "SHA1", e3);
            throw new RuntimeException("SHA-1 algorithm not found", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m53179a(byte[] bArr, String str, C5018j c5018j) {
        try {
            int iM53189c = m53189c(bArr, str, c5018j);
            if (iM53189c == 0) {
                return null;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, iM53189c, bArr.length);
            if (bArrCopyOfRange.length < 16) {
                return null;
            }
            long jM54199a = AbstractC5325yp.m54199a(bArrCopyOfRange, 8);
            byte[] bArrM53183a = m53183a(str.substring(0, 32), f59845b, c5018j);
            return new String(AbstractC5325yp.m54269d(m53184a(Arrays.copyOfRange(bArrCopyOfRange, 16, bArrCopyOfRange.length), jM54199a ^ AbstractC5325yp.m54259c(bArrM53183a), bArrM53183a)), C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            c5018j.m51997D().m49517a("AppLovinSdk", "decode2", e3);
            throw new RuntimeException("UTF-8 encoding not found", e3);
        } catch (IOException e4) {
            C5030n.m52218b("AppLovinSdk", "Failed to ungzip decode", e4);
            c5018j.m51997D().m49517a("AppLovinSdk", "decode2", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m53180a(String str, long j3, a aVar, String str2, C5018j c5018j) {
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() < 86) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        if (a.NONE == aVar) {
            return str.getBytes();
        }
        return a.V2 == aVar ? m53182a(str, j3, false, str2, c5018j) : m53181a(str, j3, str2, c5018j);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m53181a(String str, long j3, String str2, C5018j c5018j) {
        char c3 = ' ';
        try {
            String strSubstring = str2.substring(32);
            String strSubstring2 = str2.substring(0, 32);
            byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
            byte[] bArrM53183a = m53183a(strSubstring2, f59844a, c5018j);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(((byte) (j3 & 255)) ^ bArrM53183a[0]);
            byteArrayOutputStream.write(((byte) ((j3 >> 8) & 255)) ^ bArrM53183a[1]);
            byteArrayOutputStream.write(((byte) ((j3 >> 16) & 255)) ^ bArrM53183a[2]);
            byteArrayOutputStream.write(((byte) ((j3 >> 24) & 255)) ^ bArrM53183a[3]);
            byteArrayOutputStream.write(((byte) ((j3 >> 32) & 255)) ^ bArrM53183a[4]);
            byteArrayOutputStream.write(((byte) ((j3 >> 40) & 255)) ^ bArrM53183a[5]);
            byteArrayOutputStream.write(((byte) ((j3 >> 48) & 255)) ^ bArrM53183a[6]);
            byteArrayOutputStream.write(((byte) ((j3 >> 56) & 255)) ^ bArrM53183a[7]);
            int i3 = 0;
            while (i3 < bytes.length) {
                long j4 = j3 + ((long) i3);
                long j5 = (j4 ^ (j4 >> 33)) * (-4417276706812531889L);
                long j6 = (j5 ^ (j5 >> 29)) * (-8796714831421723037L);
                long j7 = j6 ^ (j6 >> c3);
                String str3 = strSubstring;
                byteArrayOutputStream.write((byte) (((long) ((i3 >= bytes.length ? (byte) 0 : bytes[i3]) ^ bArrM53183a[i3 % bArrM53183a.length])) ^ (j7 & 255)));
                int i4 = i3 + 1;
                byteArrayOutputStream.write((byte) (((long) (bArrM53183a[i4 % bArrM53183a.length] ^ (i4 >= bytes.length ? (byte) 0 : bytes[i4]))) ^ ((j7 >> 8) & 255)));
                int i5 = i3 + 2;
                byteArrayOutputStream.write((byte) (((long) (bArrM53183a[i5 % bArrM53183a.length] ^ (i5 >= bytes.length ? (byte) 0 : bytes[i5]))) ^ ((j7 >> 16) & 255)));
                int i6 = i3 + 3;
                byteArrayOutputStream.write((byte) (((long) (bArrM53183a[i6 % bArrM53183a.length] ^ (i6 >= bytes.length ? (byte) 0 : bytes[i6]))) ^ ((j7 >> 24) & 255)));
                int i7 = i3 + 4;
                byteArrayOutputStream.write((byte) (((long) (bArrM53183a[i7 % bArrM53183a.length] ^ (i7 >= bytes.length ? (byte) 0 : bytes[i7]))) ^ ((j7 >> 32) & 255)));
                int i8 = i3 + 5;
                byteArrayOutputStream.write((byte) (((long) (bArrM53183a[i8 % bArrM53183a.length] ^ (i8 >= bytes.length ? (byte) 0 : bytes[i8]))) ^ ((j7 >> 40) & 255)));
                int i9 = i3 + 6;
                byteArrayOutputStream.write((byte) (((long) (bArrM53183a[i9 % bArrM53183a.length] ^ (i9 >= bytes.length ? (byte) 0 : bytes[i9]))) ^ ((j7 >> 48) & 255)));
                int i10 = i3 + 7;
                byteArrayOutputStream.write((byte) (((long) (bArrM53183a[i10 % bArrM53183a.length] ^ (i10 >= bytes.length ? (byte) 0 : bytes[i10]))) ^ ((j7 >> 56) & 255)));
                i3 += 8;
                strSubstring = str3;
                c3 = ' ';
            }
            String str4 = strSubstring;
            String strM53190c = m53190c(byteArrayOutputStream.toByteArray());
            return ("1:" + m53178a(f59844a, c5018j) + StringUtils.PROCESS_POSTFIX_DELIMITER + str4 + StringUtils.PROCESS_POSTFIX_DELIMITER + strM53190c).getBytes(C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            c5018j.m51997D().m49517a("AppLovinSdk", "encode", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m53182a(String str, long j3, boolean z2, String str2, C5018j c5018j) {
        ByteBuffer byteBufferAllocate;
        try {
            byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
            int length = bytes.length;
            String strSubstring = str2.substring(32);
            String strSubstring2 = str2.substring(0, 32);
            byte[] bArr = f59845b;
            byte[] bArrM53183a = m53183a(strSubstring2, bArr, c5018j);
            long jM54259c = AbstractC5325yp.m54259c(bArrM53183a) ^ j3;
            byte[] bytes2 = String.format("2:%s:%s:", m53178a(bArr, c5018j), strSubstring).getBytes();
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate2.putLong(length);
            byteBufferAllocate2.putLong(jM54259c);
            byteBufferAllocate2.flip();
            byte[] bArrM53184a = m53184a(AbstractC5325yp.m54242a(bytes), j3, bArrM53183a);
            if (z2) {
                byte[] bytes3 = m53190c(byteBufferAllocate2.array()).getBytes();
                byte[] bytes4 = m53190c(bArrM53184a).getBytes();
                byteBufferAllocate = ByteBuffer.allocate(bytes2.length + bytes3.length + bytes4.length);
                byteBufferAllocate.put(bytes2);
                byteBufferAllocate.put(bytes3);
                byteBufferAllocate.put(bytes4);
            } else {
                byteBufferAllocate = ByteBuffer.allocate(bytes2.length + byteBufferAllocate2.remaining() + bArrM53184a.length);
                byteBufferAllocate.put(bytes2);
                byteBufferAllocate.put(byteBufferAllocate2);
                byteBufferAllocate.put(bArrM53184a);
            }
            byteBufferAllocate.flip();
            return byteBufferAllocate.array();
        } catch (UnsupportedEncodingException e3) {
            c5018j.m51997D().m49517a("AppLovinSdk", "encode2", e3);
            throw new RuntimeException("UTF-8 encoding not found", e3);
        } catch (IOException e4) {
            c5018j.m51997D().m49517a("AppLovinSdk", "encode2", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m53183a(String str, byte[] bArr, C5018j c5018j) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            messageDigest.update(str.getBytes(C16907C.UTF8_NAME));
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e3) {
            c5018j.m51997D().m49517a("AppLovinSdk", "SHA256", e3);
            throw new RuntimeException("SHA-256 algorithm not found", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m53184a(byte[] bArr, long j3, byte[] bArr2) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        long j4 = j3;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            int i4 = i3 % 8;
            if (i4 == 0) {
                long j5 = ((long) i3) + j3;
                long j6 = (j5 ^ (j5 >>> 33)) * (-4417276706812531889L);
                long j7 = (j6 ^ (j6 >>> 29)) * (-8796714831421723037L);
                j4 = j7 ^ (j7 >>> 32);
            }
            bArrCopyOf[i3] = (byte) (((long) bArrCopyOf[i3]) ^ (((j4 >> (i4 * 8)) & 255) ^ ((long) bArr2[i3 % bArr2.length])));
        }
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: b */
    public static a m53185b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return a.NONE;
        }
        char c3 = (char) bArr[0];
        if (c3 == '2') {
            return a.V2;
        }
        return c3 == '{' ? a.NONE : a.DEFAULT;
    }

    /* JADX INFO: renamed from: b */
    public static String m53186b(String str, long j3, a aVar, String str2, C5018j c5018j) {
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() < 86) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (TextUtils.isEmpty(str) || a.NONE == aVar) {
            return str;
        }
        byte[] bArrM53182a = a.V2 == aVar ? m53182a(str, j3, true, str2, c5018j) : m53181a(str, j3, str2, c5018j);
        if (bArrM53182a != null) {
            return new String(bArrM53182a);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m53187b(byte[] bArr, String str, C5018j c5018j) {
        if (str == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str.length() < 86) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        a aVarM53185b = m53185b(bArr);
        if (a.NONE == aVarM53185b) {
            return new String(bArr);
        }
        return aVarM53185b == a.V2 ? m53179a(bArr, str, c5018j) : m53176a(new String(bArr), str, c5018j);
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m53188b(String str) {
        return Base64.decode(m53175a(str), 0);
    }

    /* JADX INFO: renamed from: c */
    private static int m53189c(byte[] bArr, String str, C5018j c5018j) {
        int iM53174a;
        int i3;
        if (bArr == null || bArr.length == 0 || TextUtils.isEmpty(str) || (iM53174a = m53174a(bArr, (byte) 58)) < 0) {
            return 0;
        }
        byte[] bytes = m53178a(f59845b, c5018j).getBytes();
        int i4 = iM53174a + 1;
        int length = bytes.length + i4;
        if (bArr.length <= length || bArr[length] != 58 || bArr.length <= (i3 = length + 55) || bArr[i3] != 58 || !Arrays.equals(Arrays.copyOfRange(bArr, i4, bytes.length + i4), bytes)) {
            return 0;
        }
        int i5 = length + 56;
        if (length + 64 > bArr.length) {
            return 0;
        }
        return i5;
    }

    /* JADX INFO: renamed from: c */
    private static String m53190c(byte[] bArr) {
        return m53177a(Base64.encode(bArr, 2));
    }
}
