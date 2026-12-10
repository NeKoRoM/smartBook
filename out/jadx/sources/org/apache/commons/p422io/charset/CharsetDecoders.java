package org.apache.commons.p422io.charset;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: loaded from: classes9.dex */
public final class CharsetDecoders {
    /* JADX INFO: renamed from: a */
    public static CharsetDecoder m162322a(CharsetDecoder charsetDecoder) {
        return charsetDecoder != null ? charsetDecoder : Charset.defaultCharset().newDecoder();
    }
}
