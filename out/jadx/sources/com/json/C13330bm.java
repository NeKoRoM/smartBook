package com.json;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.bm */
/* JADX INFO: loaded from: classes14.dex */
public class C13330bm implements InterfaceC14286yd {

    /* JADX INFO: renamed from: a */
    private String f99429a = C13330bm.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private int f99430b = 23;

    /* JADX INFO: renamed from: c */
    private final InterfaceC14323zd f99431c;

    /* JADX INFO: renamed from: d */
    private ConnectivityManager.NetworkCallback f99432d;

    /* JADX INFO: renamed from: com.ironsource.bm$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f99433a;

        a(Context context) {
            this.f99433a = context;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            if (network != null) {
                C13330bm.this.f99431c.mo97385a(C14014s8.m97834a(network, this.f99433a), C14014s8.m97835a(this.f99433a, network));
                return;
            }
            InterfaceC14323zd interfaceC14323zd = C13330bm.this.f99431c;
            String strM97836b = C14014s8.m97836b(this.f99433a);
            Context context = this.f99433a;
            interfaceC14323zd.mo97385a(strM97836b, C14014s8.m97835a(context, C14014s8.m97832a(context)));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network != null) {
                C13330bm.this.f99431c.mo97388b(C14014s8.m97834a(network, this.f99433a), C14014s8.m97835a(this.f99433a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (network != null) {
                C13330bm.this.f99431c.mo97388b(C14014s8.m97834a(network, this.f99433a), C14014s8.m97835a(this.f99433a, network));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            if (C14014s8.m97836b(this.f99433a).equals("none")) {
                C13330bm.this.f99431c.mo97384a();
            }
        }
    }

    public C13330bm(InterfaceC14323zd interfaceC14323zd) {
        this.f99431c = interfaceC14323zd;
    }

    @Override // com.json.InterfaceC14286yd
    /* JADX INFO: renamed from: a */
    public void mo93752a() {
        this.f99432d = null;
    }

    @Override // com.json.InterfaceC14286yd
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public void mo93753a(Context context) {
        ConnectivityManager connectivityManager;
        if (Build.VERSION.SDK_INT < this.f99430b || this.f99432d == null || context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(this.f99432d);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Log.e(this.f99429a, "NetworkCallback for was not registered or already unregistered");
        }
    }

    @Override // com.json.InterfaceC14286yd
    @SuppressLint({"NewApi", "MissingPermission"})
    /* JADX INFO: renamed from: b */
    public void mo93754b(Context context) {
        if (Build.VERSION.SDK_INT >= this.f99430b) {
            mo93753a(context);
            if (C14014s8.m97836b(context).equals("none")) {
                this.f99431c.mo97384a();
            }
            if (this.f99432d == null) {
                this.f99432d = new a(context);
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    connectivityManager.registerNetworkCallback(networkRequestBuild, this.f99432d);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                Log.e(this.f99429a, "NetworkCallback was not able to register");
            }
        }
    }

    @Override // com.json.InterfaceC14286yd
    /* JADX INFO: renamed from: c */
    public JSONObject mo93755c(Context context) {
        return C14014s8.m97835a(context, C14014s8.m97832a(context));
    }
}
