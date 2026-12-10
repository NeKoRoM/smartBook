package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class hq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f153301a;

    public hq0(@NotNull C21563er nativeAdAssets) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        this.f153301a = nativeAdAssets;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Float m137088a() {
        C21951kr c21951krM135896i = this.f153301a.m135896i();
        C21685gr c21685grM135895h = this.f153301a.m135895h();
        if (c21951krM135896i != null) {
            return Float.valueOf(c21951krM135896i.m138305a());
        }
        if (c21685grM135895h == null || c21685grM135895h.m136792d() <= 0 || c21685grM135895h.m136790b() <= 0) {
            return null;
        }
        return Float.valueOf(c21685grM135895h.m136792d() / c21685grM135895h.m136790b());
    }
}
