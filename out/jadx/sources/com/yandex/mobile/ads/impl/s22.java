package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class s22 implements bb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158182a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final b42 f158183b;

    public s22(@NotNull String responseStatus, @Nullable b42 b42Var) {
        Intrinsics.m151744j(responseStatus, "responseStatus");
        this.f158182a = responseStatus;
        this.f158183b = b42Var;
    }

    @Override // com.yandex.mobile.ads.impl.bb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo133901a(long j3) {
        Map<String, Object> mapR = MapsKt.m151213r(TuplesKt.m150704a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3)), TuplesKt.m150704a("status", this.f158182a));
        b42 b42Var = this.f158183b;
        if (b42Var != null) {
            mapR.put("failure_reason", b42Var.m134207a());
        }
        return mapR;
    }
}
