package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewGroup;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mb */
/* JADX INFO: loaded from: classes12.dex */
public final class C22050mb<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f155429a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i01 f155430b;

    @JvmOverloads
    public C22050mb(@NotNull C21563er nativeAdAssets, @NotNull i01 nativeAdDividerViewProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(nativeAdDividerViewProvider, "nativeAdDividerViewProvider");
        this.f155429a = nativeAdAssets;
        this.f155430b = nativeAdDividerViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f155430b.getClass();
        Intrinsics.m151744j(container, "container");
        View viewFindViewById = container.findViewById(C21220R.id.age_divider);
        if (viewFindViewById == null || this.f155429a.m135888a() != null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
