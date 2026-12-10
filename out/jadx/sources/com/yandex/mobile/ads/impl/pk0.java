package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class pk0 implements vj1<C21503dv> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ab2<C21503dv> f156777a;

    public pk0(@NotNull ab2<C21503dv> responseParser) {
        Intrinsics.m151744j(responseParser, "responseParser");
        this.f156777a = responseParser;
    }

    @Override // com.yandex.mobile.ads.impl.vj1
    /* JADX INFO: renamed from: a */
    public final C21503dv mo135882a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        return this.f156777a.mo133902a(networkResponse);
    }

    @Override // com.yandex.mobile.ads.impl.vj1
    /* JADX INFO: renamed from: a */
    public final boolean mo135883a() {
        return true;
    }
}
