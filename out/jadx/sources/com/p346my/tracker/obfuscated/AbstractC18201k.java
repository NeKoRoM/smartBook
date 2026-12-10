package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.k */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18201k {
    /* JADX INFO: renamed from: a */
    public static PackageInfo m118669a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable th) {
            C18276z0.m119118b("InstallHandler: unable to read app version from package manager: " + th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m118670b(Context context) {
        try {
            return context.getPackageManager().getInstallerPackageName(context.getPackageName());
        } catch (Throwable th) {
            C18276z0.m119115a("ReferrerHandler: cannot retrieve \"installer\", exception", th);
            return null;
        }
    }
}
