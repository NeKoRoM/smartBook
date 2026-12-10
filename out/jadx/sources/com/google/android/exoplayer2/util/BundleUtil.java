package com.google.android.exoplayer2.util;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class BundleUtil {

    /* JADX INFO: renamed from: a */
    private static Method f80425a;

    /* JADX INFO: renamed from: b */
    private static Method f80426b;

    /* JADX INFO: renamed from: a */
    public static IBinder m73598a(Bundle bundle, String str) {
        return Util.f80617a >= 18 ? bundle.getBinder(str) : m73599b(bundle, str);
    }

    /* JADX INFO: renamed from: b */
    private static IBinder m73599b(Bundle bundle, String str) {
        Method method = f80425a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f80425a = method2;
                method2.setAccessible(true);
                method = f80425a;
            } catch (NoSuchMethodException e3) {
                Log.m73740g("BundleUtil", "Failed to retrieve getIBinder method", e3);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
            Log.m73740g("BundleUtil", "Failed to invoke getIBinder via reflection", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m73600c(Bundle bundle, String str, IBinder iBinder) {
        if (Util.f80617a >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            m73601d(bundle, str, iBinder);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m73601d(Bundle bundle, String str, IBinder iBinder) {
        Method method = f80426b;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                f80426b = method2;
                method2.setAccessible(true);
                method = f80426b;
            } catch (NoSuchMethodException e3) {
                Log.m73740g("BundleUtil", "Failed to retrieve putIBinder method", e3);
                return;
            }
        }
        try {
            method.invoke(bundle, str, iBinder);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
            Log.m73740g("BundleUtil", "Failed to invoke putIBinder via reflection", e4);
        }
    }
}
