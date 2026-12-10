package com.yandex.varioqub.appmetricaadapter.impl;

import android.content.Context;
import com.yandex.metrica.C21201p;
import com.yandex.metrica.ModulesFacade;
import com.yandex.metrica.YandexMetrica;
import com.yandex.varioqub.analyticadapter.AdapterIdentifiersCallback;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.yandex.varioqub.appmetricaadapter.impl.i */
/* JADX INFO: loaded from: classes14.dex */
public final class C22946i implements InterfaceC22941d {
    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: a */
    public final void mo143668a(Context context, AdapterIdentifiersCallback adapterIdentifiersCallback) {
        C21201p.m133632a(context, new C22945h(adapterIdentifiersCallback), "yandex_mobile_metrica_uuid");
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: a */
    public final void mo143669a(Context context, String str) {
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: a */
    public final void mo143670a(byte[] bArr) {
        ModulesFacade.setSessionExtra("varioqub", bArr);
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: b */
    public final void mo143671b(LinkedHashMap linkedHashMap) {
        YandexMetrica.reportEvent("com.yandex.varioqub.activate_config", linkedHashMap);
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: c */
    public final void mo143672c(Context context, AdapterIdentifiersCallback adapterIdentifiersCallback) {
        C21201p.m133632a(context, new C22944g(adapterIdentifiersCallback), "yandex_mobile_metrica_device_id");
    }
}
