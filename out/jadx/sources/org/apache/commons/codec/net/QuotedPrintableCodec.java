package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.BitSet;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes6.dex */
public class QuotedPrintableCodec implements BinaryEncoder, BinaryDecoder, StringEncoder, StringDecoder {

    /* JADX INFO: renamed from: c */
    private static final BitSet f184552c = new BitSet(256);

    /* JADX INFO: renamed from: a */
    private final Charset f184553a;

    /* JADX INFO: renamed from: b */
    private final boolean f184554b;

    static {
        for (int i3 = 33; i3 <= 60; i3++) {
            f184552c.set(i3);
        }
        for (int i4 = 62; i4 <= 126; i4++) {
            f184552c.set(i4);
        }
        BitSet bitSet = f184552c;
        bitSet.set(9);
        bitSet.set(32);
    }

    /* JADX INFO: renamed from: e */
    private static int m162161e(int i3, boolean z2, ByteArrayOutputStream byteArrayOutputStream) {
        if (z2) {
            return m162162f(i3, byteArrayOutputStream);
        }
        byteArrayOutputStream.write(i3);
        return 1;
    }

    /* JADX INFO: renamed from: f */
    private static final int m162162f(int i3, ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write(61);
        char cM162175a = Utils.m162175a(i3 >> 4);
        char cM162175a2 = Utils.m162175a(i3);
        byteArrayOutputStream.write(cM162175a);
        byteArrayOutputStream.write(cM162175a2);
        return 3;
    }

    /* JADX INFO: renamed from: g */
    public static final byte[] m162163g(BitSet bitSet, byte[] bArr) {
        return m162164h(bitSet, bArr, false);
    }

    /* JADX INFO: renamed from: h */
    public static final byte[] m162164h(BitSet bitSet, byte[] bArr, boolean z2) {
        if (bArr == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = f184552c;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (z2) {
            int iM162161e = 1;
            for (int i3 = 0; i3 < bArr.length - 3; i3++) {
                int iM162165j = m162165j(i3, bArr);
                if (iM162161e < 73) {
                    iM162161e += m162161e(iM162165j, !bitSet.get(iM162165j), byteArrayOutputStream);
                } else {
                    m162161e(iM162165j, !bitSet.get(iM162165j) || m162166k(iM162165j), byteArrayOutputStream);
                    byteArrayOutputStream.write(61);
                    byteArrayOutputStream.write(13);
                    byteArrayOutputStream.write(10);
                    iM162161e = 1;
                }
            }
            int iM162165j2 = m162165j(bArr.length - 3, bArr);
            if (iM162161e + m162161e(iM162165j2, !bitSet.get(iM162165j2) || (m162166k(iM162165j2) && iM162161e > 68), byteArrayOutputStream) > 71) {
                byteArrayOutputStream.write(61);
                byteArrayOutputStream.write(13);
                byteArrayOutputStream.write(10);
            }
            int length = bArr.length - 2;
            while (length < bArr.length) {
                int iM162165j3 = m162165j(length, bArr);
                m162161e(iM162165j3, !bitSet.get(iM162165j3) || (length > bArr.length + (-2) && m162166k(iM162165j3)), byteArrayOutputStream);
                length++;
            }
        } else {
            int length2 = bArr.length;
            for (int i4 = 0; i4 < length2; i4++) {
                int i5 = bArr[i4];
                if (i5 < 0) {
                    i5 += 256;
                }
                if (bitSet.get(i5)) {
                    byteArrayOutputStream.write(i5);
                } else {
                    m162162f(i5, byteArrayOutputStream);
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: j */
    private static int m162165j(int i3, byte[] bArr) {
        byte b3 = bArr[i3];
        return b3 < 0 ? b3 + 256 : b3;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m162166k(int i3) {
        return i3 == 32 || i3 == 9;
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return m162168d((byte[]) obj);
        }
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be quoted-printable encoded");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public String mo161974b(String str) {
        return m162167c(str, m162169i());
    }

    /* JADX INFO: renamed from: c */
    public String m162167c(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return StringUtils.m162004b(m162168d(str.getBytes(charset)));
    }

    /* JADX INFO: renamed from: d */
    public byte[] m162168d(byte[] bArr) {
        return m162164h(f184552c, bArr, this.f184554b);
    }

    /* JADX INFO: renamed from: i */
    public Charset m162169i() {
        return this.f184553a;
    }
}
