package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class dt1 extends nz0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(@NotNull List<? extends C22061me<?>> assets, @NotNull q21 configuration) {
        super(assets, configuration);
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(configuration, "configuration");
    }

    @Override // com.yandex.mobile.ads.impl.nz0
    /* JADX INFO: renamed from: a */
    public final boolean mo135563a(@NotNull u21.InterfaceC22538a validator, @NotNull List<? extends C22061me<?>> assets) {
        Intrinsics.m151744j(validator, "validator");
        Intrinsics.m151744j(assets, "assets");
        m139290b().m139940c();
        return validator.isValid(assets);
    }
}
