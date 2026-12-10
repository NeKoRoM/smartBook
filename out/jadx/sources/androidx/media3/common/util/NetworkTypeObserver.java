package androidx.media3.common.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class NetworkTypeObserver {

    /* JADX INFO: renamed from: e */
    private static NetworkTypeObserver f39903e;

    /* JADX INFO: renamed from: a */
    private final Handler f39904a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f39905b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private final Object f39906c = new Object();

    /* JADX INFO: renamed from: d */
    private int f39907d = 0;

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class Api31 {

        private static final class DisplayInfoCallback extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a */
            private final NetworkTypeObserver f39908a;

            public DisplayInfoCallback(NetworkTypeObserver networkTypeObserver) {
                this.f39908a = networkTypeObserver;
            }

            @Override // android.telephony.TelephonyCallback.DisplayInfoListener
            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f39908a.m32803k(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m32806a(Context context, NetworkTypeObserver networkTypeObserver) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) Assertions.m32644e((TelephonyManager) context.getSystemService("phone"));
                DisplayInfoCallback displayInfoCallback = new DisplayInfoCallback(networkTypeObserver);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), displayInfoCallback);
                telephonyManager.unregisterTelephonyCallback(displayInfoCallback);
            } catch (RuntimeException unused) {
                networkTypeObserver.m32803k(5);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface Listener {
        /* JADX INFO: renamed from: a */
        void mo32807a(int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    private final class Receiver extends BroadcastReceiver {
        private Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iM32800g = NetworkTypeObserver.m32800g(context);
            if (Util.f39943a < 31 || iM32800g != 5) {
                NetworkTypeObserver.this.m32803k(iM32800g);
            } else {
                Api31.m32806a(context, NetworkTypeObserver.this);
            }
        }
    }

    private NetworkTypeObserver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new Receiver(), intentFilter);
    }

    /* JADX INFO: renamed from: d */
    public static synchronized NetworkTypeObserver m32798d(Context context) {
        try {
            if (f39903e == null) {
                f39903e = new NetworkTypeObserver(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f39903e;
    }

    /* JADX INFO: renamed from: e */
    private static int m32799e(NetworkInfo networkInfo) {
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
                return Util.f39943a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static int m32800g(Context context) {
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
                return m32799e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m32801h(Listener listener) {
        listener.mo32807a(m32804f());
    }

    /* JADX INFO: renamed from: j */
    private void m32802j() {
        for (WeakReference weakReference : this.f39905b) {
            if (weakReference.get() == null) {
                this.f39905b.remove(weakReference);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m32803k(int i3) {
        synchronized (this.f39906c) {
            try {
                if (this.f39907d == i3) {
                    return;
                }
                this.f39907d = i3;
                for (WeakReference weakReference : this.f39905b) {
                    Listener listener = (Listener) weakReference.get();
                    if (listener != null) {
                        listener.mo32807a(i3);
                    } else {
                        this.f39905b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public int m32804f() {
        int i3;
        synchronized (this.f39906c) {
            i3 = this.f39907d;
        }
        return i3;
    }

    /* JADX INFO: renamed from: i */
    public void m32805i(final Listener listener) {
        m32802j();
        this.f39905b.add(new WeakReference(listener));
        this.f39904a.post(new Runnable() { // from class: androidx.media3.common.util.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f39963b.m32801h(listener);
            }
        });
    }
}
