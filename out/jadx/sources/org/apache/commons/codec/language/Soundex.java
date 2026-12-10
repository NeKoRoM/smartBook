package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes6.dex */
public class Soundex implements StringEncoder {

    /* JADX INFO: renamed from: d */
    private static final char[] f184476d = "01230120022455012623010202".toCharArray();

    /* JADX INFO: renamed from: e */
    public static final Soundex f184477e = new Soundex();

    /* JADX INFO: renamed from: f */
    public static final Soundex f184478f = new Soundex("01230120022455012623010202", false);

    /* JADX INFO: renamed from: g */
    public static final Soundex f184479g = new Soundex("-123-12--22455-12623-1-2-2");

    /* JADX INFO: renamed from: a */
    private int f184480a;

    /* JADX INFO: renamed from: b */
    private final char[] f184481b;

    /* JADX INFO: renamed from: c */
    private final boolean f184482c;

    public Soundex() {
        this.f184480a = 4;
        this.f184481b = f184476d;
        this.f184482c = true;
    }

    public Soundex(String str) {
        this.f184480a = 4;
        char[] charArray = str.toCharArray();
        this.f184481b = charArray;
        this.f184482c = !m162095c(charArray);
    }

    public Soundex(String str, boolean z2) {
        this.f184480a = 4;
        this.f184481b = str.toCharArray();
        this.f184482c = z2;
    }

    /* JADX INFO: renamed from: c */
    private boolean m162095c(char[] cArr) {
        for (char c3 : cArr) {
            if (c3 == '-') {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private char m162096d(char c3) {
        int i3 = c3 - 'A';
        if (i3 >= 0) {
            char[] cArr = this.f184481b;
            if (i3 < cArr.length) {
                return cArr[i3];
            }
        }
        throw new IllegalArgumentException("The character is not mapped: " + c3 + " (index=" + i3 + ")");
    }

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m162097e((String) obj);
        }
        throw new EncoderException("Parameter supplied to Soundex encode is not of type java.lang.String");
    }

    /* JADX INFO: renamed from: e */
    public String m162097e(String str) {
        char cM162096d;
        if (str == null) {
            return null;
        }
        String strM162098a = SoundexUtils.m162098a(str);
        if (strM162098a.length() == 0) {
            return strM162098a;
        }
        char[] cArr = {'0', '0', '0', '0'};
        char cCharAt = strM162098a.charAt(0);
        cArr[0] = cCharAt;
        char cM162096d2 = m162096d(cCharAt);
        int i3 = 1;
        for (int i4 = 1; i4 < strM162098a.length() && i3 < 4; i4++) {
            char cCharAt2 = strM162098a.charAt(i4);
            if ((!this.f184482c || (cCharAt2 != 'H' && cCharAt2 != 'W')) && (cM162096d = m162096d(cCharAt2)) != '-') {
                if (cM162096d != '0' && cM162096d != cM162096d2) {
                    cArr[i3] = cM162096d;
                    i3++;
                }
                cM162096d2 = cM162096d;
            }
        }
        return new String(cArr);
    }
}
