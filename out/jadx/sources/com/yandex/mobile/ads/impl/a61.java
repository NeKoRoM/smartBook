package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class a61 implements v72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u82 f149816a;

    public a61(@NotNull n61 videoViewProvider) {
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        this.f149816a = new u82(videoViewProvider);
    }

    @Override // com.yandex.mobile.ads.impl.v72
    /* JADX INFO: renamed from: a */
    public final boolean mo133851a() {
        return this.f149816a.m141371a();
    }
}
