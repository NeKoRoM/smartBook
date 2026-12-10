package io.appmetrica.analytics.internal.p390js;

import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.C24173i1;

/* JADX INFO: loaded from: classes10.dex */
public class AppMetricaInitializerJsInterface {

    /* JADX INFO: renamed from: a */
    private final C24173i1 f166096a;

    public AppMetricaInitializerJsInterface(@NonNull C24173i1 c24173i1) {
        this.f166096a = c24173i1;
    }

    @JavascriptInterface
    public void init(String str) {
        this.f166096a.m145308c(str);
    }
}
