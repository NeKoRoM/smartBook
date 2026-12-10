package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class Caverphone implements StringEncoder {

    /* JADX INFO: renamed from: a */
    private final Caverphone2 f184419a;

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m162010c((String) obj);
        }
        throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
    }

    /* JADX INFO: renamed from: c */
    public String m162010c(String str) {
        return this.f184419a.mo161974b(str);
    }
}
