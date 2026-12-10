package com.google.firebase.crashlytics.internal.common;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
class InstallerPackageNameProvider {

    /* JADX INFO: renamed from: a */
    private String f89277a;

    InstallerPackageNameProvider() {
    }

    /* JADX INFO: renamed from: b */
    private static String m82953b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    /* JADX INFO: renamed from: a */
    synchronized String m82954a(Context context) {
        try {
            if (this.f89277a == null) {
                this.f89277a = m82953b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return "".equals(this.f89277a) ? null : this.f89277a;
    }
}
