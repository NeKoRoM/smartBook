package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.YI */
/* JADX INFO: loaded from: classes2.dex */
public class C6969YI {
    private static volatile boolean AlY = true;

    /* JADX INFO: renamed from: Sg */
    private static String f67546Sg;
    private static String YFl;

    /* JADX INFO: renamed from: tN */
    private static String f67547tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.YI$YFl */
    /* JADX INFO: loaded from: classes12.dex */
    public static class YFl extends com.bytedance.sdk.component.qsH.qsH {
        public static AtomicBoolean YFl = new AtomicBoolean(false);

        /* JADX INFO: renamed from: Sg */
        private static final AtomicLong f67548Sg = new AtomicLong(0);

        public YFl(String str, int i3) {
            super(str, i3);
        }

        public static void YFl() {
            if (YFl.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = f67548Sg;
            if (jCurrentTimeMillis - atomicLong.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                return;
            }
            atomicLong.set(jCurrentTimeMillis);
            C6979mn.m60174Sg((com.bytedance.sdk.component.qsH.qsH) new YFl("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            YFl.set(true);
            C6969YI.m60143wN();
            YFl.set(false);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static String m60141Sg() {
        try {
            YFl.YFl();
            if (!AlY) {
                StringBuilder sb = new StringBuilder("getMCC");
                sb.append(AlY ? "Have SIM card" : "No SIM card, MCC returns null");
                com.bytedance.sdk.component.utils.YoT.YFl("MCC", sb.toString());
                return null;
            }
            Configuration configuration = C6707lG.YFl().getResources().getConfiguration();
            int i3 = configuration.mcc;
            String strValueOf = i3 != 0 ? String.valueOf(i3) : f67546Sg;
            com.bytedance.sdk.component.utils.YoT.YFl("MCC", "config=" + configuration.mcc + ",sMCC=" + f67546Sg);
            return strValueOf;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("SimUtils", th.getMessage());
            return null;
        }
    }

    public static String YFl() {
        YFl.YFl();
        return YFl;
    }

    /* JADX INFO: renamed from: tN */
    public static String m60142tN() {
        YFl.YFl();
        return f67547tN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wN */
    public static void m60143wN() {
        String simOperatorName;
        String simOperator;
        String strSubstring;
        if (C6707lG.YFl() == null) {
            return;
        }
        AlY = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) C6707lG.YFl().getSystemService("phone");
            try {
                int simState = telephonyManager.getSimState();
                if (simState == 0 || simState == 1) {
                    AlY = false;
                }
                com.bytedance.sdk.component.utils.YoT.YFl("MCC", AlY ? "Have SIM card" : "No SIM card");
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("SimUtils", th.getMessage());
            }
            String str = null;
            try {
                simOperatorName = telephonyManager.getSimOperatorName();
            } catch (Throwable unused) {
                simOperatorName = null;
            }
            try {
                simOperator = telephonyManager.getNetworkOperator();
            } catch (Throwable unused2) {
                simOperator = null;
            }
            if (simOperator == null || simOperator.length() < 5) {
                try {
                    simOperator = telephonyManager.getSimOperator();
                } catch (Throwable unused3) {
                }
            }
            if (TextUtils.isEmpty(simOperator) || simOperator.length() <= 4) {
                strSubstring = null;
            } else {
                String strSubstring2 = simOperator.substring(0, 3);
                strSubstring = simOperator.substring(3);
                str = strSubstring2;
            }
            if (!TextUtils.isEmpty(simOperatorName)) {
                YFl = simOperatorName;
            }
            if (!TextUtils.isEmpty(str)) {
                f67546Sg = str;
            }
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            f67547tN = strSubstring;
        } catch (Throwable unused4) {
        }
    }
}
