package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class wa2 implements va2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ua2 f160467a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final f71 f160468b;

    public wa2(@NotNull ua2 volleyMapper, @NotNull f71 networkResponseDecoder) {
        Intrinsics.m151744j(volleyMapper, "volleyMapper");
        Intrinsics.m151744j(networkResponseDecoder, "networkResponseDecoder");
        this.f160467a = volleyMapper;
        this.f160468b = networkResponseDecoder;
    }

    @Override // com.yandex.mobile.ads.impl.va2
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo141969a(@NotNull d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        this.f160467a.getClass();
        return this.f160468b.mo136108a(ua2.m141382a(networkResponse));
    }
}
