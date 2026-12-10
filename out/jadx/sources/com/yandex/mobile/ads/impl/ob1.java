package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ob1<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f156228a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final gz0 f156229b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final jz0 f156230c;

    @JvmOverloads
    public ob1(@NotNull C21563er nativeAdAssets, @NotNull gz0 nativeAdAdditionalViewProvider, @NotNull jz0 nativeAdAssetViewProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(nativeAdAdditionalViewProvider, "nativeAdAdditionalViewProvider");
        Intrinsics.m151744j(nativeAdAssetViewProvider, "nativeAdAssetViewProvider");
        this.f156228a = nativeAdAssets;
        this.f156229b = nativeAdAdditionalViewProvider;
        this.f156230c = nativeAdAssetViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f156229b.getClass();
        Intrinsics.m151744j(container, "container");
        ImageView imageView = (ImageView) container.findViewById(C21220R.id.icon_placeholder);
        C21685gr c21685grM135894g = this.f156228a.m135894g();
        C21685gr c21685grM135892e = this.f156228a.m135892e();
        if (imageView != null && c21685grM135894g == null && c21685grM135892e == null) {
            this.f156230c.getClass();
            Intrinsics.m151744j(container, "container");
            k92 k92Var = new k92((TextView) container.findViewById(C21220R.id.title));
            imageView.setVisibility(0);
            imageView.setOnClickListener(k92Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
