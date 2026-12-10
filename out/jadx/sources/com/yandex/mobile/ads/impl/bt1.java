package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class bt1<V extends ViewGroup> implements InterfaceC21823iy<V>, InterfaceC21382c1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C21586f6 f150636a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21305b1 f150637b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final xz0 f150638c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rs1 f150639d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C22661vx f150640e;

    public bt1(@Nullable C21586f6 c21586f6, @NotNull C21305b1 adActivityEventController, @NotNull xz0 nativeAdControlViewProvider, @NotNull rs1 skipAppearanceController) {
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(nativeAdControlViewProvider, "nativeAdControlViewProvider");
        Intrinsics.m151744j(skipAppearanceController, "skipAppearanceController");
        this.f150636a = c21586f6;
        this.f150637b = adActivityEventController;
        this.f150638c = nativeAdControlViewProvider;
        this.f150639d = skipAppearanceController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
    /* JADX INFO: renamed from: a */
    public final void mo134620a() {
        C22661vx c22661vx = this.f150640e;
        if (c22661vx != null) {
            c22661vx.m142262d();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        C21653g6 c21653g6M136101b;
        Intrinsics.m151744j(container, "container");
        View viewMo142922b = this.f150638c.mo142922b(container);
        if (viewMo142922b != null) {
            this.f150637b.m134149a(this);
            rs1 rs1Var = this.f150639d;
            C21586f6 c21586f6 = this.f150636a;
            Long lValueOf = (c21586f6 == null || (c21653g6M136101b = c21586f6.m136101b()) == null) ? null : Long.valueOf(c21653g6M136101b.m136607a());
            C22661vx c22661vx = new C22661vx(viewMo142922b, rs1Var, lValueOf != null ? lValueOf.longValue() : 0L, ra1.m140282a());
            this.f150640e = c22661vx;
            c22661vx.m142260b();
            if (viewMo142922b.getTag() == null) {
                viewMo142922b.setTag("skip_button");
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
    /* JADX INFO: renamed from: b */
    public final void mo134621b() {
        C22661vx c22661vx = this.f150640e;
        if (c22661vx != null) {
            c22661vx.m142261c();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f150637b.m134151b(this);
        C22661vx c22661vx = this.f150640e;
        if (c22661vx != null) {
            c22661vx.m142259a();
        }
    }
}
