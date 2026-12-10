package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.Set;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class x60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Set<String> f160783a;

    @JvmOverloads
    public x60(@NotNull C21563er nativeAdAssets, @NotNull C22185og availableAssetsProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(availableAssetsProvider, "availableAssetsProvider");
        availableAssetsProvider.getClass();
        this.f160783a = C22185og.m139429a(nativeAdAssets);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142669a() {
        return this.f160783a.size() == 2 && this.f160783a.contains("feedback") && this.f160783a.contains(C14170v8.h.f104142I0);
    }
}
