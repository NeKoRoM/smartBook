package com.yandex.varioqub.appmetricaadapter.impl;

import com.yandex.metrica.IIdentifierCallback;
import com.yandex.varioqub.analyticadapter.AdapterIdentifiersCallback;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.varioqub.appmetricaadapter.impl.g */
/* JADX INFO: loaded from: classes.dex */
public final class C22944g implements IIdentifierCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdapterIdentifiersCallback f162259a;

    public C22944g(AdapterIdentifiersCallback adapterIdentifiersCallback) {
        this.f162259a = adapterIdentifiersCallback;
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public final void onReceive(Map map) {
        AdapterIdentifiersCallback adapterIdentifiersCallback = this.f162259a;
        String str = (String) map.get("yandex_mobile_metrica_device_id");
        if (str == null) {
            str = "";
        }
        adapterIdentifiersCallback.onSuccess(str);
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public final void onRequestError(IIdentifierCallback.Reason reason) {
        this.f162259a.onError(reason.toString());
    }
}
