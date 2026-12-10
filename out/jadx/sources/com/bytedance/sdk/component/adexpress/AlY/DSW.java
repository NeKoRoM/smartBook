package com.bytedance.sdk.component.adexpress.AlY;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes7.dex */
public class DSW {
    /* JADX INFO: renamed from: Sg */
    public static boolean m56892Sg(String str) {
        return com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && YFl(str);
    }

    public static boolean YFl(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }
}
