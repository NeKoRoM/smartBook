package com.bytedance.sdk.openadsdk;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.component.p158tN.C6578Sg;
import com.bytedance.sdk.openadsdk.component.reward.C6554nc;
import com.bytedance.sdk.openadsdk.component.reward.C6576wN;
import com.bytedance.sdk.openadsdk.component.reward.DSW;
import com.bytedance.sdk.openadsdk.component.reward.YoT;

/* JADX INFO: loaded from: classes7.dex */
public class TTC3Proxy {
    /* JADX INFO: renamed from: a */
    public static void m57991a(Context context) {
        try {
            YoT.YFl(context).YFl();
        } catch (Throwable unused) {
        }
        try {
            C6576wN.YFl(context).YFl();
        } catch (Throwable unused2) {
        }
    }

    public static void loadFull(Context context, AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        adSlot.setDurationSlotType(8);
        C6576wN.YFl(context).YFl(adSlot, new C6578Sg(pAGInterstitialAdLoadListener));
    }

    public static void loadReward(Context context, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        adSlot.setDurationSlotType(7);
        YoT.YFl(context).YFl(adSlot, new DSW(pAGRewardedAdLoadListener));
    }

    public static void verityPlayable(String str, int i3, String str2, String str3, String str4) {
        C6554nc.YFl(str, i3, str2, str3, str4);
    }
}
