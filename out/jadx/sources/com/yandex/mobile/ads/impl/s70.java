package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class s70 implements InterfaceC22574up {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21743hn f158245a;

    public s70(@NotNull InterfaceC21743hn closeButtonController) {
        Intrinsics.m151744j(closeButtonController, "closeButtonController");
        this.f158245a = closeButtonController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    @NotNull
    /* JADX INFO: renamed from: a */
    public final RelativeLayout mo134252a(@NotNull o90 contentView, @NotNull C21976l7 adResponse) {
        Intrinsics.m151744j(contentView, "contentView");
        Intrinsics.m151744j(adResponse, "adResponse");
        Context context = contentView.getContext();
        Intrinsics.m151741g(context);
        Intrinsics.m151744j(context, "context");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(0);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        RelativeLayout.LayoutParams layoutParamsM137691a = C21845j7.m137691a(context, (C21976l7<?>) adResponse);
        int iM142364a = w92.m142364a(context, 64.0f);
        int i3 = layoutParamsM137691a.width + iM142364a;
        Intrinsics.m151744j(context, "context");
        layoutParamsM137691a.width = Math.min(i3, context.getResources().getDisplayMetrics().widthPixels);
        int i4 = layoutParamsM137691a.height + iM142364a;
        Intrinsics.m151744j(context, "context");
        layoutParamsM137691a.height = Math.min(i4, context.getResources().getDisplayMetrics().heightPixels);
        relativeLayout.setLayoutParams(layoutParamsM137691a);
        relativeLayout.addView(contentView, C21845j7.m137691a(context, (C21976l7<?>) adResponse));
        relativeLayout.addView(this.f158245a.mo137067d(), C21845j7.m137693a(context, contentView));
        return relativeLayout;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: a */
    public final void mo134253a() {
        this.f158245a.mo137063a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: a */
    public final void mo134254a(@NotNull RelativeLayout rootLayout) {
        Intrinsics.m151744j(rootLayout, "rootLayout");
        rootLayout.setBackground(C21774i7.f153489a);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: a */
    public final void mo134255a(boolean z2) {
        this.f158245a.mo137064a(z2);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: b */
    public final void mo134256b() {
        this.f158245a.mo137065b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: c */
    public final void mo134257c() {
        this.f158245a.mo137066c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: d */
    public final void mo134258d() {
        this.f158245a.invalidate();
    }
}
