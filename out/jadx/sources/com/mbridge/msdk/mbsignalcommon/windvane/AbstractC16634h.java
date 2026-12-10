package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.h */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC16634h {

    /* JADX INFO: renamed from: b */
    protected Context f124166b;

    /* JADX INFO: renamed from: c */
    protected Object f124167c;

    /* JADX INFO: renamed from: d */
    protected WindVaneWebView f124168d;

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        this.f124166b = context;
        this.f124168d = windVaneWebView;
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        this.f124167c = obj;
        this.f124168d = windVaneWebView;
    }
}
