package com.yandex.varioqub.appmetricaadapter.impl;

import com.yandex.varioqub.analyticadapter.AdapterIdentifiersCallback;
import io.appmetrica.analytics.StartupParamsCallback;

/* JADX INFO: renamed from: com.yandex.varioqub.appmetricaadapter.impl.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C22938a implements StartupParamsCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdapterIdentifiersCallback f162256a;

    public C22938a(AdapterIdentifiersCallback adapterIdentifiersCallback) {
        this.f162256a = adapterIdentifiersCallback;
    }

    @Override // io.appmetrica.analytics.StartupParamsCallback
    public final void onReceive(StartupParamsCallback.Result result) {
        String str;
        AdapterIdentifiersCallback adapterIdentifiersCallback = this.f162256a;
        if (result == null || (str = result.deviceId) == null) {
            str = "";
        }
        adapterIdentifiersCallback.onSuccess(str);
    }

    @Override // io.appmetrica.analytics.StartupParamsCallback
    public final void onRequestError(StartupParamsCallback.Reason reason, StartupParamsCallback.Result result) {
        this.f162256a.onError(reason.value);
    }
}
