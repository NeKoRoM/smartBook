package com.yandex.varioqub.appmetricaadapter.impl;

import com.yandex.varioqub.analyticadapter.AdapterIdentifiersCallback;
import io.appmetrica.analytics.StartupParamsCallback;

/* JADX INFO: renamed from: com.yandex.varioqub.appmetricaadapter.impl.b */
/* JADX INFO: loaded from: classes10.dex */
public final class C22939b implements StartupParamsCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdapterIdentifiersCallback f162257a;

    public C22939b(AdapterIdentifiersCallback adapterIdentifiersCallback) {
        this.f162257a = adapterIdentifiersCallback;
    }

    @Override // io.appmetrica.analytics.StartupParamsCallback
    public final void onReceive(StartupParamsCallback.Result result) {
        String str;
        AdapterIdentifiersCallback adapterIdentifiersCallback = this.f162257a;
        if (result == null || (str = result.uuid) == null) {
            str = "";
        }
        adapterIdentifiersCallback.onSuccess(str);
    }

    @Override // io.appmetrica.analytics.StartupParamsCallback
    public final void onRequestError(StartupParamsCallback.Reason reason, StartupParamsCallback.Result result) {
        this.f162257a.onError(reason.value);
    }
}
