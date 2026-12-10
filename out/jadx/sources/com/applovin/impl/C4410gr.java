package com.applovin.impl;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: renamed from: com.applovin.impl.gr */
/* JADX INFO: loaded from: classes3.dex */
final class C4410gr {

    /* JADX INFO: renamed from: a */
    private final PowerManager f54798a;

    /* JADX INFO: renamed from: b */
    private PowerManager.WakeLock f54799b;

    /* JADX INFO: renamed from: c */
    private boolean f54800c;

    /* JADX INFO: renamed from: d */
    private boolean f54801d;

    public C4410gr(Context context) {
        this.f54798a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    /* JADX INFO: renamed from: a */
    private void m48354a() {
        PowerManager.WakeLock wakeLock = this.f54799b;
        if (wakeLock == null) {
            return;
        }
        if (this.f54800c && this.f54801d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48355a(boolean z2) {
        if (z2 && this.f54799b == null) {
            PowerManager powerManager = this.f54798a;
            if (powerManager == null) {
                AbstractC4791oc.m50452d("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f54799b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.f54800c = z2;
        m48354a();
    }

    /* JADX INFO: renamed from: b */
    public void m48356b(boolean z2) {
        this.f54801d = z2;
        m48354a();
    }
}
