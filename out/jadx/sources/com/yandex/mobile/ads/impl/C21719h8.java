package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h8 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21719h8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22301q8 f153098a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f153099b;

    public C21719h8(@NotNull C22301q8 adTagUri, @Nullable String str) {
        Intrinsics.m151744j(adTagUri, "adTagUri");
        this.f153098a = adTagUri;
        this.f153099b = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22301q8 m136912a() {
        return this.f153098a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m136913b() {
        return this.f153099b;
    }
}
