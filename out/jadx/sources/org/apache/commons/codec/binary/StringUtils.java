package org.apache.commons.codec.binary;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public class StringUtils {
    /* JADX INFO: renamed from: a */
    private static String m162003a(byte[] bArr, Charset charset) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: b */
    public static String m162004b(byte[] bArr) {
        return m162003a(bArr, StandardCharsets.US_ASCII);
    }

    /* JADX INFO: renamed from: c */
    public static String m162005c(byte[] bArr) {
        return m162003a(bArr, StandardCharsets.UTF_8);
    }
}
