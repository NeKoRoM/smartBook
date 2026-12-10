package org.apache.commons.p422io;

import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class FilenameUtils {

    /* JADX INFO: renamed from: a */
    private static final String[] f184616a = new String[0];

    /* JADX INFO: renamed from: b */
    public static final String f184617b = Character.toString('.');

    /* JADX INFO: renamed from: c */
    private static final char f184618c;

    /* JADX INFO: renamed from: d */
    private static final char f184619d;

    /* JADX INFO: renamed from: e */
    private static final Pattern f184620e;

    /* JADX INFO: renamed from: f */
    private static final Pattern f184621f;

    static {
        char c3 = File.separatorChar;
        f184618c = c3;
        f184619d = m162223a(c3);
        f184620e = Pattern.compile("^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$");
        f184621f = Pattern.compile("^[a-zA-Z0-9][a-zA-Z0-9-]*$");
    }

    /* JADX INFO: renamed from: a */
    static char m162223a(char c3) {
        if (c3 == '/') {
            return '\\';
        }
        if (c3 == '\\') {
            return '/';
        }
        throw new IllegalArgumentException(String.valueOf(c3));
    }

    /* JADX INFO: renamed from: b */
    private static int m162224b(String str) {
        int iLastIndexOf = str.lastIndexOf(f184618c);
        int iLastIndexOf2 = str.lastIndexOf(f184619d);
        if (iLastIndexOf != -1) {
            return iLastIndexOf2 == -1 ? iLastIndexOf + 1 : Math.max(iLastIndexOf, iLastIndexOf2) + 1;
        }
        if (iLastIndexOf2 == -1) {
            return 0;
        }
        return iLastIndexOf2 + 1;
    }

    /* JADX INFO: renamed from: c */
    public static String m162225c(String str) {
        if (str == null) {
            return null;
        }
        int iM162226d = m162226d(str);
        return iM162226d == -1 ? "" : str.substring(iM162226d + 1);
    }

    /* JADX INFO: renamed from: d */
    public static int m162226d(String str) {
        if (str == null) {
            return -1;
        }
        if (m162228f() && str.indexOf(58, m162224b(str)) != -1) {
            throw new IllegalArgumentException("NTFS ADS separator (':') in file name is forbidden.");
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (m162227e(str) > iLastIndexOf) {
            return -1;
        }
        return iLastIndexOf;
    }

    /* JADX INFO: renamed from: e */
    public static int m162227e(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    /* JADX INFO: renamed from: f */
    static boolean m162228f() {
        return f184618c == '\\';
    }

    /* JADX INFO: renamed from: g */
    static String[] m162229g(String str) {
        if (str.indexOf(63) == -1 && str.indexOf(42) == -1) {
            return new String[]{str};
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = charArray.length;
        int i3 = 0;
        char c3 = 0;
        while (i3 < length) {
            char c4 = charArray[i3];
            if (c4 == '?' || c4 == '*') {
                if (sb.length() != 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
                if (c4 == '?') {
                    arrayList.add("?");
                } else if (c3 != '*') {
                    arrayList.add("*");
                }
            } else {
                sb.append(c4);
            }
            i3++;
            c3 = c4;
        }
        if (sb.length() != 0) {
            arrayList.add(sb.toString());
        }
        return (String[]) arrayList.toArray(f184616a);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m162230h(String str, String str2) {
        return m162231i(str, str2, IOCase.SENSITIVE);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m162231i(String str, String str2, IOCase iOCase) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            IOCase iOCaseM162233j = IOCase.m162233j(iOCase, IOCase.SENSITIVE);
            String[] strArrM162229g = m162229g(str2);
            ArrayDeque arrayDeque = new ArrayDeque(strArrM162229g.length);
            boolean z2 = false;
            int length = 0;
            int i3 = 0;
            do {
                if (!arrayDeque.isEmpty()) {
                    int[] iArr = (int[]) arrayDeque.pop();
                    i3 = iArr[0];
                    length = iArr[1];
                    z2 = true;
                }
                while (i3 < strArrM162229g.length) {
                    if (strArrM162229g[i3].equals("?")) {
                        length++;
                        if (length > str.length()) {
                            break;
                        }
                        z2 = false;
                        i3++;
                    } else {
                        if (strArrM162229g[i3].equals("*")) {
                            if (i3 == strArrM162229g.length - 1) {
                                length = str.length();
                            }
                            z2 = true;
                        } else if (z2) {
                            length = iOCaseM162233j.m162237e(str, length, strArrM162229g[i3]);
                            if (length == -1) {
                                break;
                            }
                            int iM162237e = iOCaseM162233j.m162237e(str, length + 1, strArrM162229g[i3]);
                            if (iM162237e >= 0) {
                                arrayDeque.push(new int[]{i3, iM162237e});
                            }
                            length += strArrM162229g[i3].length();
                            z2 = false;
                        } else {
                            if (!iOCaseM162233j.m162238g(str, length, strArrM162229g[i3])) {
                                break;
                            }
                            length += strArrM162229g[i3].length();
                            z2 = false;
                        }
                        i3++;
                    }
                }
                if (i3 == strArrM162229g.length && length == str.length()) {
                    return true;
                }
            } while (!arrayDeque.isEmpty());
        }
        return false;
    }
}
