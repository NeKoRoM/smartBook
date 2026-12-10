package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes14.dex */
public class CharUtils {

    /* JADX INFO: renamed from: a */
    private static final String[] f185310a = new String[128];

    /* JADX INFO: renamed from: b */
    private static final char[] f185311b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    static {
        char c3 = 0;
        while (true) {
            String[] strArr = f185310a;
            if (c3 >= strArr.length) {
                return;
            }
            strArr[c3] = String.valueOf(c3);
            c3 = (char) (c3 + 1);
        }
    }
}
