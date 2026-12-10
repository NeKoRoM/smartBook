package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sq */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C22458sq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22577uq> f158429a;

    public C22458sq(@NotNull ArrayList adBreaks) {
        Intrinsics.m151744j(adBreaks, "adBreaks");
        this.f158429a = adBreaks;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C22577uq> m140811a() {
        return this.f158429a;
    }

    /* JADX INFO: renamed from: b */
    public final void m140812b() {
        Iterator<C22577uq> it = this.f158429a.iterator();
        while (it.hasNext()) {
            it.next().m141648a(null);
        }
    }
}
