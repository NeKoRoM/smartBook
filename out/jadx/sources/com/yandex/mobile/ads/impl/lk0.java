package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class lk0 implements yj1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final oa2 f155166a;

    public lk0(@NotNull oa2 requestConfig) {
        Intrinsics.m151744j(requestConfig, "requestConfig");
        this.f155166a = requestConfig;
    }

    @Override // com.yandex.mobile.ads.impl.yj1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo138614a() {
        return MapsKt.m151210o(TuplesKt.m150704a("ad_type", EnumC21747hq.f153296i.m137087a()), TuplesKt.m150704a("page_id", this.f155166a.mo136146a()), TuplesKt.m150704a("category_id", this.f155166a.mo136147b()));
    }
}
