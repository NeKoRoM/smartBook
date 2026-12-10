package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Ascii {
    /* JADX INFO: renamed from: a */
    public static boolean m79165a(CharSequence charSequence, CharSequence charSequence2) {
        int iM79166b;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = charSequence.charAt(i3);
            char cCharAt2 = charSequence2.charAt(i3);
            if (cCharAt != cCharAt2 && ((iM79166b = m79166b(cCharAt)) >= 26 || iM79166b != m79166b(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static int m79166b(char c3) {
        return (char) ((c3 | ' ') - 97);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m79167c(char c3) {
        return c3 >= 'a' && c3 <= 'z';
    }

    /* JADX INFO: renamed from: d */
    public static boolean m79168d(char c3) {
        return c3 >= 'A' && c3 <= 'Z';
    }

    /* JADX INFO: renamed from: e */
    public static String m79169e(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            if (m79168d(str.charAt(i3))) {
                char[] charArray = str.toCharArray();
                while (i3 < length) {
                    char c3 = charArray[i3];
                    if (m79168d(c3)) {
                        charArray[i3] = (char) (c3 ^ ' ');
                    }
                    i3++;
                }
                return String.valueOf(charArray);
            }
            i3++;
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public static char m79170f(char c3) {
        return m79167c(c3) ? (char) (c3 ^ ' ') : c3;
    }

    /* JADX INFO: renamed from: g */
    public static String m79171g(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            if (m79167c(str.charAt(i3))) {
                char[] charArray = str.toCharArray();
                while (i3 < length) {
                    char c3 = charArray[i3];
                    if (m79167c(c3)) {
                        charArray[i3] = (char) (c3 ^ ' ');
                    }
                    i3++;
                }
                return String.valueOf(charArray);
            }
            i3++;
        }
        return str;
    }

    /* JADX INFO: renamed from: h */
    public static String m79172h(CharSequence charSequence, int i3, String str) {
        Preconditions.m79303q(charSequence);
        int length = i3 - str.length();
        Preconditions.m79294h(length >= 0, "maxLength (%s) must be >= length of the truncation indicator (%s)", i3, str.length());
        int length2 = charSequence.length();
        CharSequence charSequence2 = charSequence;
        if (length2 <= i3) {
            String string = charSequence.toString();
            int length3 = string.length();
            charSequence2 = string;
            if (length3 <= i3) {
                return string;
            }
        }
        StringBuilder sb = new StringBuilder(i3);
        sb.append(charSequence2, 0, length);
        sb.append(str);
        return sb.toString();
    }
}
