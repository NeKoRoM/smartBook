package org.jose4j.lang;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes4.dex */
public class StringUtil {
    /* JADX INFO: renamed from: a */
    public static byte[] m164079a(String str) {
        return m164080b(str, C16907C.ASCII_NAME);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m164080b(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            throw m164082d(str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m164081c(String str) {
        return m164080b(str, C16907C.UTF8_NAME);
    }

    /* JADX INFO: renamed from: d */
    private static IllegalStateException m164082d(String str) {
        return new IllegalStateException("Unknown or unsupported character set name: " + str);
    }

    /* JADX INFO: renamed from: e */
    public static String m164083e(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            throw m164082d(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m164084f(byte[] bArr) {
        return m164083e(bArr, C16907C.UTF8_NAME);
    }
}
