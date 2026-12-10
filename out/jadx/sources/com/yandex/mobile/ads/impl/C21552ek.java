package com.yandex.mobile.ads.impl;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ek */
/* JADX INFO: loaded from: classes8.dex */
public final class C21552ek {

    /* JADX INFO: renamed from: a */
    @Nullable
    private static Method f151990a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public static IBinder m135834a(Bundle bundle, @Nullable String str) {
        if (u12.f159069a >= 18) {
            return bundle.getBinder(str);
        }
        Method method = f151990a;
        if (method == null) {
            try {
                Method method2 = Bundle.class.getMethod("getIBinder", String.class);
                f151990a = method2;
                method2.setAccessible(true);
                method = f151990a;
            } catch (NoSuchMethodException e3) {
                oo0.m139500a("Failed to retrieve getIBinder method", (Exception) e3);
                return null;
            }
        }
        try {
            return (IBinder) method.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e4) {
            oo0.m139500a("Failed to invoke getIBinder via reflection", e4);
            return null;
        }
    }
}
