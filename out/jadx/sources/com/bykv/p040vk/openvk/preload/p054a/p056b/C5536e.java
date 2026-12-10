package com.bykv.p040vk.openvk.preload.p054a.p056b;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.e */
/* JADX INFO: loaded from: classes14.dex */
public final class C5536e {

    /* JADX INFO: renamed from: a */
    private static final int f62509a;

    static {
        String property = System.getProperty("java.version");
        int iM55885a = m55885a(property);
        if (iM55885a == -1) {
            iM55885a = m55886b(property);
        }
        if (iM55885a == -1) {
            iM55885a = 6;
        }
        f62509a = iM55885a;
    }

    /* JADX INFO: renamed from: a */
    public static int m55884a() {
        return f62509a;
    }

    /* JADX INFO: renamed from: a */
    private static int m55885a(String str) {
        try {
            String[] strArrSplit = str.split("[._]");
            int i3 = Integer.parseInt(strArrSplit[0]);
            return (i3 != 1 || strArrSplit.length <= 1) ? i3 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m55886b(String str) {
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

    /* JADX INFO: renamed from: b */
    public static boolean m55887b() {
        return f62509a >= 9;
    }
}
