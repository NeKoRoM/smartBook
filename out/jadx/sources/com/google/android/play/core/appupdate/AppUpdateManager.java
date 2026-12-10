package com.google.android.play.core.appupdate;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.install.InstallStateUpdatedListener;

/* JADX INFO: loaded from: classes9.dex */
public interface AppUpdateManager {
    /* JADX INFO: renamed from: a */
    Task mo78913a();

    /* JADX INFO: renamed from: b */
    boolean mo78914b(AppUpdateInfo appUpdateInfo, Activity activity, AppUpdateOptions appUpdateOptions, int i3);

    /* JADX INFO: renamed from: c */
    void mo78915c(InstallStateUpdatedListener installStateUpdatedListener);

    /* JADX INFO: renamed from: d */
    void mo78916d(InstallStateUpdatedListener installStateUpdatedListener);
}
