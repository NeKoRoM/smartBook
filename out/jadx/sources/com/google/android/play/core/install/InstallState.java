package com.google.android.play.core.install;

import android.content.Intent;
import com.google.android.play.core.appupdate.internal.zzm;

/* JADX INFO: loaded from: classes7.dex */
public abstract class InstallState {
    /* JADX INFO: renamed from: f */
    public static InstallState m79002f(Intent intent, zzm zzmVar) {
        zzmVar.m78946a("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        zzmVar.m78946a("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
        zzmVar.m78946a("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
        return new zza(intent.getIntExtra("install.status", 0), intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getIntExtra("error.code", 0), intent.getStringExtra("package.name"));
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo79003a();

    /* JADX INFO: renamed from: b */
    public abstract int mo79004b();

    /* JADX INFO: renamed from: c */
    public abstract int mo79005c();

    /* JADX INFO: renamed from: d */
    public abstract String mo79006d();

    /* JADX INFO: renamed from: e */
    public abstract long mo79007e();
}
