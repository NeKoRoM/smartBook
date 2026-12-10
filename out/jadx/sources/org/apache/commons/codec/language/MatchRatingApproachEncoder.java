package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes2.dex */
public class MatchRatingApproachEncoder implements StringEncoder {

    /* JADX INFO: renamed from: a */
    private static final String[] f184454a = {"BB", "CC", "DD", "FF", "GG", "HH", "JJ", "KK", "LL", "MM", "NN", "PP", "QQ", "RR", "SS", "TT", "VV", "WW", "XX", "YY", "ZZ"};

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public final Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return mo161974b((String) obj);
        }
        throw new EncoderException("Parameter supplied to Match Rating Approach encoder is not of type java.lang.String");
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* JADX INFO: renamed from: b */
    public final String mo161974b(String str) {
        return (str == null || "".equalsIgnoreCase(str) || " ".equalsIgnoreCase(str) || str.length() == 1) ? "" : m162077d(m162080g(m162081h(m162076c(str))));
    }

    /* JADX INFO: renamed from: c */
    String m162076c(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        String[] strArr = {"\\-", "[&]", "\\'", "\\.", "[\\,]"};
        for (int i3 = 0; i3 < 5; i3++) {
            upperCase = upperCase.replaceAll(strArr[i3], "");
        }
        return m162079f(upperCase).replaceAll("\\s+", "");
    }

    /* JADX INFO: renamed from: d */
    String m162077d(String str) {
        int length = str.length();
        if (length <= 6) {
            return str;
        }
        return str.substring(0, 3) + str.substring(length - 3, length);
    }

    /* JADX INFO: renamed from: e */
    boolean m162078e(String str) {
        return str.equalsIgnoreCase("E") || str.equalsIgnoreCase("A") || str.equalsIgnoreCase("O") || str.equalsIgnoreCase("I") || str.equalsIgnoreCase("U");
    }

    /* JADX INFO: renamed from: f */
    String m162079f(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            int iIndexOf = "ÀàÈèÌìÒòÙùÁáÉéÍíÓóÚúÝýÂâÊêÎîÔôÛûŶŷÃãÕõÑñÄäËëÏïÖöÜüŸÿÅåÇçŐőŰű".indexOf(cCharAt);
            if (iIndexOf > -1) {
                sb.append("AaEeIiOoUuAaEeIiOoUuYyAaEeIiOoUuYyAaOoNnAaEeIiOoUuYyAaCcOoUu".charAt(iIndexOf));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    String m162080g(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        for (String str2 : f184454a) {
            if (upperCase.contains(str2)) {
                upperCase = upperCase.replace(str2, str2.substring(0, 1));
            }
        }
        return upperCase;
    }

    /* JADX INFO: renamed from: h */
    String m162081h(String str) {
        String strSubstring = str.substring(0, 1);
        String strReplaceAll = str.replaceAll("A", "").replaceAll("E", "").replaceAll("I", "").replaceAll("O", "").replaceAll("U", "").replaceAll("\\s{2,}\\b", " ");
        if (!m162078e(strSubstring)) {
            return strReplaceAll;
        }
        return strSubstring + strReplaceAll;
    }
}
