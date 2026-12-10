package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nm */
/* JADX INFO: loaded from: classes4.dex */
public final class C22136nm {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashMap f155954a = new LinkedHashMap();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashMap m139192a() {
        return this.f155954a;
    }

    /* JADX INFO: renamed from: a */
    public final void m139193a(int i3, @NotNull C22077mm clickConnector) {
        Intrinsics.m151744j(clickConnector, "clickConnector");
        this.f155954a.put(Integer.valueOf(i3), clickConnector);
    }
}
