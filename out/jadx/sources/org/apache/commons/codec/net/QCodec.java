package org.apache.commons.codec.net;

import com.google.android.gms.drive.MetadataChangeSet;
import java.nio.charset.Charset;
import java.util.BitSet;
import okhttp3.internal.p420ws.WebSocketProtocol;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringDecoder;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes10.dex */
public class QCodec extends RFC1522Codec implements StringEncoder, StringDecoder {

    /* JADX INFO: renamed from: c */
    private static final BitSet f184549c;

    /* JADX INFO: renamed from: a */
    private final Charset f184550a;

    /* JADX INFO: renamed from: b */
    private boolean f184551b;

    static {
        BitSet bitSet = new BitSet(256);
        f184549c = bitSet;
        bitSet.set(32);
        bitSet.set(33);
        bitSet.set(34);
        bitSet.set(35);
        bitSet.set(36);
        bitSet.set(37);
        bitSet.set(38);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        bitSet.set(42);
        bitSet.set(43);
        bitSet.set(44);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(47);
        for (int i3 = 48; i3 <= 57; i3++) {
            f184549c.set(i3);
        }
        BitSet bitSet2 = f184549c;
        bitSet2.set(58);
        bitSet2.set(59);
        bitSet2.set(60);
        bitSet2.set(62);
        bitSet2.set(64);
        for (int i4 = 65; i4 <= 90; i4++) {
            f184549c.set(i4);
        }
        BitSet bitSet3 = f184549c;
        bitSet3.set(91);
        bitSet3.set(92);
        bitSet3.set(93);
        bitSet3.set(94);
        bitSet3.set(96);
        for (int i5 = 97; i5 <= 122; i5++) {
            f184549c.set(i5);
        }
        BitSet bitSet4 = f184549c;
        bitSet4.set(123);
        bitSet4.set(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        bitSet4.set(125);
        bitSet4.set(WebSocketProtocol.PAYLOAD_SHORT);
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("Objects of type " + obj.getClass().getName() + " cannot be encoded using Q codec");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public String mo161974b(String str) {
        if (str == null) {
            return null;
        }
        return m162159f(str, m162160g());
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* JADX INFO: renamed from: c */
    protected byte[] mo162155c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArrM162163g = QuotedPrintableCodec.m162163g(f184549c, bArr);
        if (this.f184551b) {
            for (int i3 = 0; i3 < bArrM162163g.length; i3++) {
                if (bArrM162163g[i3] == 32) {
                    bArrM162163g[i3] = 95;
                }
            }
        }
        return bArrM162163g;
    }

    @Override // org.apache.commons.codec.net.RFC1522Codec
    /* JADX INFO: renamed from: e */
    protected String mo162156e() {
        return "Q";
    }

    /* JADX INFO: renamed from: f */
    public String m162159f(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return m162170d(str, charset);
    }

    /* JADX INFO: renamed from: g */
    public Charset m162160g() {
        return this.f184550a;
    }
}
