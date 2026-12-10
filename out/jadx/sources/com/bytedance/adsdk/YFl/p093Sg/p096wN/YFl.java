package com.bytedance.adsdk.YFl.p093Sg.p096wN;

/* JADX INFO: loaded from: classes5.dex */
public class YFl {
    public static boolean AlY(char c3) {
        return '+' == c3 || '-' == c3 || '*' == c3 || '/' == c3 || '%' == c3 || '=' == c3 || '>' == c3 || '<' == c3 || '!' == c3 || '&' == c3 || '|' == c3 || '?' == c3 || ':' == c3;
    }

    /* JADX INFO: renamed from: Sg */
    public static boolean m56457Sg(char c3) {
        if (c3 < 'A' || c3 > 'Z') {
            return c3 >= 'a' && c3 <= 'z';
        }
        return true;
    }

    public static boolean YFl(char c3) {
        return c3 == ' ';
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m56458tN(char c3) {
        return c3 >= '0' && c3 <= '9';
    }
}
