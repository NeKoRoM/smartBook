package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.x0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C18267x0 {
    /* JADX INFO: renamed from: a */
    public static <T> T m119102a(Context context, String str, Class<T> cls) {
        try {
            return cls.cast(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str));
        } catch (Throwable th) {
            C18276z0.m119115a("SystemUtils: exception when access to application info with key - " + str, th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m119103a(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            C18276z0.m119114a("SystemUtils: value in system properties is null for " + str);
        } catch (Throwable th) {
            C18276z0.m119115a("SystemUtils: error occurred when getting value for property - " + str, th);
        }
        return null;
    }
}
