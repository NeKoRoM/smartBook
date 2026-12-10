package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import android.widget.TextView;
import com.monetization.ads.fullscreen.template.view.CallToActionView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nl */
/* JADX INFO: loaded from: classes3.dex */
public final class C22135nl<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k11 f155943a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jz0 f155944b;

    @JvmOverloads
    public C22135nl(@NotNull k11 nativeAd, @NotNull jz0 nativeAdAssetViewProvider) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(nativeAdAssetViewProvider, "nativeAdAssetViewProvider");
        this.f155943a = nativeAd;
        this.f155944b = nativeAdAssetViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f155944b.getClass();
        Intrinsics.m151744j(container, "container");
        TextView textView = (TextView) container.findViewById(C21220R.id.call_to_action);
        tk1 adType = this.f155943a.getAdType();
        if (!(textView instanceof CallToActionView) || adType == tk1.f158827d) {
            return;
        }
        ((CallToActionView) textView).m116349a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
