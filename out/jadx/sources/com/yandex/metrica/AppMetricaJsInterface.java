package com.yandex.metrica;

import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C21079vg;

/* JADX INFO: loaded from: classes11.dex */
public class AppMetricaJsInterface {

    /* JADX INFO: renamed from: a */
    private final C21079vg f144463a;

    public AppMetricaJsInterface(@NonNull C21079vg c21079vg) {
        this.f144463a = c21079vg;
    }

    @JavascriptInterface
    public void reportEvent(String str, String str2) {
        this.f144463a.m133205c(str, str2);
    }
}
