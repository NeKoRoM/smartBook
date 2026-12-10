package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o6 */
/* JADX INFO: loaded from: classes14.dex */
public final class C22164o6 implements eb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final db1 f156184a;

    public /* synthetic */ C22164o6(C22874z4 c22874z4) {
        this(c22874z4, new db1(c22874z4));
    }

    public C22164o6(@NotNull C22874z4 adLoadingPhasesManager, @NotNull db1 phasesParametersExtractor) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(phasesParametersExtractor, "phasesParametersExtractor");
        this.f156184a = phasesParametersExtractor;
    }

    @Override // com.yandex.mobile.ads.impl.eb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashMap mo133832a() {
        return this.f156184a.m135340a(SetsKt.m151241d(EnumC22809y4.f161259f));
    }
}
