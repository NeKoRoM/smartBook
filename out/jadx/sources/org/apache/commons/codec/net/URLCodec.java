package org.apache.commons.codec.net;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.BitSet;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes7.dex */
public class URLCodec implements BinaryEncoder, BinaryDecoder, StringEncoder, StringDecoder {

    /* JADX INFO: renamed from: b */
    protected static final BitSet f184555b;

    /* JADX INFO: renamed from: c */
    private static final BitSet f184556c = new BitSet(256);

    /* JADX INFO: renamed from: a */
    protected volatile String f184557a;

    static {
        for (int i3 = 97; i3 <= 122; i3++) {
            f184556c.set(i3);
        }
        for (int i4 = 65; i4 <= 90; i4++) {
            f184556c.set(i4);
        }
        for (int i5 = 48; i5 <= 57; i5++) {
            f184556c.set(i5);
        }
        BitSet bitSet = f184556c;
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        bitSet.set(42);
        bitSet.set(32);
        f184555b = (BitSet) bitSet.clone();
    }

    /* JADX INFO: renamed from: e */
    public static final byte[] m162171e(BitSet bitSet, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = f184556c;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = bArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = bArr[i3];
            if (i4 < 0) {
                i4 += 256;
            }
            if (bitSet.get(i4)) {
                if (i4 == 32) {
                    i4 = 43;
                }
                byteArrayOutputStream.write(i4);
            } else {
                byteArrayOutputStream.write(37);
                char cM162175a = Utils.m162175a(i4 >> 4);
                char cM162175a2 = Utils.m162175a(i4);
                byteArrayOutputStream.write(cM162175a);
                byteArrayOutputStream.write(cM162175a2);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return m162173d((byte[]) obj);
        }
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be URL encoded");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public String mo161974b(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        try {
            return m162172c(str, m162174f());
        } catch (UnsupportedEncodingException e3) {
            throw new EncoderException(e3.getMessage(), e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m162172c(String str, String str2) {
        if (str == null) {
            return null;
        }
        return StringUtils.m162004b(m162173d(str.getBytes(str2)));
    }

    /* JADX INFO: renamed from: d */
    public byte[] m162173d(byte[] bArr) {
        return m162171e(f184556c, bArr);
    }

    /* JADX INFO: renamed from: f */
    public String m162174f() {
        return this.f184557a;
    }
}
