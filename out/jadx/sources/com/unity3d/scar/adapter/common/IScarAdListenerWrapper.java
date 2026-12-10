package com.unity3d.scar.adapter.common;

/* JADX INFO: loaded from: classes5.dex */
public interface IScarAdListenerWrapper {
    void onAdClicked();

    void onAdClosed();

    void onAdFailedToLoad(int i3, String str);

    void onAdLoaded();

    void onAdOpened();
}
