package com.p346my.tracker.obfuscated;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.l0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C18207l0 {

    /* JADX INFO: renamed from: a */
    private int f129941a = -1;

    /* JADX INFO: renamed from: b */
    private int f129942b = -1;

    /* JADX INFO: renamed from: c */
    private String f129943c;

    C18207l0() {
    }

    /* JADX INFO: renamed from: a */
    public void m118716a(Context context) {
        this.f129941a = -1;
        this.f129942b = -1;
        this.f129943c = null;
        if (C18222o0.m118745a("android.permission.ACCESS_NETWORK_STATE", context)) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
                if (activeNetworkInfo != null) {
                    int type = activeNetworkInfo.getType();
                    if (type == 0) {
                        this.f129941a = 2;
                    } else if (type != 1) {
                        this.f129941a = 1;
                    } else {
                        this.f129941a = 3;
                    }
                    this.f129943c = activeNetworkInfo.getType() == 0 ? activeNetworkInfo.getSubtypeName() : activeNetworkInfo.getTypeName();
                }
            } catch (SecurityException unused) {
                C18276z0.m119114a("No permissions for access to network state");
            }
        }
        if (C18222o0.m118744a() || !C18222o0.m118745a("android.permission.BLUETOOTH", context)) {
            return;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null) {
                this.f129942b = defaultAdapter.isEnabled() ? 1 : 0;
            }
        } catch (SecurityException unused2) {
            C18276z0.m119114a("Permission android.permission.BLUETOOTH check was positive, but still got security exception on the bluetooth provider");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118717a(C18242s0 c18242s0, Context context) {
        c18242s0.m118928a(this.f129941a, this.f129943c);
        int i3 = this.f129942b;
        if (i3 != -1) {
            c18242s0.m118974g(i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118718b(Context context) {
    }
}
