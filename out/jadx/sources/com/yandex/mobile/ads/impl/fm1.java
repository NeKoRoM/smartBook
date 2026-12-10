package com.yandex.mobile.ads.impl;

import android.os.Build;
import java.io.File;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class fm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final fm1 f152467a = new fm1();

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final String[] f152468b = {"/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};

    private fm1() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m136245a() {
        try {
            if (new File("/system/app/Superuser/Superuser.apk").exists()) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            String[] strArr = f152468b;
            boolean z2 = false;
            for (int i3 = 0; i3 < 8; i3++) {
                z2 = z2 || (Build.VERSION.SDK_INT < 31 && new File(strArr[i3]).exists());
            }
            return z2;
        } catch (Throwable unused2) {
        }
    }
}
