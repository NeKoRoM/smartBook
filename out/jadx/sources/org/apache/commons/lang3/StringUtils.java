package org.apache.commons.lang3;

import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class StringUtils {

    /* JADX INFO: renamed from: a */
    private static final Pattern f185404a = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    /* JADX INFO: renamed from: a */
    public static boolean m163091a(CharSequence charSequence, char... cArr) {
        if (!m163097g(charSequence) && !ArrayUtils.m163028j(cArr)) {
            int length = charSequence.length();
            int length2 = cArr.length;
            int i3 = length - 1;
            int i4 = length2 - 1;
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = charSequence.charAt(i5);
                for (int i6 = 0; i6 < length2; i6++) {
                    if (cArr[i6] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i6 == i4) {
                            return true;
                        }
                        if (i5 < i3 && cArr[i6 + 1] == charSequence.charAt(i5 + 1)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m163092b(CharSequence charSequence, char... cArr) {
        if (charSequence != null && cArr != null) {
            int length = charSequence.length();
            int i3 = length - 1;
            int length2 = cArr.length;
            int i4 = length2 - 1;
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = charSequence.charAt(i5);
                for (int i6 = 0; i6 < length2; i6++) {
                    if (cArr[i6] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i6 == i4) {
                            return false;
                        }
                        if (i5 < i3 && cArr[i6 + 1] == charSequence.charAt(i5 + 1)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m163093c(CharSequence charSequence, CharSequence charSequence2) {
        return m163094d(charSequence, charSequence2, false);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m163094d(CharSequence charSequence, CharSequence charSequence2, boolean z2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        return CharSequenceUtils.m163057b(charSequence, z2, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length());
    }

    /* JADX INFO: renamed from: e */
    public static int m163095e(CharSequence charSequence, CharSequence charSequence2, int i3) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return CharSequenceUtils.m163056a(charSequence, charSequence2, i3);
    }

    /* JADX INFO: renamed from: f */
    public static int m163096f(CharSequence charSequence, CharSequence charSequence2, int i3) {
        if (charSequence != null && charSequence2 != null) {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = (charSequence.length() - charSequence2.length()) + 1;
            if (i3 > length) {
                return -1;
            }
            if (charSequence2.length() == 0) {
                return i3;
            }
            while (i3 < length) {
                if (CharSequenceUtils.m163057b(charSequence, true, i3, charSequence2, 0, charSequence2.length())) {
                    return i3;
                }
                i3++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m163097g(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* JADX INFO: renamed from: h */
    public static String m163098h(String str, int i3, char c3) {
        if (str == null) {
            return null;
        }
        int length = i3 - str.length();
        if (length <= 0) {
            return str;
        }
        return length > 8192 ? m163099i(str, i3, String.valueOf(c3)) : m163100j(c3, length).concat(str);
    }

    /* JADX INFO: renamed from: i */
    public static String m163099i(String str, int i3, String str2) {
        if (str == null) {
            return null;
        }
        if (m163097g(str2)) {
            str2 = " ";
        }
        int length = str2.length();
        int length2 = i3 - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= 8192) {
            return m163098h(str, i3, str2.charAt(0));
        }
        if (length2 == length) {
            return str2.concat(str);
        }
        if (length2 < length) {
            return str2.substring(0, length2).concat(str);
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i4 = 0; i4 < length2; i4++) {
            cArr[i4] = charArray[i4 % length];
        }
        return new String(cArr).concat(str);
    }

    /* JADX INFO: renamed from: j */
    public static String m163100j(char c3, int i3) {
        if (i3 <= 0) {
            return "";
        }
        char[] cArr = new char[i3];
        Arrays.fill(cArr, c3);
        return new String(cArr);
    }

    /* JADX INFO: renamed from: k */
    public static String m163101k(String str, int i3) {
        if (str == null) {
            return null;
        }
        if (i3 <= 0) {
            return "";
        }
        int length = str.length();
        if (i3 == 1 || length == 0) {
            return str;
        }
        if (length == 1 && i3 <= 8192) {
            return m163100j(str.charAt(0), i3);
        }
        int i4 = length * i3;
        if (length == 1) {
            return m163100j(str.charAt(0), i3);
        }
        if (length != 2) {
            StringBuilder sb = new StringBuilder(i4);
            for (int i5 = 0; i5 < i3; i5++) {
                sb.append(str);
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char[] cArr = new char[i4];
        for (int i6 = (i3 * 2) - 2; i6 >= 0; i6 -= 2) {
            cArr[i6] = cCharAt;
            cArr[i6 + 1] = cCharAt2;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: l */
    public static String m163102l(String str, String str2, String str3) {
        return m163103m(str, str2, str3, -1);
    }

    /* JADX INFO: renamed from: m */
    public static String m163103m(String str, String str2, String str3, int i3) {
        return m163104n(str, str2, str3, i3, false);
    }

    /* JADX INFO: renamed from: n */
    private static String m163104n(String str, String str2, String str3, int i3, boolean z2) {
        if (m163097g(str) || m163097g(str2) || str3 == null || i3 == 0) {
            return str;
        }
        if (z2) {
            str2 = str2.toLowerCase();
        }
        int i4 = 0;
        int iM163096f = z2 ? m163096f(str, str2, 0) : m163095e(str, str2, 0);
        if (iM163096f == -1) {
            return str;
        }
        int length = str2.length();
        StringBuilder sb = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * (i3 < 0 ? 16 : Math.min(i3, 64))));
        while (iM163096f != -1) {
            sb.append((CharSequence) str, i4, iM163096f);
            sb.append(str3);
            i4 = iM163096f + length;
            i3--;
            if (i3 == 0) {
                break;
            }
            iM163096f = z2 ? m163096f(str, str2, i4) : m163095e(str, str2, i4);
        }
        sb.append((CharSequence) str, i4, str.length());
        return sb.toString();
    }
}
