package com.unity3d.scar.adapter.common;

/* JADX INFO: loaded from: classes.dex */
public interface IScarRewardedAdListenerWrapper extends IScarAdListenerWrapper {
    void onAdFailedToShow(int i3, String str);

    void onAdImpression();

    void onUserEarnedReward();
}
