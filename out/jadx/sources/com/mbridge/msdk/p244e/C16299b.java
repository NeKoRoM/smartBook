package com.mbridge.msdk.p244e;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.MBConfiguration;

/* JADX INFO: renamed from: com.mbridge.msdk.e.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C16299b {

    /* JADX INFO: renamed from: a */
    private static volatile Boolean f122651a;

    /* JADX INFO: renamed from: b */
    private static volatile Boolean f122652b;

    /* JADX INFO: renamed from: a */
    public static boolean m111872a() {
        if (f122651a == null) {
            try {
                boolean z2 = Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) == 2;
                f122651a = Boolean.valueOf(z2);
                return z2;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("CommonUtils", "isChina", e3);
                }
            }
        }
        return f122651a != null && f122651a.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m111873b() {
        if (f122652b == null) {
            try {
                boolean z2 = Integer.parseInt(String.valueOf(MBConfiguration.SDK_VERSION.charAt(10))) == 1;
                f122652b = Boolean.valueOf(z2);
                return z2;
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("CommonUtils", "isOversea", e3);
                }
            }
        }
        return f122652b != null && f122652b.booleanValue();
    }
}
