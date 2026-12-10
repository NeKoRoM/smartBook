package com.json.environment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.json.C13582i9;
import com.json.InterfaceC14184vm;
import com.json.environment.thread.IronSourceThreadManager;

/* JADX INFO: loaded from: classes.dex */
public class NetworkStateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private ConnectivityManager f100041a;

    /* JADX INFO: renamed from: b */
    private InterfaceC14184vm f100042b;

    /* JADX INFO: renamed from: c */
    private boolean f100043c = false;

    /* JADX INFO: renamed from: com.ironsource.environment.NetworkStateReceiver$a */
    /* JADX INFO: loaded from: classes5.dex */
    class RunnableC13443a implements Runnable {
        RunnableC13443a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkStateReceiver.this.f100042b != null) {
                NetworkStateReceiver.this.f100042b.mo95059a(NetworkStateReceiver.this.f100043c);
            }
        }
    }

    public NetworkStateReceiver(Context context, InterfaceC14184vm interfaceC14184vm) {
        this.f100042b = interfaceC14184vm;
        if (context != null) {
            this.f100041a = (ConnectivityManager) context.getSystemService("connectivity");
        }
        m94471a();
    }

    /* JADX INFO: renamed from: a */
    private boolean m94471a() {
        boolean z2 = this.f100043c;
        ConnectivityManager connectivityManager = this.f100041a;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                this.f100043c = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                this.f100043c = false;
            }
        } else {
            this.f100043c = false;
        }
        return z2 != this.f100043c;
    }

    /* JADX INFO: renamed from: b */
    private void m94472b() {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new RunnableC13443a());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getExtras() == null || !m94471a()) {
            return;
        }
        m94472b();
    }
}
