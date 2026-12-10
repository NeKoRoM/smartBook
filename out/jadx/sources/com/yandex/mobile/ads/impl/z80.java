package com.yandex.mobile.ads.impl;

import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class z80 {

    /* JADX INFO: renamed from: a */
    private final boolean f161847a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Map<String, String> f161848b;

    public z80(boolean z2, @Nullable Map<String, String> map) {
        this.f161847a = z2;
        this.f161848b = map;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Map<String, String> m143523a() {
        return this.f161848b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m143524b() {
        return this.f161847a;
    }
}
