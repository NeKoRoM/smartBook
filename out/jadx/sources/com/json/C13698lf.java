package com.json;

import android.webkit.JavascriptInterface;

/* JADX INFO: renamed from: com.ironsource.lf */
/* JADX INFO: loaded from: classes8.dex */
public class C13698lf {

    /* JADX INFO: renamed from: a */
    private C13873of f101110a;

    C13698lf(C13873of c13873of) {
        this.f101110a = c13873of;
    }

    @JavascriptInterface
    public void receiveMessageFromExternal(String str) {
        this.f101110a.handleMessageFromAd(str);
    }
}
