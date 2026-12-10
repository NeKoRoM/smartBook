package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zt */
/* JADX INFO: loaded from: classes10.dex */
public final class C22907zt {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22858yt> f162019a;

    public C22907zt(@NotNull List<C22858yt> adapters) {
        Intrinsics.m151744j(adapters, "adapters");
        this.f162019a = adapters;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C22858yt> m143620a() {
        return this.f162019a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C22907zt) && Intrinsics.m151739e(this.f162019a, ((C22907zt) obj).f162019a);
    }

    public final int hashCode() {
        return this.f162019a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitMediationData(adapters=" + this.f162019a + ")";
    }
}
