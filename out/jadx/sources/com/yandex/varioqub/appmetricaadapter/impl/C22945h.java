package com.yandex.varioqub.appmetricaadapter.impl;

import com.yandex.metrica.IIdentifierCallback;
import com.yandex.varioqub.analyticadapter.AdapterIdentifiersCallback;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.varioqub.appmetricaadapter.impl.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C22945h implements IIdentifierCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdapterIdentifiersCallback f162260a;

    public C22945h(AdapterIdentifiersCallback adapterIdentifiersCallback) {
        this.f162260a = adapterIdentifiersCallback;
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public final void onReceive(Map map) {
        AdapterIdentifiersCallback adapterIdentifiersCallback = this.f162260a;
        String str = (String) map.get("yandex_mobile_metrica_uuid");
        if (str == null) {
            str = "";
        }
        adapterIdentifiersCallback.onSuccess(str);
    }

    @Override // com.yandex.metrica.IIdentifierCallback
    public final void onRequestError(IIdentifierCallback.Reason reason) {
        this.f162260a.onError(reason.toString());
    }
}
