package com.yandex.mobile.ads.impl;

import android.app.Activity;
import com.yandex.mobile.ads.appopenad.AppOpenAd;
import com.yandex.mobile.ads.appopenad.AppOpenAdEventListener;
import com.yandex.mobile.ads.common.AdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ld2 implements AppOpenAd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21811iq f155055a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final fd2 f155056b;

    public ld2(@NotNull InterfaceC21811iq coreAppOpenAd, @NotNull fd2 adInfoConverter) {
        Intrinsics.m151744j(coreAppOpenAd, "coreAppOpenAd");
        Intrinsics.m151744j(adInfoConverter, "adInfoConverter");
        this.f155055a = coreAppOpenAd;
        this.f155056b = adInfoConverter;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof ld2) && Intrinsics.m151739e(((ld2) obj).f155055a, this.f155055a);
    }

    @Override // com.yandex.mobile.ads.appopenad.AppOpenAd
    @NotNull
    public final AdInfo getInfo() {
        fd2 fd2Var = this.f155056b;
        C21684gq info = this.f155055a.getInfo();
        fd2Var.getClass();
        return fd2.m136140a(info);
    }

    public final int hashCode() {
        return this.f155055a.hashCode();
    }

    @Override // com.yandex.mobile.ads.appopenad.AppOpenAd
    public final void setAdEventListener(@Nullable AppOpenAdEventListener appOpenAdEventListener) {
        this.f155055a.mo136143a(new md2(appOpenAdEventListener));
    }

    @Override // com.yandex.mobile.ads.appopenad.AppOpenAd
    public final void show(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f155055a.show(activity);
    }
}
