package com.yandex.mobile.ads.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.monetization.ads.exo.offline.C17654c;
import com.monetization.ads.exo.scheduler.Requirements;

/* JADX INFO: loaded from: classes12.dex */
public final class fk1 {

    /* JADX INFO: renamed from: a */
    private final Context f152431a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC21616b f152432b;

    /* JADX INFO: renamed from: c */
    private final Requirements f152433c;

    /* JADX INFO: renamed from: d */
    private final Handler f152434d;

    /* JADX INFO: renamed from: e */
    private int f152435e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C21617c f152436f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fk1$a */
    private class C21615a extends BroadcastReceiver {
        private C21615a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            fk1 fk1Var = fk1.this;
            int iM116338a = fk1Var.f152433c.m116338a(fk1Var.f152431a);
            if (fk1Var.f152435e != iM116338a) {
                fk1Var.f152435e = iM116338a;
                fk1Var.f152432b.mo116335a(fk1Var, iM116338a);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fk1$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC21616b {
        /* JADX INFO: renamed from: a */
        void mo116335a(fk1 fk1Var, int i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fk1$c */
    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    final class C21617c extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        private boolean f152438a;

        /* JADX INFO: renamed from: b */
        private boolean f152439b;

        private C21617c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m136215a() {
            int iM116338a;
            fk1 fk1Var = fk1.this;
            if (fk1Var.f152436f == null || fk1Var.f152435e == (iM116338a = fk1Var.f152433c.m116338a(fk1Var.f152431a))) {
                return;
            }
            fk1Var.f152435e = iM116338a;
            fk1Var.f152432b.mo116335a(fk1Var, iM116338a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m136217b() {
            int iM116338a;
            fk1 fk1Var = fk1.this;
            if (fk1Var.f152436f == null || (fk1Var.f152435e & 3) == 0 || fk1Var.f152435e == (iM116338a = fk1Var.f152433c.m116338a(fk1Var.f152431a))) {
                return;
            }
            fk1Var.f152435e = iM116338a;
            fk1Var.f152432b.mo116335a(fk1Var, iM116338a);
        }

        /* JADX INFO: renamed from: c */
        private void m136219c() {
            fk1.this.f152434d.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.kk2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f154712b.m136215a();
                }
            });
        }

        /* JADX INFO: renamed from: d */
        private void m136220d() {
            fk1.this.f152434d.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.lk2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f155170b.m136217b();
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            m136219c();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onBlockedStatusChanged(Network network, boolean z2) {
            if (z2) {
                return;
            }
            m136220d();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            boolean zHasCapability = networkCapabilities.hasCapability(16);
            if (this.f152438a && this.f152439b == zHasCapability) {
                if (zHasCapability) {
                    m136220d();
                }
            } else {
                this.f152438a = true;
                this.f152439b = zHasCapability;
                m136219c();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            m136219c();
        }
    }

    public fk1(Context context, InterfaceC21616b interfaceC21616b) {
        Requirements requirements = C17654c.f127645h;
        this.f152431a = context.getApplicationContext();
        this.f152432b = interfaceC21616b;
        this.f152433c = requirements;
        this.f152434d = u12.m141310b();
    }

    /* JADX INFO: renamed from: a */
    public final int m136214a() {
        this.f152435e = this.f152433c.m116338a(this.f152431a);
        IntentFilter intentFilter = new IntentFilter();
        if (this.f152433c.m116341e()) {
            if (u12.f159069a >= 24) {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f152431a.getSystemService("connectivity");
                connectivityManager.getClass();
                C21617c c21617c = new C21617c();
                this.f152436f = c21617c;
                connectivityManager.registerDefaultNetworkCallback(c21617c);
            } else {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
        }
        if (this.f152433c.m116339c()) {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        if (this.f152433c.m116340d()) {
            if (u12.f159069a >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            } else {
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
            }
        }
        if (this.f152433c.m116342f()) {
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
            intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        }
        this.f152431a.registerReceiver(new C21615a(), intentFilter, null, this.f152434d);
        return this.f152435e;
    }
}
