package com.yandex.mobile.ads.impl;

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
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class k71 {

    /* JADX INFO: renamed from: e */
    @Nullable
    private static k71 f154427e;

    /* JADX INFO: renamed from: a */
    private final Handler f154428a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList<WeakReference<InterfaceC21909b>> f154429b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    private final Object f154430c = new Object();

    /* JADX INFO: renamed from: d */
    @GuardedBy
    private int f154431d = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k71$a */
    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    private static final class C21908a {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k71$a$a */
        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a */
            private final k71 f154432a;

            public a(k71 k71Var) {
                this.f154432a = k71Var;
            }

            @Override // android.telephony.TelephonyCallback.DisplayInfoListener
            public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f154432a.m137941a(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m137949a(Context context, k71 k71Var) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                telephonyManager.getClass();
                a aVar = new a(k71Var);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                k71Var.m137941a(5);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k71$b */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC21909b {
        /* JADX INFO: renamed from: a */
        void mo137950a(int i3);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k71$c */
    /* JADX INFO: loaded from: classes4.dex */
    private final class C21910c extends BroadcastReceiver {
        private C21910c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int iM137944b = k71.m137944b(context);
            if (u12.f159069a < 31 || iM137944b != 5) {
                k71.this.m137941a(iM137944b);
            } else {
                C21908a.m137949a(context, k71.this);
            }
        }
    }

    private k71(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new C21910c(), intentFilter);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized k71 m137940a(Context context) {
        try {
            if (f154427e == null) {
                f154427e = new k71(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f154427e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m137941a(int i3) {
        synchronized (this.f154430c) {
            try {
                if (this.f154431d == i3) {
                    return;
                }
                this.f154431d = i3;
                for (WeakReference<InterfaceC21909b> weakReference : this.f154429b) {
                    InterfaceC21909b interfaceC21909b = weakReference.get();
                    if (interfaceC21909b != null) {
                        interfaceC21909b.mo137950a(i3);
                    } else {
                        this.f154429b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m137942a(InterfaceC21909b interfaceC21909b) {
        interfaceC21909b.mo137950a(m137947a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m137944b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return 1;
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                if (type == 1) {
                    return 2;
                }
                if (type == 9) {
                    return 7;
                }
                if (type != 4 && type != 5) {
                    return type != 6 ? 8 : 5;
                }
            }
            switch (activeNetworkInfo.getSubtype()) {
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
                    return u12.f159069a >= 29 ? 9 : 0;
            }
        } catch (SecurityException unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m137947a() {
        int i3;
        synchronized (this.f154430c) {
            i3 = this.f154431d;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m137948b(final InterfaceC21909b interfaceC21909b) {
        for (WeakReference<InterfaceC21909b> weakReference : this.f154429b) {
            if (weakReference.get() == null) {
                this.f154429b.remove(weakReference);
            }
        }
        this.f154429b.add(new WeakReference<>(interfaceC21909b));
        this.f154428a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.im2
            @Override // java.lang.Runnable
            public final void run() {
                this.f153865b.m137942a(interfaceC21909b);
            }
        });
    }
}
