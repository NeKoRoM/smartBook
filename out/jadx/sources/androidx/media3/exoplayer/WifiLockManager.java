package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.media3.common.util.Log;
import com.json.C13977r8;

/* JADX INFO: loaded from: classes9.dex */
final class WifiLockManager {

    /* JADX INFO: renamed from: a */
    private final WifiManager f40832a;

    /* JADX INFO: renamed from: b */
    private WifiManager.WifiLock f40833b;

    /* JADX INFO: renamed from: c */
    private boolean f40834c;

    /* JADX INFO: renamed from: d */
    private boolean f40835d;

    public WifiLockManager(Context context) {
        this.f40832a = (WifiManager) context.getApplicationContext().getSystemService(C13977r8.f102826b);
    }

    /* JADX INFO: renamed from: c */
    private void m34049c() {
        WifiManager.WifiLock wifiLock = this.f40833b;
        if (wifiLock == null) {
            return;
        }
        if (this.f40834c && this.f40835d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34050a(boolean z2) {
        if (z2 && this.f40833b == null) {
            WifiManager wifiManager = this.f40832a;
            if (wifiManager == null) {
                Log.m32767i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f40833b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f40834c = z2;
        m34049c();
    }

    /* JADX INFO: renamed from: b */
    public void m34051b(boolean z2) {
        this.f40835d = z2;
        m34049c();
    }
}
