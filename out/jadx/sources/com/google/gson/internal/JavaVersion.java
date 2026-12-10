package com.google.gson.internal;

/* JADX INFO: loaded from: classes11.dex */
public final class JavaVersion {

    /* JADX INFO: renamed from: a */
    private static final int f92730a = m87193a();

    /* JADX INFO: renamed from: a */
    private static int m87193a() {
        return m87197e(System.getProperty("java.version"));
    }

    /* JADX INFO: renamed from: b */
    private static int m87194b(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb.append(cCharAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m87195c() {
        return f92730a >= 9;
    }

    /* JADX INFO: renamed from: d */
    private static int m87196d(String str) {
        try {
            String[] strArrSplit = str.split("[._]", 3);
            int i3 = Integer.parseInt(strArrSplit[0]);
            return (i3 != 1 || strArrSplit.length <= 1) ? i3 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    static int m87197e(String str) {
        int iM87196d = m87196d(str);
        if (iM87196d == -1) {
            iM87196d = m87194b(str);
        }
        if (iM87196d == -1) {
            return 6;
        }
        return iM87196d;
    }
}
