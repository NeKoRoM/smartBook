package com.yandex.varioqub.appmetricaadapter.impl;

import android.content.Context;
import com.yandex.varioqub.analyticadapter.AdapterIdentifiersCallback;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.IModuleReporter;
import io.appmetrica.analytics.ModulesFacade;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: com.yandex.varioqub.appmetricaadapter.impl.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C22940c implements InterfaceC22941d {

    /* JADX INFO: renamed from: a */
    public IModuleReporter f162258a;

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: a */
    public final void mo143668a(Context context, AdapterIdentifiersCallback adapterIdentifiersCallback) {
        AppMetrica.requestStartupParams(context, new C22939b(adapterIdentifiersCallback), CollectionsKt.m151033e(StartupParamsCallback.APPMETRICA_UUID));
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: a */
    public final void mo143669a(Context context, String str) {
        this.f162258a = ModulesFacade.getModuleReporter(context, str);
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: a */
    public final void mo143670a(byte[] bArr) {
        IModuleReporter iModuleReporter = this.f162258a;
        if (iModuleReporter != null) {
            iModuleReporter.setSessionExtra("varioqub", bArr);
        } else {
            ModulesFacade.setSessionExtra("varioqub", bArr);
        }
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: b */
    public final void mo143671b(LinkedHashMap linkedHashMap) {
        AppMetrica.reportEvent("com.yandex.varioqub.activate_config", linkedHashMap);
    }

    @Override // com.yandex.varioqub.appmetricaadapter.impl.InterfaceC22941d
    /* JADX INFO: renamed from: c */
    public final void mo143672c(Context context, AdapterIdentifiersCallback adapterIdentifiersCallback) {
        AppMetrica.requestStartupParams(context, new C22938a(adapterIdentifiersCallback), CollectionsKt.m151033e(StartupParamsCallback.APPMETRICA_DEVICE_ID));
    }
}
