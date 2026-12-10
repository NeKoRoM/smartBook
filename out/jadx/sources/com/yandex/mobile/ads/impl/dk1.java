package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class dk1 implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21639g1 f151585a;

    /* JADX INFO: renamed from: b */
    private final int f151586b;

    public dk1(@NotNull InterfaceC21639g1 adActivityListener, int i3) {
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        this.f151585a = adActivityListener;
        this.f151586b = i3;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView container = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(container, "container");
        if (this.f151586b == 1) {
            this.f151585a.mo136516a(7);
        } else {
            this.f151585a.mo136516a(6);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
