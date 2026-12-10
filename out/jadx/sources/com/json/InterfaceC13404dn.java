package com.json;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.dn */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC13404dn extends InterfaceC13294an {
    void onInterstitialAdRewarded(String str, int i3);

    void onInterstitialClick();

    void onInterstitialClose();

    void onInterstitialEventNotificationReceived(String str, JSONObject jSONObject);

    void onInterstitialInitFailed(String str);

    void onInterstitialInitSuccess();

    void onInterstitialLoadFailed(String str);

    void onInterstitialLoadSuccess(C13802mi c13802mi);

    void onInterstitialOpen();

    void onInterstitialShowFailed(String str);

    void onInterstitialShowSuccess();
}
