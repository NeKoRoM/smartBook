package io.appmetrica.analytics.impl;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f0 */
/* JADX INFO: loaded from: classes8.dex */
public final class ServiceConnectionC24091f0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24118g0 f164761a;

    public ServiceConnectionC24091f0(C24118g0 c24118g0) {
        this.f164761a = c24118g0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f164761a) {
            this.f164761a.f164824d = IAppMetricaService.Stub.asInterface(iBinder);
            this.f164761a.f164825e.countDown();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f164761a) {
            this.f164761a.f164824d = null;
        }
    }
}
