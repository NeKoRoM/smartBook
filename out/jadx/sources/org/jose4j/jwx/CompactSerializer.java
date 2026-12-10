package org.jose4j.jwx;

/* JADX INFO: loaded from: classes13.dex */
public class CompactSerializer {
    /* JADX INFO: renamed from: a */
    public static String[] m164010a(String str) {
        String[] strArrSplit = str.split("\\.");
        if (!str.endsWith(".")) {
            return strArrSplit;
        }
        String[] strArr = new String[strArrSplit.length + 1];
        System.arraycopy(strArrSplit, 0, strArr, 0, strArrSplit.length);
        strArr[strArrSplit.length] = "";
        return strArr;
    }

    /* JADX INFO: renamed from: b */
    public static String m164011b(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (str == null) {
                str = "";
            }
            sb.append(str);
            if (i3 != strArr.length - 1) {
                sb.append(".");
            }
        }
        return sb.toString();
    }
}
