package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class VOe {
    public static Class<?> YFl(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, YFl());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str);
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str, true, VOe.class.getClassLoader());
        }
    }

    private static ClassLoader YFl() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? VOe.class.getClassLoader() : contextClassLoader;
    }

    public static Method YFl(String str, String str2, Class<?>... clsArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            Class<?> clsYFl = YFl(str);
            if (clsYFl != null) {
                return clsYFl.getMethod(str2, clsArr);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
