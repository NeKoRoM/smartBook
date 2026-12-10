package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class vz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f160364a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f160365b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final r21 f160366c;

    public vz0(@NotNull String assetName, @NotNull String clickActionType, @Nullable r21 r21Var) {
        Intrinsics.m151744j(assetName, "assetName");
        Intrinsics.m151744j(clickActionType, "clickActionType");
        this.f160364a = assetName;
        this.f160365b = clickActionType;
        this.f160366c = r21Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m142268a() {
        Map mapD = MapsKt.m151193d();
        mapD.put("asset_name", this.f160364a);
        mapD.put("action_type", this.f160365b);
        r21 r21Var = this.f160366c;
        if (r21Var != null) {
            mapD.putAll(r21Var.m140223a().m135832b());
        }
        return MapsKt.m151192c(mapD);
    }
}
