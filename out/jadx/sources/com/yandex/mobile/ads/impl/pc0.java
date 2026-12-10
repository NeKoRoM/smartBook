package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class pc0 implements ab2<String> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final va2 f156668a;

    public /* synthetic */ pc0() {
        this(c71.m134734a());
    }

    @JvmOverloads
    public pc0(@NotNull va2 volleyNetworkResponseDecoder) {
        Intrinsics.m151744j(volleyNetworkResponseDecoder, "volleyNetworkResponseDecoder");
        this.f156668a = volleyNetworkResponseDecoder;
    }

    @Override // com.yandex.mobile.ads.impl.ab2
    /* JADX INFO: renamed from: a */
    public final String mo133902a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        return this.f156668a.mo141969a(networkResponse);
    }
}
