package com.yandex.metrica.impl.p355ac;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C20345U2;
import dalvik.system.PathClassLoader;

/* JADX INFO: loaded from: classes2.dex */
public class HandlerRunner {
    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    /* JADX INFO: renamed from: a */
    private static void m130009a(@NonNull String str) {
        try {
            String strFindLibrary = new PathClassLoader(System.getProperty("java.class.path"), System.getProperty("java.library.path"), ClassLoader.getSystemClassLoader()).findLibrary(str);
            if (strFindLibrary != null) {
                System.load(strFindLibrary);
            }
        } catch (Throwable unused) {
        }
    }

    public static void main(String[] strArr) {
        if (C20345U2.m131417a(24)) {
            try {
                System.loadLibrary("appmetrica-native-runner");
            } catch (Throwable unused) {
                m130009a("appmetrica-native-runner");
            }
        } else {
            m130009a("appmetrica-native-runner");
        }
        runHandler(strArr);
    }

    private static native void runHandler(String[] strArr);
}
