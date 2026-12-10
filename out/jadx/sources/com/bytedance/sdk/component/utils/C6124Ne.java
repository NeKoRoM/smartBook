package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.Ne */
/* JADX INFO: loaded from: classes8.dex */
public class C6124Ne {
    private static final Object YFl = new Object();

    /* JADX INFO: renamed from: Sg */
    private static final Map<YFl, Object> f64622Sg = new ConcurrentHashMap();

    /* JADX INFO: renamed from: tN */
    private static AtomicBoolean f64623tN = new AtomicBoolean(false);
    private static volatile int AlY = -1;

    /* JADX INFO: renamed from: wN */
    private static volatile long f64625wN = 0;

    /* JADX INFO: renamed from: vc */
    private static volatile int f64624vc = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    private static rkt DSW = null;
    private static final AtomicBoolean qsH = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.Ne$Sg */
    /* JADX INFO: loaded from: classes4.dex */
    private static class Sg extends BroadcastReceiver {
        private Sg() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z2 = false;
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (C6124Ne.f64622Sg != null && C6124Ne.f64622Sg.size() > 0) {
                z2 = true;
            }
            C6124Ne.m57477Sg(context, intent, z2, booleanExtra);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.Ne$YFl */
    public interface YFl {
        void YFl(Context context, Intent intent, boolean z2, int i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static int m57475Sg(Context context) {
        AlY = m57478tN(context);
        f64625wN = SystemClock.elapsedRealtime();
        return AlY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m57476Sg(Context context, Intent intent, int i3, boolean z2) {
        Map<YFl, Object> map = f64622Sg;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (YFl yFl : map.keySet()) {
            if (yFl != null) {
                yFl.YFl(context, intent, !z2, i3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m57477Sg(final Context context, final Intent intent, final boolean z2, final boolean z3) {
        if (!z2 && z3) {
            AlY = 0;
        } else if (qsH.compareAndSet(false, true)) {
            C6119vc.m57448Sg(new com.bytedance.sdk.component.qsH.qsH("getNetworkType") { // from class: com.bytedance.sdk.component.utils.Ne.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = C6124Ne.AlY = z3 ? 0 : C6124Ne.m57475Sg(context);
                    C6124Ne.qsH.set(false);
                    if (z2) {
                        C6124Ne.m57476Sg(context, intent, C6124Ne.AlY, z3);
                    }
                }
            });
        }
    }

    public static int YFl(Context context, long j3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (f64625wN + j3 > jElapsedRealtime && AlY != -1) {
            if (jElapsedRealtime - f64625wN >= f64624vc) {
                m57477Sg(context, (Intent) null, false, false);
            }
            return AlY;
        }
        return m57475Sg(context);
    }

    public static void YFl(YFl yFl) {
        if (yFl == null) {
            return;
        }
        f64622Sg.remove(yFl);
    }

    public static void YFl(YFl yFl, Context context) {
        if (yFl == null) {
            return;
        }
        if (!f64623tN.get()) {
            try {
                context.registerReceiver(new Sg(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                f64623tN.set(true);
            } catch (Throwable unused) {
            }
        }
        f64622Sg.put(yFl, YFl);
    }

    /* JADX INFO: renamed from: tN */
    private static int m57478tN(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        rkt rktVar = DSW;
                        return (rktVar == null || !rktVar.YFl(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }
}
