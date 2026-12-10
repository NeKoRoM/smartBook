package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ev0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dv0 f152147a;

    public ev0(@NotNull dv0 networksDataProvider) {
        Intrinsics.m151744j(networksDataProvider, "networksDataProvider");
        this.f152147a = networksDataProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m135993a() {
        int i3 = pu0.f156961d;
        return this.f152147a.m135583a(pu0.C22271a.m139900a());
    }
}
