package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bu */
/* JADX INFO: loaded from: classes.dex */
public final class C21371bu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22654vt> f150642a;

    public C21371bu(@NotNull ArrayList adUnits) {
        Intrinsics.m151744j(adUnits, "adUnits");
        this.f150642a = adUnits;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C22654vt> m134622a() {
        return this.f150642a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21371bu) && Intrinsics.m151739e(this.f150642a, ((C21371bu) obj).f150642a);
    }

    public final int hashCode() {
        return this.f150642a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitsData(adUnits=" + this.f150642a + ")";
    }
}
