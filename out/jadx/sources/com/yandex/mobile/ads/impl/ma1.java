package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ma1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f155422a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final MediationData f155423b;

    public ma1(@Nullable String str, @NotNull MediationData mediationData) {
        Intrinsics.m151744j(mediationData, "mediationData");
        this.f155422a = str;
        this.f155423b = mediationData;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, String> m138824a() {
        String str = this.f155422a;
        return (str == null || str.length() == 0) ? this.f155423b.m116048d() : MapsKt.m151216u(this.f155423b.m116048d(), MapsKt.m151196g(TuplesKt.m150704a("adf-resp_time", this.f155422a)));
    }
}
