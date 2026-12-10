package com.applovin.impl;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.applovin.impl.n2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4744n2 {

    /* JADX INFO: renamed from: a */
    private static Method f56846a;

    /* JADX INFO: renamed from: a */
    public static IBinder m50202a(Bundle bundle, String str) {
        return AbstractC5288xp.f60487a >= 18 ? bundle.getBinder(str) : m50203b(bundle, str);
    }

    /* JADX INFO: renamed from: b */
    private static IBinder m50203b(Bundle bundle, String str) {
        Method method = f56846a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f56846a = method2;
                method2.setAccessible(true);
                method = f56846a;
            } catch (NoSuchMethodException e3) {
                AbstractC4791oc.m50448b("BundleUtil", "Failed to retrieve getIBinder method", e3);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
            AbstractC4791oc.m50448b("BundleUtil", "Failed to invoke getIBinder via reflection", e4);
            return null;
        }
    }
}
