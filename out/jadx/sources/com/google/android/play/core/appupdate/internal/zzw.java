package com.google.android.play.core.appupdate.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes10.dex */
final class zzw implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ zzx f85554b;

    /* synthetic */ zzw(zzx zzxVar, zzv zzvVar) {
        this.f85554b = zzxVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f85554b.f85557b.m78949d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f85554b.m78972c().post(new zzt(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f85554b.f85557b.m78949d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f85554b.m78972c().post(new zzu(this));
    }
}
