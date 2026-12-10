package com.yandex.mobile.ads.impl;

import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.StartupParamsItem;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vd */
/* JADX INFO: loaded from: classes7.dex */
public final class C22624vd implements StartupParamsCallback {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22366rd f159856a;

    public C22624vd(@NotNull InterfaceC22366rd appMetricaStartupParamsCallback) {
        Intrinsics.m151744j(appMetricaStartupParamsCallback, "appMetricaStartupParamsCallback");
        this.f159856a = appMetricaStartupParamsCallback;
    }

    @Override // io.appmetrica.analytics.StartupParamsCallback
    public final void onReceive(@Nullable StartupParamsCallback.Result result) {
        Map<String, StartupParamsItem> map;
        StartupParamsItem startupParamsItem;
        Map<String, StartupParamsItem> map2;
        StartupParamsItem startupParamsItem2;
        Map<String, StartupParamsItem> map3;
        StartupParamsItem startupParamsItem3;
        InterfaceC22366rd interfaceC22366rd = this.f159856a;
        String id = null;
        String id2 = (result == null || (map3 = result.parameters) == null || (startupParamsItem3 = map3.get(StartupParamsCallback.APPMETRICA_UUID)) == null) ? null : startupParamsItem3.getId();
        String id3 = (result == null || (map2 = result.parameters) == null || (startupParamsItem2 = map2.get(StartupParamsCallback.APPMETRICA_DEVICE_ID)) == null) ? null : startupParamsItem2.getId();
        if (result != null && (map = result.parameters) != null && (startupParamsItem = map.get("appmetrica_get_ad_url")) != null) {
            id = startupParamsItem.getId();
        }
        interfaceC22366rd.mo138130a(new C22238pd(id2, id3, id));
    }

    @Override // io.appmetrica.analytics.StartupParamsCallback
    public final void onRequestError(@NotNull StartupParamsCallback.Reason reason, @Nullable StartupParamsCallback.Result result) {
        EnumC22311qd enumC22311qd;
        Intrinsics.m151744j(reason, "reason");
        InterfaceC22366rd interfaceC22366rd = this.f159856a;
        if (Intrinsics.m151739e(reason, StartupParamsCallback.Reason.NETWORK)) {
            enumC22311qd = EnumC22311qd.f157260c;
        } else {
            enumC22311qd = Intrinsics.m151739e(reason, StartupParamsCallback.Reason.INVALID_RESPONSE) ? EnumC22311qd.f157261d : EnumC22311qd.f157259b;
        }
        interfaceC22366rd.mo138131a(enumC22311qd);
    }
}
