package androidx.media3.exoplayer.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class RequirementsWatcher {

    /* JADX INFO: renamed from: a */
    private final Context f42463a;

    /* JADX INFO: renamed from: b */
    private final Listener f42464b;

    /* JADX INFO: renamed from: c */
    private final Requirements f42465c;

    /* JADX INFO: renamed from: d */
    private final Handler f42466d = Util.m33036x();

    /* JADX INFO: renamed from: e */
    private DeviceStatusChangeReceiver f42467e;

    /* JADX INFO: renamed from: f */
    private int f42468f;

    /* JADX INFO: renamed from: g */
    private NetworkCallback f42469g;

    /* JADX INFO: loaded from: classes14.dex */
    private class DeviceStatusChangeReceiver extends BroadcastReceiver {
        private DeviceStatusChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            RequirementsWatcher.this.m35836e();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void m35843a(RequirementsWatcher requirementsWatcher, int i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    final class NetworkCallback extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        private boolean f42471a;

        /* JADX INFO: renamed from: b */
        private boolean f42472b;

        private NetworkCallback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m35846c() {
            if (RequirementsWatcher.this.f42469g != null) {
                RequirementsWatcher.this.m35836e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m35847d() {
            if (RequirementsWatcher.this.f42469g != null) {
                RequirementsWatcher.this.m35837g();
            }
        }

        /* JADX INFO: renamed from: e */
        private void m35848e() {
            RequirementsWatcher.this.f42466d.post(new Runnable() { // from class: androidx.media3.exoplayer.scheduler.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42474b.m35846c();
                }
            });
        }

        /* JADX INFO: renamed from: f */
        private void m35849f() {
            RequirementsWatcher.this.f42466d.post(new Runnable() { // from class: androidx.media3.exoplayer.scheduler.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42475b.m35847d();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            m35848e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z2) {
            if (z2) {
                return;
            }
            m35849f();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f42471a && this.f42472b == zHasCapability) {
                if (zHasCapability) {
                    m35849f();
                }
            } else {
                this.f42471a = true;
                this.f42472b = zHasCapability;
                m35848e();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            m35848e();
        }
    }

    public RequirementsWatcher(Context context, Listener listener, Requirements requirements) {
        this.f42463a = context.getApplicationContext();
        this.f42464b = listener;
        this.f42465c = requirements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m35836e() {
        int iM35823c = this.f42465c.m35823c(this.f42463a);
        if (this.f42468f != iM35823c) {
            this.f42468f = iM35823c;
            this.f42464b.m35843a(this, iM35823c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m35837g() {
        if ((this.f42468f & 3) == 0) {
            return;
        }
        m35836e();
    }

    /* JADX INFO: renamed from: h */
    private void m35838h() {
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.m32644e((ConnectivityManager) this.f42463a.getSystemService("connectivity"));
        NetworkCallback networkCallback = new NetworkCallback();
        this.f42469g = networkCallback;
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }

    /* JADX INFO: renamed from: k */
    private void m35839k() {
        ((ConnectivityManager) Assertions.m32644e((ConnectivityManager) this.f42463a.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) Assertions.m32644e(this.f42469g));
        this.f42469g = null;
    }

    /* JADX INFO: renamed from: f */
    public Requirements m35840f() {
        return this.f42465c;
    }

    /* JADX INFO: renamed from: i */
    public int m35841i() {
        this.f42468f = this.f42465c.m35823c(this.f42463a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f42465c.m35827j()) {
            if (Util.f39943a >= 24) {
                m35838h();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f42465c.m35825e()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f42465c.m35826h()) {
            if (Util.f39943a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f42465c.m35828l()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        DeviceStatusChangeReceiver deviceStatusChangeReceiver = new DeviceStatusChangeReceiver();
        this.f42467e = deviceStatusChangeReceiver;
        this.f42463a.registerReceiver(deviceStatusChangeReceiver, intentFilter, null, this.f42466d);
        return this.f42468f;
    }

    /* JADX INFO: renamed from: j */
    public void m35842j() {
        this.f42463a.unregisterReceiver((BroadcastReceiver) Assertions.m32644e(this.f42467e));
        this.f42467e = null;
        if (Util.f39943a < 24 || this.f42469g == null) {
            return;
        }
        m35839k();
    }
}
