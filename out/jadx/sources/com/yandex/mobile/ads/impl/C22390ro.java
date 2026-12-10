package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ro */
/* JADX INFO: loaded from: classes5.dex */
public final class C22390ro implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f157856a;

    /* JADX INFO: renamed from: b */
    private final int f157857b;

    public C22390ro(@NotNull C21563er nativeAdAssets, int i3) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        this.f157856a = nativeAdAssets;
        this.f157857b = i3;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView adView = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(adView, "adView");
        C22455so c22455so = new C22455so(this.f157856a, this.f157857b, new gz0());
        ImageView imageViewM140791a = c22455so.m140791a(adView);
        ImageView imageViewM140792b = c22455so.m140792b(adView);
        if (imageViewM140791a != null) {
            imageViewM140791a.setId(C21220R.id.favicon);
        }
        if (imageViewM140792b != null) {
            imageViewM140792b.setId(C21220R.id.icon);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
