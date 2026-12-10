package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.my.target.ha */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC17830ha {
    /* JADX INFO: renamed from: a */
    public static Object m116946a(Context context, String str, Class cls) {
        try {
            return cls.cast(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str));
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("SystemUtils: exception when access to application info with key - " + str + ", " + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m116947a(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            AbstractC17864ja.m117087a("SystemUtils: value in system properties is null for " + str);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("SystemUtils: error occurred when getting value for property - " + str + ", " + th.getMessage());
        }
        return null;
    }
}
