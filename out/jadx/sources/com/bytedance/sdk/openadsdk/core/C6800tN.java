package com.bytedance.sdk.openadsdk.core;

import android.content.Context;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.tN */
/* JADX INFO: loaded from: classes6.dex */
public class C6800tN {
    private static volatile C6800tN YFl;

    private C6800tN() {
    }

    public static C6800tN YFl(Context context) {
        if (YFl == null) {
            synchronized (C6800tN.class) {
                try {
                    if (YFl == null) {
                        YFl = new C6800tN();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public int m59704Sg(String str, int i3) {
        return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("ttopenadsdk", str, i3);
    }

    /* JADX INFO: renamed from: Sg */
    public Long m59705Sg(String str, long j3) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("ttopenadsdk", str, j3));
    }

    /* JADX INFO: renamed from: Sg */
    public String m59706Sg(String str, String str2) {
        return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg("ttopenadsdk", str, str2);
    }

    public void YFl(String str, int i3) {
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("ttopenadsdk", str, Integer.valueOf(i3));
    }

    public void YFl(String str, long j3) {
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("ttopenadsdk", str, Long.valueOf(j3));
    }

    public void YFl(String str, String str2) {
        com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl("ttopenadsdk", str, str2);
    }
}
