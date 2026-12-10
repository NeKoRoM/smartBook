package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r2 */
/* JADX INFO: loaded from: classes9.dex */
public final class C20957r2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private static final C20119L0 f148530a = new C20119L0();

    /* JADX INFO: renamed from: b */
    private static final String[] f148531b = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};

    /* JADX INFO: renamed from: a */
    public static int m132839a() {
        return (m132840b() || m132841c()) ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m132840b() {
        try {
            return (C20345U2.m131417a(21) ? new File("/system/app/Superuser/Superuser.apk") : new File("/system/app/Superuser.apk")).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m132841c() {
        for (String str : f148531b) {
            try {
                if (C20345U2.m131417a(31) ? false : new File(str + "su").exists()) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
