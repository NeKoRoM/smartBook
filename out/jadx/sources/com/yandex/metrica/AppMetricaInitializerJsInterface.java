package com.yandex.metrica;

import android.webkit.JavascriptInterface;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.p356ob.C21079vg;

/* JADX INFO: loaded from: classes10.dex */
public class AppMetricaInitializerJsInterface {

    /* JADX INFO: renamed from: a */
    private final C21079vg f144462a;

    public AppMetricaInitializerJsInterface(@NonNull C21079vg c21079vg) {
        this.f144462a = c21079vg;
    }

    @JavascriptInterface
    public void init(String str) {
        this.f144462a.m133204c(str);
    }
}
