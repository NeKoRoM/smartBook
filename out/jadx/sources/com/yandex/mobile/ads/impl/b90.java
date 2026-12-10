package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class b90 implements InterfaceC22574up {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21743hn f150253a;

    public b90(@NotNull InterfaceC21743hn closeButtonController) {
        Intrinsics.m151744j(closeButtonController, "closeButtonController");
        this.f150253a = closeButtonController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    @NotNull
    /* JADX INFO: renamed from: a */
    public final RelativeLayout mo134252a(@NotNull o90 contentView, @NotNull C21976l7 adResponse) {
        Intrinsics.m151744j(contentView, "contentView");
        Intrinsics.m151744j(adResponse, "adResponse");
        Context context = contentView.getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        Intrinsics.m151741g(context);
        Intrinsics.m151744j(context, "context");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(0);
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.addView(contentView, new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.addView(this.f150253a.mo137067d(), C21845j7.m137693a(context, contentView));
        return relativeLayout;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: a */
    public final void mo134253a() {
        this.f150253a.mo137063a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: a */
    public final void mo134254a(@NotNull RelativeLayout rootLayout) {
        Intrinsics.m151744j(rootLayout, "rootLayout");
        rootLayout.setBackground(C21774i7.f153490b);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: a */
    public final void mo134255a(boolean z2) {
        this.f150253a.mo137064a(z2);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: b */
    public final void mo134256b() {
        this.f150253a.mo137065b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: c */
    public final void mo134257c() {
        this.f150253a.mo137066c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22574up
    /* JADX INFO: renamed from: d */
    public final void mo134258d() {
        this.f150253a.invalidate();
    }
}
