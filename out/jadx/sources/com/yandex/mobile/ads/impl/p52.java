package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class p52 implements eb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final db1 f156610a;

    public /* synthetic */ p52(C22874z4 c22874z4) {
        this(c22874z4, new db1(c22874z4));
    }

    public p52(@NotNull C22874z4 adLoadingPhasesManager, @NotNull db1 phasesParametersExtractor) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(phasesParametersExtractor, "phasesParametersExtractor");
        this.f156610a = phasesParametersExtractor;
    }

    @Override // com.yandex.mobile.ads.impl.eb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashMap mo133832a() {
        return this.f156610a.m135340a(SetsKt.m151246i(EnumC22809y4.f161272s, EnumC22809y4.f161273t));
    }
}
