package com.google.android.exoplayer2.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class RequirementsWatcher {

    /* JADX INFO: renamed from: a */
    private final Context f76866a;

    /* JADX INFO: renamed from: b */
    private final Listener f76867b;

    /* JADX INFO: renamed from: c */
    private final Requirements f76868c;

    /* JADX INFO: renamed from: d */
    private final Handler f76869d = Util.m74066y();

    /* JADX INFO: renamed from: e */
    private DeviceStatusChangeReceiver f76870e;

    /* JADX INFO: renamed from: f */
    private int f76871f;

    /* JADX INFO: renamed from: g */
    private NetworkCallback f76872g;

    private class DeviceStatusChangeReceiver extends BroadcastReceiver {
        private DeviceStatusChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            RequirementsWatcher.this.m70633e();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void m70640a(RequirementsWatcher requirementsWatcher, int i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    final class NetworkCallback extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        private boolean f76874a;

        /* JADX INFO: renamed from: b */
        private boolean f76875b;

        private NetworkCallback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m70643c() {
            if (RequirementsWatcher.this.f76872g != null) {
                RequirementsWatcher.this.m70633e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m70644d() {
            if (RequirementsWatcher.this.f76872g != null) {
                RequirementsWatcher.this.m70634g();
            }
        }

        /* JADX INFO: renamed from: e */
        private void m70645e() {
            RequirementsWatcher.this.f76869d.post(new Runnable() { // from class: com.google.android.exoplayer2.scheduler.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76877b.m70643c();
                }
            });
        }

        /* JADX INFO: renamed from: f */
        private void m70646f() {
            RequirementsWatcher.this.f76869d.post(new Runnable() { // from class: com.google.android.exoplayer2.scheduler.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76878b.m70644d();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            m70645e();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean z2) {
            if (z2) {
                return;
            }
            m70646f();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f76874a && this.f76875b == zHasCapability) {
                if (zHasCapability) {
                    m70646f();
                }
            } else {
                this.f76874a = true;
                this.f76875b = zHasCapability;
                m70645e();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            m70645e();
        }
    }

    public RequirementsWatcher(Context context, Listener listener, Requirements requirements) {
        this.f76866a = context.getApplicationContext();
        this.f76867b = listener;
        this.f76868c = requirements;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m70633e() {
        int iM70620c = this.f76868c.m70620c(this.f76866a);
        if (this.f76871f != iM70620c) {
            this.f76871f = iM70620c;
            this.f76867b.m70640a(this, iM70620c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m70634g() {
        if ((this.f76871f & 3) == 0) {
            return;
        }
        m70633e();
    }

    /* JADX INFO: renamed from: h */
    private void m70635h() {
        ConnectivityManager connectivityManager = (ConnectivityManager) Assertions.m73586e((ConnectivityManager) this.f76866a.getSystemService("connectivity"));
        NetworkCallback networkCallback = new NetworkCallback();
        this.f76872g = networkCallback;
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }

    /* JADX INFO: renamed from: k */
    private void m70636k() {
        ((ConnectivityManager) Assertions.m73586e((ConnectivityManager) this.f76866a.getSystemService("connectivity"))).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) Assertions.m73586e(this.f76872g));
        this.f76872g = null;
    }

    /* JADX INFO: renamed from: f */
    public Requirements m70637f() {
        return this.f76868c;
    }

    /* JADX INFO: renamed from: i */
    public int m70638i() {
        this.f76871f = this.f76868c.m70620c(this.f76866a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f76868c.m70624j()) {
            if (Util.f80617a >= 24) {
                m70635h();
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f76868c.m70622e()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f76868c.m70623h()) {
            if (Util.f80617a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f76868c.m70625l()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        DeviceStatusChangeReceiver deviceStatusChangeReceiver = new DeviceStatusChangeReceiver();
        this.f76870e = deviceStatusChangeReceiver;
        this.f76866a.registerReceiver(deviceStatusChangeReceiver, intentFilter, null, this.f76869d);
        return this.f76871f;
    }

    /* JADX INFO: renamed from: j */
    public void m70639j() {
        this.f76866a.unregisterReceiver((BroadcastReceiver) Assertions.m73586e(this.f76870e));
        this.f76870e = null;
        if (Util.f80617a < 24 || this.f76872g == null) {
            return;
        }
        m70636k();
    }
}
