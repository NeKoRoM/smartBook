package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.base.C17678a;
import com.monetization.ads.mediation.base.MediatedAdapterInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class qu0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final mt0 f157434a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jt0 f157435b;

    public /* synthetic */ qu0(mt0 mt0Var) {
        this(mt0Var, new jt0());
    }

    public qu0(@NotNull mt0 mediatedAdapterReporter, @NotNull jt0 mediatedAdapterInfoReportDataProvider) {
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(mediatedAdapterInfoReportDataProvider, "mediatedAdapterInfoReportDataProvider");
        this.f157434a = mediatedAdapterReporter;
        this.f157435b = mediatedAdapterInfoReportDataProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m140141a(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @Nullable C17678a c17678a) {
        MediatedAdapterInfo adapterInfo;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Map<String, ? extends Object> mapR = MapsKt.m151213r(TuplesKt.m150704a("status", "success"));
        if (c17678a != null) {
            this.f157435b.getClass();
            mapR.putAll(jt0.m137846a(c17678a));
        }
        this.f157434a.m138982h(context, mediationNetwork, mapR, (c17678a == null || (adapterInfo = c17678a.getAdapterInfo()) == null) ? null : adapterInfo.getNetworkName());
    }

    /* JADX INFO: renamed from: a */
    public final void m140142a(@NotNull Context context, @NotNull MediationNetwork mediationNetwork, @Nullable C17678a c17678a, @NotNull String failureReason, @Nullable Long l2) {
        MediatedAdapterInfo adapterInfo;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(failureReason, "failureReason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("failure_reason", failureReason);
        linkedHashMap.put("status", "error");
        if (l2 != null) {
            linkedHashMap.put("response_time", l2);
        }
        if (c17678a != null) {
            this.f157435b.getClass();
            linkedHashMap.putAll(jt0.m137846a(c17678a));
        }
        this.f157434a.m138982h(context, mediationNetwork, linkedHashMap, (c17678a == null || (adapterInfo = c17678a.getAdapterInfo()) == null) ? null : adapterInfo.getNetworkName());
    }
}
