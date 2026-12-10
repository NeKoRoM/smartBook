package com.group_ib.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import java.util.Iterator;

/* JADX INFO: renamed from: com.group_ib.sdk.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C12606w implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94474b;

    /* JADX INFO: renamed from: c */
    public ConnectivityManager f94475c = null;

    /* JADX INFO: renamed from: d */
    public a f94476d = null;

    /* JADX INFO: renamed from: com.group_ib.sdk.w$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public final C12606w f94477a;

        public a(C12606w c12606w) {
            this.f94477a = c12606w;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            C12606w.m89170b(this.f94477a);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            C12606w.m89170b(this.f94477a);
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.w$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final C12606w f94478a;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            C12606w.m89170b(this.f94478a);
        }
    }

    public C12606w(MobileSdkService mobileSdkService) {
        this.f94474b = mobileSdkService;
    }

    /* JADX INFO: renamed from: b */
    public static void m89170b(C12606w c12606w) {
        NetworkInfo activeNetworkInfo = c12606w.f94475c.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            boolean zIsConnected = activeNetworkInfo.isConnected();
            MobileSdkService mobileSdkService = c12606w.f94474b;
            if (zIsConnected) {
                mobileSdkService.m88965J();
                return;
            }
            mobileSdkService.getClass();
            C12572n1.m89089c(2, 2, MobileSdkService.f94126O, "Connection to Internet disappeared");
            synchronized (mobileSdkService.f94149k) {
                try {
                    Iterator it = mobileSdkService.f94149k.values().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC12576o1) it.next()).mo88988a(8);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        a aVar;
        ConnectivityManager connectivityManager = this.f94475c;
        if (connectivityManager == null || (aVar = this.f94476d) == null) {
            return;
        }
        connectivityManager.unregisterNetworkCallback(aVar);
        this.f94476d = null;
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
    }

    @Override // com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f94474b.getSystemService("connectivity");
        this.f94475c = connectivityManager;
        if (connectivityManager != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                a aVar = new a(this);
                this.f94476d = aVar;
                this.f94475c.registerDefaultNetworkCallback(aVar);
            } else {
                NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addTransportType(1).build();
                a aVar2 = new a(this);
                this.f94476d = aVar2;
                this.f94475c.registerNetworkCallback(networkRequestBuild, aVar2);
            }
        }
    }
}
