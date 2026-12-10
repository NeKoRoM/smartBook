package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.rkt.C6929tN;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.json.C14170v8;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class pDU {
    private static volatile HandlerThread DSW;
    public static volatile boolean YFl;

    /* JADX INFO: renamed from: wN */
    public static long f66824wN;

    /* JADX INFO: renamed from: Sg */
    public static AtomicBoolean f66821Sg = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tN */
    public static long f66822tN = 0;

    /* JADX INFO: renamed from: vc */
    private static volatile int f66823vc = 0;
    public static float AlY = 1.0f;
    private static volatile Handler qsH = null;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_init_handle", 10);
        DSW = handlerThread;
        handlerThread.start();
        f66824wN = System.currentTimeMillis();
    }

    public static int AlY() {
        return f66823vc;
    }

    public static void DSW() {
        m59522Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.pDU.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6929tN.YFl(new com.bytedance.sdk.openadsdk.rkt.AlY() { // from class: com.bytedance.sdk.openadsdk.core.pDU.2.1
                        @Override // com.bytedance.sdk.openadsdk.rkt.AlY
                        public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
                            com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFl = new com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl();
                            yFl.m59991Sg(C14170v8.a.f103990e);
                            return yFl;
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.YFl("InitHelper", th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static Handler m59522Sg() {
        if (DSW == null || !DSW.isAlive()) {
            synchronized (pDU.class) {
                try {
                    if (DSW == null || !DSW.isAlive()) {
                        HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                        DSW = handlerThread;
                        handlerThread.start();
                        qsH = new Handler(DSW.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (qsH == null) {
            synchronized (pDU.class) {
                try {
                    if (qsH == null) {
                        qsH = new Handler(DSW.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return qsH;
    }

    public static long YFl() {
        return f66824wN;
    }

    public static void YFl(int i3) {
        f66823vc = i3;
    }

    public static void YFl(long j3) {
        f66824wN = j3;
    }

    public static void YFl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                if ("mediation".equals(jSONObject.optString("name", ""))) {
                    NjR.m58904Sg().m58913Sg(jSONObject.optString("value", ""));
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("InitHelper", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: tN */
    public static Handler m59523tN() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: vc */
    public static void m59524vc() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f66822tN <= 10000) {
            return;
        }
        f66822tN = jElapsedRealtime;
        C6979mn.YFl(new com.bytedance.sdk.component.qsH.qsH("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.pDU.1
            @Override // java.lang.Runnable
            public void run() {
                String strM59698tN = com.bytedance.sdk.openadsdk.core.settings.rkt.m59698tN(C6707lG.YFl());
                if (TextUtils.equals(strM59698tN, com.bytedance.sdk.openadsdk.core.settings.rkt.AlY)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().YFl(6, true);
                com.bytedance.sdk.openadsdk.core.settings.rkt.AlY = strM59698tN;
            }
        });
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m59525wN() {
        return AlY() == 1;
    }
}
