package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g91 implements eb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final db1 f152726a;

    public /* synthetic */ g91(C22874z4 c22874z4) {
        this(c22874z4, new db1(c22874z4));
    }

    public g91(@NotNull C22874z4 adLoadingPhasesManager, @NotNull db1 phasesParametersExtractor) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(phasesParametersExtractor, "phasesParametersExtractor");
        this.f152726a = phasesParametersExtractor;
    }

    @Override // com.yandex.mobile.ads.impl.eb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashMap mo133832a() {
        return this.f152726a.m135340a(SetsKt.m151246i(EnumC22809y4.f161263j, EnumC22809y4.f161264k, EnumC22809y4.f161265l, EnumC22809y4.f161275v, EnumC22809y4.f161276w));
    }
}
