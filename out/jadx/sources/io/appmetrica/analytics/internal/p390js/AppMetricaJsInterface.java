package io.appmetrica.analytics.internal.p390js;

import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C24173i1;

/* JADX INFO: loaded from: classes14.dex */
public class AppMetricaJsInterface {

    /* JADX INFO: renamed from: a */
    private final C24173i1 f166097a;

    public AppMetricaJsInterface(@NonNull C24173i1 c24173i1) {
        this.f166097a = c24173i1;
    }

    @JavascriptInterface
    public void reportEvent(String str, String str2) {
        this.f166097a.m145312d(str, str2);
    }
}
