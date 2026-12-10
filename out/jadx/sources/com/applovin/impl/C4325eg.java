package com.applovin.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.applovin.impl.eg */
/* JADX INFO: loaded from: classes8.dex */
public final class C4325eg {

    /* JADX INFO: renamed from: e */
    private static C4325eg f54242e;

    /* JADX INFO: renamed from: a */
    private final Handler f54243a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f54244b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private final Object f54245c = new Object();

    /* JADX INFO: renamed from: d */
    private int f54246d = 0;

    /* JADX INFO: renamed from: com.applovin.impl.eg$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static volatile boolean f54247a;
    }

    /* JADX INFO: renamed from: com.applovin.impl.eg$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo47629a(int i3);
    }

    /* JADX INFO: renamed from: com.applovin.impl.eg$d */
    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iM47625c = C4325eg.m47625c(context);
            int i3 = AbstractC5288xp.f60487a;
            if (i3 >= 29 && !b.f54247a && iM47625c == 5) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) AbstractC4198b1.m46363a((TelephonyManager) context.getSystemService("phone"));
                    e eVar = new e();
                    if (i3 < 31) {
                        telephonyManager.listen(eVar, 1);
                    } else {
                        telephonyManager.listen(eVar, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                    }
                    telephonyManager.listen(eVar, 0);
                    return;
                } catch (RuntimeException unused) {
                }
            }
            C4325eg.this.m47619a(iM47625c);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.eg$e */
    /* JADX INFO: loaded from: classes2.dex */
    private class e extends PhoneStateListener {
        private e() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            C4325eg.this.m47619a(overrideNetworkType == 3 || overrideNetworkType == 4 ? 10 : 5);
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            String string = serviceState == null ? "" : serviceState.toString();
            C4325eg.this.m47619a(string.contains("nrState=CONNECTED") || string.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    private C4325eg(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new d(), intentFilter);
    }

    /* JADX INFO: renamed from: a */
    private static int m47618a(NetworkInfo networkInfo) {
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
                return AbstractC5288xp.f60487a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47619a(int i3) {
        synchronized (this.f54245c) {
            try {
                if (this.f54246d == i3) {
                    return;
                }
                this.f54246d = i3;
                for (WeakReference weakReference : this.f54244b) {
                    c cVar = (c) weakReference.get();
                    if (cVar != null) {
                        cVar.mo47629a(i3);
                    } else {
                        this.f54244b.remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m47620a(c cVar) {
        cVar.mo47629a(m47626a());
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C4325eg m47623b(Context context) {
        try {
            if (f54242e == null) {
                f54242e = new C4325eg(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54242e;
    }

    /* JADX INFO: renamed from: b */
    private void m47624b() {
        for (WeakReference weakReference : this.f54244b) {
            if (weakReference.get() == null) {
                this.f54244b.remove(weakReference);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static int m47625c(Context context) {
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
                    if (type == 9) {
                        return 7;
                    }
                    if (type != 4 && type != 5) {
                        return type != 6 ? 8 : 5;
                    }
                }
                return m47618a(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public int m47626a() {
        int i3;
        synchronized (this.f54245c) {
            i3 = this.f54246d;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public void m47627b(final c cVar) {
        m47624b();
        this.f54244b.add(new WeakReference(cVar));
        this.f54243a.post(new Runnable() { // from class: com.applovin.impl.ev
            @Override // java.lang.Runnable
            public final void run() {
                this.f54309b.m47620a(cVar);
            }
        });
    }
}
