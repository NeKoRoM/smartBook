package com.bytedance.sdk.openadsdk.core;

import android.util.Base64;

/* JADX INFO: loaded from: classes8.dex */
public final class YFl {
    private static final String YFl = m58976tN();

    /* JADX INFO: renamed from: Sg */
    private static final String f66325Sg = C6707lG.AlY().mo59677tN();

    /* JADX INFO: renamed from: Sg */
    public static String m58975Sg() {
        return new String(Base64.decode(f66325Sg, 0)).substring(2);
    }

    public static String YFl() {
        return new String(Base64.decode(YFl, 0)).substring(2);
    }

    /* JADX INFO: renamed from: tN */
    private static String m58976tN() {
        char[] cArr = {203, 182, 168, 176, 207, 148, 149, 178, 205, 182, 149, 166, 134, 178, 184, 176, 206, 174, 187, 178, 150, 185, 167, 166};
        char[] cArr2 = new char[24];
        for (int i3 = 23; i3 >= 0; i3--) {
            cArr2[23 - i3] = (char) (cArr[i3] ^ 255);
        }
        return new String(cArr2);
    }
}
