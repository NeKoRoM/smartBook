package com.iab.omid.library.mmadbridge;

import com.iab.omid.library.mmadbridge.utils.C12840g;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.c */
/* JADX INFO: loaded from: classes8.dex */
class C12811c {

    /* JADX INFO: renamed from: a */
    private static final Pattern f95043a = Pattern.compile("<(head)( [^>]*)?>", 2);

    /* JADX INFO: renamed from: b */
    private static final Pattern f95044b = Pattern.compile("<(head)( [^>]*)?/>", 2);

    /* JADX INFO: renamed from: c */
    private static final Pattern f95045c = Pattern.compile("<(body)( [^>]*?)?>", 2);

    /* JADX INFO: renamed from: d */
    private static final Pattern f95046d = Pattern.compile("<(body)( [^>]*?)?/>", 2);

    /* JADX INFO: renamed from: e */
    private static final Pattern f95047e = Pattern.compile("<(html)( [^>]*?)?>", 2);

    /* JADX INFO: renamed from: f */
    private static final Pattern f95048f = Pattern.compile("<(html)( [^>]*?)?/>", 2);

    /* JADX INFO: renamed from: g */
    private static final Pattern f95049g = Pattern.compile("<!DOCTYPE [^>]*>", 2);

    /* JADX INFO: renamed from: a */
    static String m90145a(String str, String str2) {
        C12840g.m90304a(str, "HTML is null or empty");
        int[][] iArrM90148a = m90148a(str);
        StringBuilder sb = new StringBuilder(str.length() + str2.length() + 16);
        if (!m90150b(str, sb, f95044b, str2, iArrM90148a) && !m90147a(str, sb, f95043a, str2, iArrM90148a) && !m90150b(str, sb, f95046d, str2, iArrM90148a) && !m90147a(str, sb, f95045c, str2, iArrM90148a) && !m90150b(str, sb, f95048f, str2, iArrM90148a) && !m90147a(str, sb, f95047e, str2, iArrM90148a) && !m90147a(str, sb, f95049g, str2, iArrM90148a)) {
            return str2 + str;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m90146a(int i3, int[][] iArr) {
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
    private static boolean m90147a(String str, StringBuilder sb, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i3 = 0;
        while (matcher.find(i3)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (!m90146a(iStart, iArr)) {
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
    private static int[][] m90148a(String str) {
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
    static String m90149b(String str, String str2) {
        return m90145a(str2, "<script type=\"text/javascript\">" + str + "</script>");
    }

    /* JADX INFO: renamed from: b */
    private static boolean m90150b(String str, StringBuilder sb, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i3 = 0;
        while (matcher.find(i3)) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (!m90146a(iStart, iArr)) {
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
