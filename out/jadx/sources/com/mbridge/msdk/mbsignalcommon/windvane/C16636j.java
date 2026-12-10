package com.mbridge.msdk.mbsignalcommon.windvane;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C16636j {

    /* JADX INFO: renamed from: a */
    private static final String[] f124175a = {"wv_hybrid:", "mraid:", "ssp:", "mvb_hybrid:"};

    /* JADX INFO: renamed from: b */
    private static final Pattern f124176b = Pattern.compile("hybrid://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* JADX INFO: renamed from: c */
    private static final Pattern f124177c = Pattern.compile("mraid://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* JADX INFO: renamed from: d */
    private static final Pattern f124178d = Pattern.compile("ssp://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* JADX INFO: renamed from: e */
    private static final Pattern f124179e = Pattern.compile("mv://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* JADX INFO: renamed from: f */
    private static Map<String, String> f124180f = new HashMap();

    static {
        for (EnumC16631e enumC16631e : EnumC16631e.values()) {
            f124180f.put(enumC16631e.m113550a(), enumC16631e.m113551b());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m113563a(String str) {
        for (String str2 : f124175a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static Pattern m113564b(String str) {
        if ("wv_hybrid:".equals(str)) {
            return f124179e;
        }
        if ("mraid:".equals(str)) {
            return f124177c;
        }
        if ("ssp:".equals(str)) {
            return f124178d;
        }
        if ("mvb_hybrid:".equals(str)) {
            return f124179e;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m113565c(String str) {
        char[] cArr = {'\'', '\\'};
        StringBuffer stringBuffer = new StringBuffer(1000);
        stringBuffer.setLength(0);
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt <= 255) {
                int i4 = 0;
                while (true) {
                    if (i4 >= 2) {
                        stringBuffer.append(cCharAt);
                        break;
                    }
                    if (cArr[i4] == cCharAt) {
                        stringBuffer.append("\\" + cCharAt);
                        break;
                    }
                    i4++;
                }
            } else {
                stringBuffer.append("\\u");
                String upperCase = Integer.toHexString(cCharAt >>> '\b').toUpperCase();
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                String upperCase2 = Integer.toHexString(cCharAt & 255).toUpperCase();
                if (upperCase2.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase2);
            }
        }
        return new String(stringBuffer);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m113566d(String str) {
        return m113567e(str).startsWith("image");
    }

    /* JADX INFO: renamed from: e */
    public static String m113567e(String str) {
        String str2 = f124180f.get(m113568f(str));
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: f */
    private static String m113568f(String str) {
        String path;
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (path = Uri.parse(str).getPath()) == null || (iLastIndexOf = path.lastIndexOf(".")) == -1) ? "" : path.substring(iLastIndexOf + 1);
    }
}
