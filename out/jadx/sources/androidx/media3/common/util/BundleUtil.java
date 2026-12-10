package androidx.media3.common.util;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class BundleUtil {

    /* JADX INFO: renamed from: a */
    private static Method f39838a;

    /* JADX INFO: renamed from: b */
    private static Method f39839b;

    /* JADX INFO: renamed from: a */
    public static IBinder m32656a(Bundle bundle, String str) {
        return Util.f39943a >= 18 ? bundle.getBinder(str) : m32657b(bundle, str);
    }

    /* JADX INFO: renamed from: b */
    private static IBinder m32657b(Bundle bundle, String str) {
        Method method = f39838a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f39838a = method2;
                method2.setAccessible(true);
                method = f39838a;
            } catch (NoSuchMethodException e3) {
                Log.m32765g("BundleUtil", "Failed to retrieve getIBinder method", e3);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
            Log.m32765g("BundleUtil", "Failed to invoke getIBinder via reflection", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m32658c(Bundle bundle, String str, IBinder iBinder) {
        if (Util.f39943a >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            m32659d(bundle, str, iBinder);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m32659d(Bundle bundle, String str, IBinder iBinder) {
        Method method = f39839b;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                f39839b = method2;
                method2.setAccessible(true);
                method = f39839b;
            } catch (NoSuchMethodException e3) {
                Log.m32765g("BundleUtil", "Failed to retrieve putIBinder method", e3);
                return;
            }
        }
        try {
            method.invoke(bundle, str, iBinder);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
            Log.m32765g("BundleUtil", "Failed to invoke putIBinder via reflection", e4);
        }
    }
}
