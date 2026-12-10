package com.iab.omid.library.corpmailru;

import com.iab.omid.library.corpmailru.p206d.C12741e;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.c */
/* JADX INFO: loaded from: classes2.dex */
class C12732c {

    /* JADX INFO: renamed from: a */
    private static final Pattern f94833a = Pattern.compile("<(head)( [^>]*)?>", 2);

    /* JADX INFO: renamed from: b */
    private static final Pattern f94834b = Pattern.compile("<(head)( [^>]*)?/>", 2);

    /* JADX INFO: renamed from: c */
    private static final Pattern f94835c = Pattern.compile("<(body)( [^>]*?)?>", 2);

    /* JADX INFO: renamed from: d */
    private static final Pattern f94836d = Pattern.compile("<(body)( [^>]*?)?/>", 2);

    /* JADX INFO: renamed from: e */
    private static final Pattern f94837e = Pattern.compile("<(html)( [^>]*?)?>", 2);

    /* JADX INFO: renamed from: f */
    private static final Pattern f94838f = Pattern.compile("<(html)( [^>]*?)?/>", 2);

    /* JADX INFO: renamed from: g */
    private static final Pattern f94839g = Pattern.compile("<!DOCTYPE [^>]*>", 2);

    /* JADX INFO: renamed from: a */
    public static String m89756a(String str, String str2) {
        return m89760b(str2, "<script type=\"text/javascript\">" + str + "</script>");
    }

    /* JADX INFO: renamed from: a */
    private static boolean m89757a(int i3, int[][] iArr) {
        if (iArr != null) {
            for (int[] iArr2 : iArr) {
                if (i3 >= iArr2[0] && i3 <= iArr2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m89758a(String str, StringBuilder sb, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i3 = 0;
        while (matcher.find(i3)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (!m89757a(iStart, iArr)) {
                sb.append(str.substring(0, matcher.end()));
                sb.append(str2);
                sb.append(str.substring(matcher.end()));
                return true;
            }
            i3 = iEnd;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static int[][] m89759a(String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int iIndexOf = str.indexOf("<!--", i3);
            if (iIndexOf >= 0) {
                int iIndexOf2 = str.indexOf("-->", iIndexOf);
                if (iIndexOf2 >= 0) {
                    arrayList.add(new int[]{iIndexOf, iIndexOf2});
                    i3 = iIndexOf2 + 3;
                } else {
                    arrayList.add(new int[]{iIndexOf, length});
                }
            }
            i3 = length;
        }
        return (int[][]) arrayList.toArray((int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 2));
    }

    /* JADX INFO: renamed from: b */
    public static String m89760b(String str, String str2) {
        C12741e.m89798a(str, "HTML is null or empty");
        int[][] iArrM89759a = m89759a(str);
        StringBuilder sb = new StringBuilder(str.length() + str2.length() + 16);
        if (!m89761b(str, sb, f94834b, str2, iArrM89759a) && !m89758a(str, sb, f94833a, str2, iArrM89759a) && !m89761b(str, sb, f94836d, str2, iArrM89759a) && !m89758a(str, sb, f94835c, str2, iArrM89759a) && !m89761b(str, sb, f94838f, str2, iArrM89759a) && !m89758a(str, sb, f94837e, str2, iArrM89759a) && !m89758a(str, sb, f94839g, str2, iArrM89759a)) {
            return str2 + str;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static boolean m89761b(String str, StringBuilder sb, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i3 = 0;
        while (matcher.find(i3)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (!m89757a(iStart, iArr)) {
                sb.append(str.substring(0, matcher.end() - 2));
                sb.append(">");
                sb.append(str2);
                sb.append("</");
                sb.append(matcher.group(1));
                sb.append(">");
                sb.append(str.substring(matcher.end()));
                return true;
            }
            i3 = iEnd;
        }
        return false;
    }
}
