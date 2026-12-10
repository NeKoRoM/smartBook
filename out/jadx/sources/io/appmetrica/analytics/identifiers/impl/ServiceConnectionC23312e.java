package io.appmetrica.analytics.identifiers.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.e */
/* JADX INFO: loaded from: classes5.dex */
public final class ServiceConnectionC23312e implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Intent f162915a;

    /* JADX INFO: renamed from: b */
    public IBinder f162916b;

    /* JADX INFO: renamed from: c */
    public final Object f162917c = new Object();

    public ServiceConnectionC23312e(Intent intent, String str) {
        this.f162915a = intent;
        String.format("[AdvServiceConnection-%s]", str);
    }

    /* JADX INFO: renamed from: a */
    public final void m143921a(Context context) {
        synchronized (this.f162917c) {
            this.f162916b = null;
            this.f162917c.notifyAll();
        }
        context.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        synchronized (this.f162917c) {
            this.f162916b = null;
            this.f162917c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        synchronized (this.f162917c) {
            this.f162917c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f162917c) {
            this.f162916b = iBinder;
            this.f162917c.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f162917c) {
            this.f162916b = null;
            this.f162917c.notifyAll();
        }
    }
}
