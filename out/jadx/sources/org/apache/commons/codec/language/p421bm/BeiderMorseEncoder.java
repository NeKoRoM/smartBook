package org.apache.commons.codec.language.p421bm;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes9.dex */
public class BeiderMorseEncoder implements StringEncoder {

    /* JADX INFO: renamed from: a */
    private PhoneticEngine f184483a;

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("BeiderMorseEncoder encode parameter is not of type String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public String mo161974b(String str) {
        if (str == null) {
            return null;
        }
        return this.f184483a.m162116b(str);
    }
}
