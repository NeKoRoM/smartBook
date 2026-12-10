package com.yandex.metrica.identifiers.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.d */
/* JADX INFO: loaded from: classes8.dex */
public class ServiceConnectionC19822d implements ServiceConnection {

    /* JADX INFO: renamed from: b */
    private final Intent f144751b;

    /* JADX INFO: renamed from: c */
    private IBinder f144752c;

    /* JADX INFO: renamed from: d */
    private final Object f144753d = new Object();

    public ServiceConnectionC19822d(Intent intent, String str) {
        this.f144751b = intent;
        String.format("[AdServiceConnection-%s]", str);
    }

    /* JADX INFO: renamed from: a */
    public Intent m129992a() {
        return this.f144751b;
    }

    /* JADX INFO: renamed from: b */
    public IBinder m129993b(long j3) {
        if (this.f144752c == null) {
            synchronized (this.f144753d) {
                if (this.f144752c == null) {
                    try {
                        this.f144753d.wait(j3);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
        return this.f144752c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m129994c(Context context) {
        return context.bindService(this.f144751b, this, 1);
    }

    /* JADX INFO: renamed from: d */
    public void m129995d(Context context) {
        synchronized (this.f144753d) {
            this.f144752c = null;
            this.f144753d.notifyAll();
        }
        context.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        synchronized (this.f144753d) {
            this.f144752c = null;
            this.f144753d.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        synchronized (this.f144753d) {
            this.f144753d.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f144753d) {
            this.f144752c = iBinder;
            this.f144753d.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f144753d) {
            this.f144752c = null;
            this.f144753d.notifyAll();
        }
    }
}
