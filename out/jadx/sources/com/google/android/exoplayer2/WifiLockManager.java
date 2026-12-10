package com.google.android.exoplayer2;

import android.net.wifi.WifiManager;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
final class WifiLockManager {

    /* JADX INFO: renamed from: a */
    private WifiManager.WifiLock f74294a;

    /* JADX INFO: renamed from: b */
    private boolean f74295b;

    /* JADX INFO: renamed from: c */
    private boolean f74296c;

    /* JADX INFO: renamed from: b */
    private void m68317b() {
        WifiManager.WifiLock wifiLock = this.f74294a;
        if (wifiLock == null) {
            return;
        }
        if (this.f74295b && this.f74296c) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m68318a(boolean z2) {
        this.f74296c = z2;
        m68317b();
    }
}
