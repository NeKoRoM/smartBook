package com.google.android.play.core.review.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes9.dex */
final class zzr implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ zzt f85689b;

    /* synthetic */ zzr(zzt zztVar, zzs zzsVar) {
        this.f85689b = zztVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f85689b.f85692b.m79035c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f85689b.m79058c().post(new zzp(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f85689b.f85692b.m79035c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f85689b.m79058c().post(new zzq(this));
    }
}
