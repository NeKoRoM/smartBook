package com.applovin.impl;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.json.C13977r8;

/* JADX INFO: renamed from: com.applovin.impl.cs */
/* JADX INFO: loaded from: classes2.dex */
final class C4263cs {

    /* JADX INFO: renamed from: a */
    private final WifiManager f53750a;

    /* JADX INFO: renamed from: b */
    private WifiManager.WifiLock f53751b;

    /* JADX INFO: renamed from: c */
    private boolean f53752c;

    /* JADX INFO: renamed from: d */
    private boolean f53753d;

    public C4263cs(Context context) {
        this.f53750a = (WifiManager) context.getApplicationContext().getSystemService(C13977r8.f102826b);
    }

    /* JADX INFO: renamed from: a */
    private void m47025a() {
        WifiManager.WifiLock wifiLock = this.f53751b;
        if (wifiLock == null) {
            return;
        }
        if (this.f53752c && this.f53753d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47026a(boolean z2) {
        if (z2 && this.f53751b == null) {
            WifiManager wifiManager = this.f53750a;
            if (wifiManager == null) {
                AbstractC4791oc.m50452d("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f53751b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f53752c = z2;
        m47025a();
    }

    /* JADX INFO: renamed from: b */
    public void m47027b(boolean z2) {
        this.f53753d = z2;
        m47025a();
    }
}
