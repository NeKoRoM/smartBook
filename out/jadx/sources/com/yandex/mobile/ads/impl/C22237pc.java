package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pc */
/* JADX INFO: loaded from: classes8.dex */
public final class C22237pc {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f156666a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156667b;

    public C22237pc(@NotNull EnumC22309qc appAdAnalyticsReportType, @NotNull JSONObject payloadJson) {
        Intrinsics.m151744j(appAdAnalyticsReportType, "appAdAnalyticsReportType");
        Intrinsics.m151744j(payloadJson, "payloadJson");
        this.f156666a = appAdAnalyticsReportType.m140029a();
        String string = payloadJson.toString();
        Intrinsics.m151743i(string, "toString(...)");
        this.f156667b = string;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139770a() {
        return this.f156666a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m139771b() {
        return this.f156667b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22237pc)) {
            return false;
        }
        C22237pc c22237pc = (C22237pc) obj;
        return Intrinsics.m151739e(c22237pc.f156666a, this.f156666a) && Intrinsics.m151739e(c22237pc.f156667b, this.f156667b);
    }

    public final int hashCode() {
        return this.f156667b.hashCode() + (this.f156666a.hashCode() * 31);
    }
}
