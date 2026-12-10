package com.json.environment;

import com.json.C13582i9;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Locale;

/* JADX INFO: loaded from: classes11.dex */
public class StringUtils {
    public static String decodeURI(String str) {
        try {
            return URLDecoder.decode(str, C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    public static String encodeURI(String str) {
        try {
            return URLEncoder.encode(str, C16907C.UTF8_NAME).replace("+", "%20");
        } catch (UnsupportedEncodingException e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    public static String toLowerCase(String str) {
        return str == null ? "" : str.toLowerCase(Locale.ENGLISH);
    }

    public static String toUpperCase(String str) {
        return str == null ? "" : str.toUpperCase(Locale.ENGLISH);
    }
}
