package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class v31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f159711a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tk1 f159712b;

    public v31(@NotNull C21563er adAssets, @NotNull tk1 responseNativeType) {
        Intrinsics.m151744j(adAssets, "adAssets");
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        this.f159711a = adAssets;
        this.f159712b = responseNativeType;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m141869a(@NotNull C21685gr image) {
        Intrinsics.m151744j(image, "image");
        return Intrinsics.m151739e("large", image.m136791c()) || Intrinsics.m151739e("wide", image.m136791c());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141870a() {
        return (m141871b() || this.f159711a.m135892e() == null || !(m141873d() || this.f159711a.m135895h() == null || m141869a(this.f159711a.m135895h()))) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m141871b() {
        return this.f159711a.m135894g() != null && (tk1.f158827d == this.f159712b || !m141874e());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m141872c() {
        return (m141873d() || this.f159711a.m135895h() == null || !m141869a(this.f159711a.m135895h())) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m141873d() {
        return this.f159711a.m135896i() != null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m141874e() {
        return (m141873d() || this.f159711a.m135895h() == null || m141869a(this.f159711a.m135895h()) || tk1.f158827d == this.f159712b) ? false : true;
    }
}
