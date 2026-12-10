package com.google.android.exoplayer2.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class NetworkTypeObserver {

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList f80557a;

    /* JADX INFO: renamed from: b */
    private final Object f80558b;

    /* JADX INFO: renamed from: c */
    private int f80559c;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    private static final class Api31 {

        /* JADX INFO: loaded from: classes6.dex */
        private static final class DisplayInfoCallback extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a */
            private final NetworkTypeObserver f80560a;

            public DisplayInfoCallback(NetworkTypeObserver networkTypeObserver) {
                this.f80560a = networkTypeObserver;
            }

            @Override // android.telephony.TelephonyCallback.DisplayInfoListener
            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f80560a.m73806e(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m73807a(Context context, NetworkTypeObserver networkTypeObserver) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) Assertions.m73586e((TelephonyManager) context.getSystemService("phone"));
                DisplayInfoCallback displayInfoCallback = new DisplayInfoCallback(networkTypeObserver);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), displayInfoCallback);
                telephonyManager.unregisterTelephonyCallback(displayInfoCallback);
            } catch (RuntimeException unused) {
                networkTypeObserver.m73806e(5);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void m73808a(int i3);
    }

    private final class Receiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NetworkTypeObserver f80561a;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iM73805d = NetworkTypeObserver.m73805d(context);
            if (Util.f80617a < 31 || iM73805d != 5) {
                this.f80561a.m73806e(iM73805d);
            } else {
                Api31.m73807a(context, this.f80561a);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m73804c(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Util.f80617a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m73805d(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i3 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i3 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return m73804c(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m73806e(int i3) {
        synchronized (this.f80558b) {
            try {
                if (this.f80559c == i3) {
                    return;
                }
                this.f80559c = i3;
                for (WeakReference weakReference : this.f80557a) {
                    Listener listener = (Listener) weakReference.get();
                    if (listener != null) {
                        listener.m73808a(i3);
                    } else {
                        this.f80557a.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
