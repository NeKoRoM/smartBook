package com.mbridge.msdk.out;

import com.mbridge.msdk.p244e.C16296a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class NativeAdWithCodeListener implements NativeListener.NativeAdListener {
    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String str) {
        onAdLoadErrorWithCode(C16296a.m111865a(1000, str), str);
    }

    public abstract void onAdLoadErrorWithCode(int i3, String str);
}
