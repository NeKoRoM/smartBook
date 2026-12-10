package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes4.dex */
public class RefinedSoundex implements StringEncoder {

    /* JADX INFO: renamed from: b */
    private static final char[] f184473b = "01360240043788015936020505".toCharArray();

    /* JADX INFO: renamed from: c */
    public static final RefinedSoundex f184474c = new RefinedSoundex();

    /* JADX INFO: renamed from: a */
    private final char[] f184475a = f184473b;

    @Override // org.apache.commons.codec.Encoder
    /* JADX INFO: renamed from: a */
    public Object mo161972a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m162094d((String) obj);
        }
        throw new EncoderException("Parameter supplied to RefinedSoundex encode is not of type java.lang.String");
    }

    /* JADX INFO: renamed from: c */
    char m162093c(char c3) {
        if (Character.isLetter(c3)) {
            return this.f184475a[Character.toUpperCase(c3) - 'A'];
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: d */
    public String m162094d(String str) {
        if (str == null) {
            return null;
        }
        String strM162098a = SoundexUtils.m162098a(str);
        if (strM162098a.length() == 0) {
            return strM162098a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strM162098a.charAt(0));
        char c3 = '*';
        for (int i3 = 0; i3 < strM162098a.length(); i3++) {
            char cM162093c = m162093c(strM162098a.charAt(i3));
            if (cM162093c != c3) {
                if (cM162093c != 0) {
                    sb.append(cM162093c);
                }
                c3 = cM162093c;
            }
        }
        return sb.toString();
    }
}
