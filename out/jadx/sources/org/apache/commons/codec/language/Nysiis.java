package org.apache.commons.codec.language;

import java.util.regex.Pattern;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes5.dex */
public class Nysiis implements StringEncoder {

    /* JADX INFO: renamed from: b */
    private static final char[] f184456b = {'A'};

    /* JADX INFO: renamed from: c */
    private static final char[] f184457c = {'A', 'F'};

    /* JADX INFO: renamed from: d */
    private static final char[] f184458d = {'C'};

    /* JADX INFO: renamed from: e */
    private static final char[] f184459e = {'F', 'F'};

    /* JADX INFO: renamed from: f */
    private static final char[] f184460f = {'G'};

    /* JADX INFO: renamed from: g */
    private static final char[] f184461g = {'N'};

    /* JADX INFO: renamed from: h */
    private static final char[] f184462h = {'N', 'N'};

    /* JADX INFO: renamed from: i */
    private static final char[] f184463i = {'S'};

    /* JADX INFO: renamed from: j */
    private static final char[] f184464j = {'S', 'S', 'S'};

    /* JADX INFO: renamed from: k */
    private static final Pattern f184465k = Pattern.compile("^MAC");

    /* JADX INFO: renamed from: l */
    private static final Pattern f184466l = Pattern.compile("^KN");

    /* JADX INFO: renamed from: m */
    private static final Pattern f184467m = Pattern.compile("^K");

    /* JADX INFO: renamed from: n */
    private static final Pattern f184468n = Pattern.compile("^(PH|PF)");

    /* JADX INFO: renamed from: o */
    private static final Pattern f184469o = Pattern.compile("^SCH");

    /* JADX INFO: renamed from: p */
    private static final Pattern f184470p = Pattern.compile("(EE|IE)$");

    /* JADX INFO: renamed from: q */
    private static final Pattern f184471q = Pattern.compile("(DT|RT|RD|NT|ND)$");

    /* JADX INFO: renamed from: a */
    private final boolean f184472a;

    /* JADX INFO: renamed from: d */
    private static boolean m162089d(char c3) {
        return c3 == 'A' || c3 == 'E' || c3 == 'I' || c3 == 'O' || c3 == 'U';
    }

    /* JADX INFO: renamed from: f */
    private static char[] m162090f(char c3, char c4, char c5, char c6) {
        if (c4 == 'E' && c5 == 'V') {
            return f184457c;
        }
        if (m162089d(c4)) {
            return f184456b;
        }
        if (c4 == 'Q') {
            return f184460f;
        }
        if (c4 == 'Z') {
            return f184463i;
        }
        if (c4 == 'M') {
            return f184461g;
        }
        if (c4 == 'K') {
            return c5 == 'N' ? f184462h : f184458d;
        }
        if (c4 == 'S' && c5 == 'C' && c6 == 'H') {
            return f184464j;
        }
        if (c4 == 'P' && c5 == 'H') {
            return f184459e;
        }
        if (c4 != 'H' || (m162089d(c3) && m162089d(c5))) {
            return (c4 == 'W' && m162089d(c3)) ? new char[]{c3} : new char[]{c4};
        }
        return new char[]{c3};
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m162092e((String) obj);
        }
        throw new EncoderException("Parameter supplied to Nysiis encode is not of type java.lang.String");
    }

    /* JADX INFO: renamed from: c */
    public boolean m162091c() {
        return this.f184472a;
    }

    /* JADX INFO: renamed from: e */
    public String m162092e(String str) {
        if (str == null) {
            return null;
        }
        String strM162098a = SoundexUtils.m162098a(str);
        if (strM162098a.length() == 0) {
            return strM162098a;
        }
        String strReplaceFirst = f184471q.matcher(f184470p.matcher(f184469o.matcher(f184468n.matcher(f184467m.matcher(f184466l.matcher(f184465k.matcher(strM162098a).replaceFirst("MCC")).replaceFirst("NN")).replaceFirst("C")).replaceFirst("FF")).replaceFirst("SSS")).replaceFirst("Y")).replaceFirst("D");
        StringBuilder sb = new StringBuilder(strReplaceFirst.length());
        sb.append(strReplaceFirst.charAt(0));
        char[] charArray = strReplaceFirst.toCharArray();
        int length = charArray.length;
        int i3 = 1;
        while (i3 < length) {
            int i4 = i3 - 1;
            char[] cArrM162090f = m162090f(charArray[i4], charArray[i3], i3 < length + (-1) ? charArray[i3 + 1] : ' ', i3 < length + (-2) ? charArray[i3 + 2] : ' ');
            System.arraycopy(cArrM162090f, 0, charArray, i3, cArrM162090f.length);
            char c3 = charArray[i3];
            if (c3 != charArray[i4]) {
                sb.append(c3);
            }
            i3++;
        }
        if (sb.length() > 1) {
            char cCharAt = sb.charAt(sb.length() - 1);
            if (cCharAt == 'S') {
                sb.deleteCharAt(sb.length() - 1);
                cCharAt = sb.charAt(sb.length() - 1);
            }
            if (sb.length() > 2 && sb.charAt(sb.length() - 2) == 'A' && cCharAt == 'Y') {
                sb.deleteCharAt(sb.length() - 2);
            }
            if (cCharAt == 'A') {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        String string = sb.toString();
        return m162091c() ? string.substring(0, Math.min(6, string.length())) : string;
    }
}
