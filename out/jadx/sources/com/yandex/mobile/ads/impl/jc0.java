package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class jc0 implements InterfaceC21902k4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<String> f154153a;

    public jc0(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f154153a = adResponse;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21902k4
    @Nullable
    /* JADX INFO: renamed from: a */
    public final String mo137730a() {
        return this.f154153a.m138415d();
    }
}
