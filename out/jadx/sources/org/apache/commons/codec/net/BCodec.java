package org.apache.commons.codec.net;

import java.nio.charset.Charset;
import org.apache.commons.codec.CodecPolicy;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.Base64;

/* JADX INFO: loaded from: classes5.dex */
public class BCodec extends RFC1522Codec implements StringEncoder, StringDecoder {

    /* JADX INFO: renamed from: b */
    private static final CodecPolicy f184547b = CodecPolicy.LENIENT;

    /* JADX INFO: renamed from: a */
    private final Charset f184548a;

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be encoded using BCodec");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public String mo161974b(String str) {
        if (str == null) {
            return null;
        }
        return m162157f(str, m162158g());
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* JADX INFO: renamed from: c */
    protected byte[] mo162155c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.m161982s(bArr);
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* JADX INFO: renamed from: e */
    protected String mo162156e() {
        return "B";
    }

    /* JADX INFO: renamed from: f */
    public String m162157f(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return m162170d(str, charset);
    }

    /* JADX INFO: renamed from: g */
    public Charset m162158g() {
        return this.f184548a;
    }
}
