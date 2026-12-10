package com.google.android.play.core.appupdate.testing;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateOptions;
import com.google.android.play.core.appupdate.zzc;
import com.google.android.play.core.install.InstallException;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FakeAppUpdateManager implements AppUpdateManager {

    /* JADX INFO: renamed from: a */
    private final zzc f85570a;

    /* JADX INFO: renamed from: b */
    private final Context f85571b;

    /* JADX INFO: renamed from: c */
    private final List f85572c;

    /* JADX INFO: renamed from: d */
    private int f85573d;

    /* JADX INFO: renamed from: e */
    private int f85574e;

    /* JADX INFO: renamed from: f */
    private boolean f85575f;

    /* JADX INFO: renamed from: g */
    private int f85576g;

    /* JADX INFO: renamed from: h */
    private Integer f85577h;

    /* JADX INFO: renamed from: i */
    private int f85578i;

    /* JADX INFO: renamed from: j */
    private long f85579j;

    /* JADX INFO: renamed from: k */
    private long f85580k;

    /* JADX INFO: renamed from: l */
    private boolean f85581l;

    /* JADX INFO: renamed from: m */
    private boolean f85582m;

    /* JADX INFO: renamed from: n */
    private Integer f85583n;

    /* JADX INFO: renamed from: e */
    private static int m78978e() {
        return Build.VERSION.SDK_INT >= 23 ? 67108864 : 0;
    }

    /* JADX INFO: renamed from: f */
    private final int m78979f() {
        if (!this.f85575f) {
            return 1;
        }
        int i3 = this.f85573d;
        return (i3 == 0 || i3 == 4 || i3 == 5 || i3 == 6) ? 2 : 3;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m78980g(AppUpdateInfo appUpdateInfo, AppUpdateOptions appUpdateOptions) {
        if (!appUpdateInfo.m78908d(appUpdateOptions) && (!AppUpdateOptions.m78918c(appUpdateOptions.mo78921b()).equals(appUpdateOptions) || !appUpdateInfo.m78907c(appUpdateOptions.mo78921b()))) {
            return false;
        }
        if (appUpdateOptions.mo78921b() == 1) {
            this.f85582m = true;
            this.f85583n = 1;
        } else {
            this.f85581l = true;
            this.f85583n = 0;
        }
        return true;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: a */
    public Task mo78913a() {
        PendingIntent pendingIntent;
        PendingIntent broadcast;
        PendingIntent broadcast2;
        PendingIntent pendingIntent2;
        PendingIntent broadcast3;
        if (this.f85574e != 0) {
            return Tasks.forException(new InstallException(this.f85574e));
        }
        if (m78979f() == 2) {
            if (this.f85572c.contains(0)) {
                broadcast = PendingIntent.getBroadcast(this.f85571b, 0, new Intent(), m78978e());
                broadcast3 = PendingIntent.getBroadcast(this.f85571b, 0, new Intent(), m78978e());
            } else {
                broadcast = null;
                broadcast3 = null;
            }
            if (this.f85572c.contains(1)) {
                PendingIntent broadcast4 = PendingIntent.getBroadcast(this.f85571b, 0, new Intent(), m78978e());
                broadcast2 = PendingIntent.getBroadcast(this.f85571b, 0, new Intent(), m78978e());
                pendingIntent = broadcast4;
            } else {
                pendingIntent = null;
                broadcast2 = null;
            }
            pendingIntent2 = broadcast3;
        } else {
            pendingIntent = null;
            broadcast = null;
            broadcast2 = null;
            pendingIntent2 = null;
        }
        return Tasks.forResult(AppUpdateInfo.m78903g(this.f85571b.getPackageName(), this.f85576g, m78979f(), this.f85573d, this.f85577h, this.f85578i, this.f85579j, this.f85580k, 0L, 0L, pendingIntent, broadcast, broadcast2, pendingIntent2, new HashMap()));
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: b */
    public final boolean mo78914b(AppUpdateInfo appUpdateInfo, Activity activity, AppUpdateOptions appUpdateOptions, int i3) {
        return m78980g(appUpdateInfo, appUpdateOptions);
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: c */
    public void mo78915c(InstallStateUpdatedListener installStateUpdatedListener) {
        this.f85570a.m78942b(installStateUpdatedListener);
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    /* JADX INFO: renamed from: d */
    public void mo78916d(InstallStateUpdatedListener installStateUpdatedListener) {
        this.f85570a.m78943c(installStateUpdatedListener);
    }
}
