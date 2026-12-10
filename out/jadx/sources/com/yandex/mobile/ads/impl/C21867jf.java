package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jf */
/* JADX INFO: loaded from: classes12.dex */
public final class C21867jf {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<vi0> f154187a;

    /* JADX WARN: Multi-variable type inference failed */
    public C21867jf(@NotNull List<? extends vi0> assetViewConfigurators) {
        Intrinsics.m151744j(assetViewConfigurators, "assetViewConfigurators");
        this.f154187a = assetViewConfigurators;
    }

    /* JADX INFO: renamed from: a */
    public final void m137758a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        Iterator<vi0> it = this.f154187a.iterator();
        while (it.hasNext()) {
            it.next().mo137234a(uiElements);
        }
    }
}
