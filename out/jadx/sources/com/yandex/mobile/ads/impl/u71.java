package com.yandex.mobile.ads.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class u71 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final kg0 f159136a;

    public /* synthetic */ u71() {
        this(new kg0());
    }

    public u71(@NotNull kg0 impressionTrackingReportTypesProvider) {
        Intrinsics.m151744j(impressionTrackingReportTypesProvider, "impressionTrackingReportTypesProvider");
        this.f159136a = impressionTrackingReportTypesProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final t71 m141367a(@NotNull hg0 impressionReporter, @NotNull EnumC22231p8 adStructureType) {
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        int iOrdinal = adStructureType.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1 && iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.f159136a.getClass();
            return new lz1(impressionReporter, kg0.m138201a(adStructureType));
        }
        kg0 kg0Var = this.f159136a;
        EnumC22231p8 enumC22231p8 = EnumC22231p8.f156624d;
        kg0Var.getClass();
        jg0 jg0VarM138201a = kg0.m138201a(enumC22231p8);
        kg0 kg0Var2 = this.f159136a;
        EnumC22231p8 enumC22231p9 = EnumC22231p8.f156623c;
        kg0Var2.getClass();
        return new ds1(new lz1(impressionReporter, jg0VarM138201a), new lz1(impressionReporter, kg0.m138201a(enumC22231p9)));
    }
}
