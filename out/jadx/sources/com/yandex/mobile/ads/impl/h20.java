package com.yandex.mobile.ads.impl;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h20 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Set<String> f153063a = SetsKt.m151241d("sysconst-update");

    /* JADX INFO: renamed from: a */
    public final boolean m136876a(@NotNull String param) {
        Intrinsics.m151744j(param, "param");
        return !this.f153063a.contains(param);
    }
}
