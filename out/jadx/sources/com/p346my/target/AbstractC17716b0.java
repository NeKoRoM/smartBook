package com.p346my.target;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.b0 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC17716b0 {
    /* JADX INFO: renamed from: a */
    public static String m116474a(List list) {
        return TextUtils.join(StringUtils.COMMA, list);
    }

    /* JADX INFO: renamed from: a */
    public static String m116475a(String[] strArr) {
        return strArr == null ? "" : TextUtils.join(StringUtils.COMMA, strArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m116476a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int[] m116477a(int... iArr) {
        Arrays.sort(iArr);
        return iArr;
    }
}
