package com.pgl.ssdk;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.pgl.ssdk.z */
/* JADX INFO: loaded from: classes12.dex */
public class C18344z {

    /* JADX INFO: renamed from: a */
    private static double f130563a = -1.0d;

    /* JADX INFO: renamed from: a */
    public static String m119351a(Context context) {
        double d3 = f130563a;
        double dDoubleValue = 0.0d;
        if (d3 >= 0.0d) {
            return Integer.toString((int) d3);
        }
        try {
            Class<?> cls = Class.forName("com.android.internal.os.PowerProfile");
            Object objNewInstance = cls.getConstructor(Context.class).newInstance(context);
            Method declaredMethod = cls.getDeclaredMethod("getAveragePower", String.class);
            declaredMethod.setAccessible(true);
            dDoubleValue = ((Double) declaredMethod.invoke(objNewInstance, "battery.capacity")).doubleValue();
        } catch (Throwable unused) {
        }
        f130563a = dDoubleValue;
        return Integer.toString((int) dDoubleValue);
    }
}
