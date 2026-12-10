package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fu */
/* JADX INFO: loaded from: classes7.dex */
public final class C21627fu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C21502du> f152539a;

    public C21627fu(@NotNull ArrayList adapters) {
        Intrinsics.m151744j(adapters, "adapters");
        this.f152539a = adapters;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C21502du> m136463a() {
        return this.f152539a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21627fu) && Intrinsics.m151739e(this.f152539a, ((C21627fu) obj).f152539a);
    }

    public final int hashCode() {
        return this.f152539a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdaptersData(adapters=" + this.f152539a + ")";
    }
}
