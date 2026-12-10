package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import com.google.android.play.core.install.InstallStateUpdatedListener;

/* JADX INFO: loaded from: classes2.dex */
final class zzg implements AppUpdateManager {

    /* JADX INFO: renamed from: a */
    private final zzr f85589a;

    /* JADX INFO: renamed from: b */
    private final zzc f85590b;

    /* JADX INFO: renamed from: c */
    private final Context f85591c;

    /* JADX INFO: renamed from: d */
    private final Handler f85592d = new Handler(Looper.getMainLooper());

    zzg(zzr zzrVar, zzc zzcVar, Context context) {
        this.f85589a = zzrVar;
        this.f85590b = zzcVar;
        this.f85591c = context;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: a */
    public final Task mo78913a() {
        return this.f85589a.m78997d(this.f85591c.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: b */
    public final boolean mo78914b(AppUpdateInfo appUpdateInfo, Activity activity, AppUpdateOptions appUpdateOptions, int i3) {
        if (activity == null) {
            return false;
        }
        return m78985e(appUpdateInfo, new zzf(this, activity), appUpdateOptions, i3);
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: c */
    public final synchronized void mo78915c(InstallStateUpdatedListener installStateUpdatedListener) {
        this.f85590b.m78942b(installStateUpdatedListener);
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: d */
    public final synchronized void mo78916d(InstallStateUpdatedListener installStateUpdatedListener) {
        this.f85590b.m78943c(installStateUpdatedListener);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m78985e(AppUpdateInfo appUpdateInfo, IntentSenderForResultStarter intentSenderForResultStarter, AppUpdateOptions appUpdateOptions, int i3) {
        if (appUpdateInfo == null || intentSenderForResultStarter == null || appUpdateOptions == null || !appUpdateInfo.m78908d(appUpdateOptions) || appUpdateInfo.m78912i()) {
            return false;
        }
        appUpdateInfo.m78911h();
        intentSenderForResultStarter.mo78984a(appUpdateInfo.m78910f(appUpdateOptions).getIntentSender(), i3, null, 0, 0, 0, null);
        return true;
    }
}
