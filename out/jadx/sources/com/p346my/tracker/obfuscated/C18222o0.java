package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.o0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C18222o0 {

    /* JADX INFO: renamed from: a */
    public static final boolean f130008a;

    /* JADX INFO: renamed from: b */
    public static final boolean f130009b;

    static {
        int i3 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        f130008a = i3 <= 30;
        if (i3 <= 30 && !Build.MODEL.equals("Pixel 5")) {
            z2 = true;
        }
        f130009b = z2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m118744a() {
        if (Build.VERSION.SDK_INT >= 23) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return "Xiaomi".equalsIgnoreCase(str) || "Meizu".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m118745a(String str, Context context) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }
}
