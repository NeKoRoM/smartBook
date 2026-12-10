package com.yandex.mobile.ads.impl;

import android.R;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21710h1 implements InterfaceC21827j1, InterfaceC22140np {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153051a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Window f153052b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final k11 f153053c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC21639g1 f153054d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final w80 f153055e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final x90 f153056f;

    public C21710h1(@NotNull Context context, @NotNull RelativeLayout container, @NotNull Window window, @NotNull k11 nativeAdPrivate, @NotNull C21976l7 adResponse, @NotNull C22157o1 adActivityListener, @NotNull C21305b1 eventController, @NotNull C21645g3 adConfiguration, int i3, @NotNull w80 fullScreenBackButtonController, @NotNull C21442cz divConfigurationProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(window, "window");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(eventController, "eventController");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullScreenBackButtonController, "fullScreenBackButtonController");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        this.f153051a = context;
        this.f153052b = window;
        this.f153053c = nativeAdPrivate;
        this.f153054d = adActivityListener;
        this.f153055e = fullScreenBackButtonController;
        this.f153056f = new ca0(context, adResponse, container, this, eventController, i3, adActivityListener, adConfiguration, divConfigurationProvider).m134751a(context, nativeAdPrivate, this);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: a */
    public final void mo135192a() {
        this.f153054d.mo136517a(2, null);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: b */
    public final void mo135193b() {
        this.f153054d.mo136517a(3, null);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: c */
    public final void mo135194c() {
        this.f153056f.mo134262c();
        this.f153054d.mo136517a(0, null);
        this.f153054d.mo136517a(5, null);
        dl0.m135499d(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: d */
    public final void mo135195d() {
        this.f153056f.invalidate();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: e */
    public final boolean mo135196e() {
        return this.f153055e.m142351a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22140np
    /* JADX INFO: renamed from: f */
    public final void mo135197f() {
        this.f153054d.mo136515a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    /* JADX INFO: renamed from: g */
    public final void mo135198g() {
        this.f153054d.mo136516a(this.f153051a.getResources().getConfiguration().orientation == 1 ? 7 : 6);
        this.f153052b.requestFeature(1);
        this.f153052b.addFlags(1024);
        this.f153052b.addFlags(16777216);
        if (C21915k9.m138103a(28)) {
            this.f153052b.setBackgroundDrawableResource(R.color.transparent);
            this.f153052b.setStatusBarColor(-16777216);
            WindowManager.LayoutParams attributes = this.f153052b.getAttributes();
            Intrinsics.m151743i(attributes, "getAttributes(...)");
            attributes.layoutInDisplayCutoutMode = 1;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21827j1
    public final void onAdClosed() {
        this.f153053c.destroy();
        this.f153054d.mo136517a(4, null);
    }
}
