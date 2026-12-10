package com.yandex.mobile.ads.impl;

import com.monetization.ads.mediation.base.C17678a;
import com.monetization.ads.mediation.base.MediatedAdapterInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class jt0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static HashMap m137846a(@NotNull C17678a mediatedAdapter) {
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        HashMap map = new HashMap();
        try {
            MediatedAdapterInfo adapterInfo = mediatedAdapter.getAdapterInfo();
            String str = adapterInfo.getCom.ironsource.qs.c java.lang.String();
            String str2 = "null";
            if (str == null) {
                str = "null";
            }
            map.put("mediation_adapter_version", str);
            String networkName = adapterInfo.getNetworkName();
            if (networkName == null) {
                networkName = "null";
            }
            map.put("mediation_network_name", networkName);
            String networkSdkVersion = adapterInfo.getNetworkSdkVersion();
            if (networkSdkVersion != null) {
                str2 = networkSdkVersion;
            }
            map.put("mediation_network_sdk_version", str2);
        } catch (Exception unused) {
            dl0.m135498c(new Object[0]);
        }
        return map;
    }
}
