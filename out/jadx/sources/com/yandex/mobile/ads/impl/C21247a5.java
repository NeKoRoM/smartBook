package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21247a5 implements eb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final db1 f149797a;

    public /* synthetic */ C21247a5(C22874z4 c22874z4) {
        this(c22874z4, new db1(c22874z4));
    }

    public C21247a5(@NotNull C22874z4 adLoadingPhasesManager, @NotNull db1 phasesParametersExtractor) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(phasesParametersExtractor, "phasesParametersExtractor");
        this.f149797a = phasesParametersExtractor;
    }

    @Override // com.yandex.mobile.ads.impl.eb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashMap mo133832a() {
        return this.f149797a.m135340a(SetsKt.m151246i(EnumC22809y4.f161256c, EnumC22809y4.f161257d, EnumC22809y4.f161258e, EnumC22809y4.f161260g, EnumC22809y4.f161261h, EnumC22809y4.f161262i, EnumC22809y4.f161263j, EnumC22809y4.f161264k, EnumC22809y4.f161265l, EnumC22809y4.f161266m, EnumC22809y4.f161267n, EnumC22809y4.f161268o, EnumC22809y4.f161269p, EnumC22809y4.f161270q, EnumC22809y4.f161271r, EnumC22809y4.f161274u));
    }
}
