package org.jsoup.helper;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class DataUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f186501a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");

    /* JADX INFO: renamed from: b */
    public static final Charset f186502b;

    /* JADX INFO: renamed from: c */
    static final String f186503c;

    /* JADX INFO: renamed from: d */
    private static final char[] f186504d;

    private static class BomCharset {
    }

    static {
        Charset charsetForName = Charset.forName(C16907C.UTF8_NAME);
        f186502b = charsetForName;
        f186503c = charsetForName.name();
        f186504d = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }
}
