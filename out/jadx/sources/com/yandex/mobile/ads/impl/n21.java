package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class n21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f155777a;

    public n21(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f155777a = adConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m139012a() {
        Map<String, Object> mapG;
        List<String> listM136569m = this.f155777a.m136569m();
        if (listM136569m.isEmpty()) {
            listM136569m = null;
        }
        return (listM136569m == null || (mapG = MapsKt.m151196g(TuplesKt.m150704a("image_sizes", CollectionsKt.m151137o1(listM136569m)))) == null) ? MapsKt.m151206k() : mapG;
    }
}
