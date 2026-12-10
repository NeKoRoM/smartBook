package com.json.sdk.controller;

import android.webkit.JavascriptInterface;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.r */
/* JADX INFO: loaded from: classes11.dex */
class C14053r {

    /* JADX INFO: renamed from: a */
    private C14054s f103290a;

    /* JADX INFO: renamed from: b */
    private boolean f103291b = false;

    C14053r(C14054s c14054s) {
        this.f103290a = c14054s;
    }

    @JavascriptInterface
    public String getTokenForMessaging() {
        if (this.f103291b) {
            return "";
        }
        this.f103291b = true;
        return this.f103290a.m98027b();
    }
}
