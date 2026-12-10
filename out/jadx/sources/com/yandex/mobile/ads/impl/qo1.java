package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class qo1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f157378a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<String> f157379b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f157380c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22296q7 f157381d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final h90 f157382e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final k90 f157383f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final x80 f157384g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final vc0 f157385h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final r90 f157386i;

    /* JADX INFO: renamed from: j */
    private final Context f157387j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final o90 f157388k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final g90 f157389l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final InterfaceC22574up f157390m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final a90 f157391n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final View f157392o;

    /* JADX INFO: renamed from: p */
    @NotNull
    private final C22339qt f157393p;

    public qo1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<String> adResponse, @NotNull String htmlResponse, @NotNull C22296q7 adResultReceiver, @NotNull h90 fullScreenHtmlWebViewListener, @NotNull k90 fullScreenMobileAdsSchemeListener, @NotNull x80 fullScreenCloseButtonListener, @NotNull vc0 htmlWebViewAdapterFactoryProvider, @NotNull r90 fullscreenAdActivityLauncher) throws rb2 {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        Intrinsics.m151744j(adResultReceiver, "adResultReceiver");
        Intrinsics.m151744j(fullScreenHtmlWebViewListener, "fullScreenHtmlWebViewListener");
        Intrinsics.m151744j(fullScreenMobileAdsSchemeListener, "fullScreenMobileAdsSchemeListener");
        Intrinsics.m151744j(fullScreenCloseButtonListener, "fullScreenCloseButtonListener");
        Intrinsics.m151744j(htmlWebViewAdapterFactoryProvider, "htmlWebViewAdapterFactoryProvider");
        Intrinsics.m151744j(fullscreenAdActivityLauncher, "fullscreenAdActivityLauncher");
        this.f157378a = adConfiguration;
        this.f157379b = adResponse;
        this.f157380c = htmlResponse;
        this.f157381d = adResultReceiver;
        this.f157382e = fullScreenHtmlWebViewListener;
        this.f157383f = fullScreenMobileAdsSchemeListener;
        this.f157384g = fullScreenCloseButtonListener;
        this.f157385h = htmlWebViewAdapterFactoryProvider;
        this.f157386i = fullscreenAdActivityLauncher;
        this.f157387j = context.getApplicationContext();
        o90 o90VarM140109b = m140109b();
        this.f157388k = o90VarM140109b;
        this.f157393p = new C22406rt(context, adConfiguration, new rk1().m140385b(adResponse, adConfiguration)).m140493a();
        this.f157389l = m140110c();
        InterfaceC22574up interfaceC22574upM140108a = m140108a();
        this.f157390m = interfaceC22574upM140108a;
        a90 a90Var = new a90(interfaceC22574upM140108a);
        this.f157391n = a90Var;
        fullScreenCloseButtonListener.m142678a(a90Var);
        fullScreenHtmlWebViewListener.m136922a(a90Var);
        this.f157392o = interfaceC22574upM140108a.mo134252a(o90VarM140109b, adResponse);
    }

    /* JADX INFO: renamed from: a */
    private final InterfaceC22574up m140108a() {
        boolean zM138334a = kx0.m138334a(this.f157380c);
        Context context = this.f157387j;
        Intrinsics.m151743i(context, "context");
        Intrinsics.m151744j(context, "context");
        C21907k7 c21907k7 = new C21907k7(context, null, 6, 0);
        FrameLayout frameLayout = new FrameLayout(context);
        Intrinsics.m151744j(context, "context");
        int iM142364a = w92.m142364a(context, 25.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM142364a, iM142364a);
        layoutParams.gravity = 17;
        int iM142364a2 = w92.m142364a(context, 19.5f);
        layoutParams.setMargins(iM142364a2, iM142364a2, iM142364a2, iM142364a2);
        frameLayout.addView(c21907k7, layoutParams);
        c21907k7.setTag(u92.m141378a("close_button"));
        c21907k7.setBorderWidth(1.0f);
        frameLayout.setOnClickListener(new ViewOnClickListenerC21681gn(this.f157384g, this.f157389l, this.f157393p));
        return new C22642vp(new C21805in()).m142104a(frameLayout, this.f157379b, this.f157393p, zM138334a, this.f157379b.m138409O());
    }

    /* JADX INFO: renamed from: b */
    private final o90 m140109b() throws rb2 {
        p90 p90Var = new p90();
        Context context = this.f157387j;
        Intrinsics.m151743i(context, "context");
        return p90Var.m139755a(context, this.f157379b, this.f157378a);
    }

    /* JADX INFO: renamed from: c */
    private final g90 m140110c() {
        boolean zM138334a = kx0.m138334a(this.f157380c);
        this.f157385h.getClass();
        uc0 px0Var = zM138334a ? new px0() : new C21933ki();
        o90 o90Var = this.f157388k;
        h90 h90Var = this.f157382e;
        k90 k90Var = this.f157383f;
        return px0Var.mo138220a(o90Var, h90Var, k90Var, this.f157384g, k90Var);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object m140111a(@NotNull Context context, @Nullable C22296q7 c22296q7) {
        Intrinsics.m151744j(context, "context");
        this.f157381d.m139981a(c22296q7);
        return this.f157386i.m140278a(context, new C22868z0(new C22868z0.a(this.f157379b, this.f157378a, this.f157381d).m143472a(this)));
    }

    /* JADX INFO: renamed from: a */
    public final void m140112a(@NotNull RelativeLayout rootLayout) {
        Intrinsics.m151744j(rootLayout, "rootLayout");
        this.f157390m.mo134254a(rootLayout);
        rootLayout.addView(this.f157392o);
        this.f157390m.mo134257c();
    }

    /* JADX INFO: renamed from: a */
    public final void m140113a(@Nullable InterfaceC22140np interfaceC22140np) {
        this.f157384g.m142679a(interfaceC22140np);
    }

    /* JADX INFO: renamed from: a */
    public final void m140114a(@Nullable InterfaceC22512tp interfaceC22512tp) {
        this.f157382e.m136925a(interfaceC22512tp);
    }

    /* JADX INFO: renamed from: d */
    public final void m140115d() {
        this.f157384g.m142679a((InterfaceC22140np) null);
        this.f157382e.m136925a((InterfaceC22512tp) null);
        this.f157389l.invalidate();
        this.f157390m.mo134258d();
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m140116e() {
        return this.f157379b.m138416e();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final z80 m140117f() {
        return this.f157391n.m133868a();
    }

    /* JADX INFO: renamed from: g */
    public final void m140118g() {
        this.f157390m.mo134256b();
        this.f157388k.m141084e();
    }

    /* JADX INFO: renamed from: h */
    public final void m140119h() {
        this.f157389l.mo137785a(this.f157380c);
    }

    /* JADX INFO: renamed from: i */
    public final void m140120i() {
        this.f157388k.m141085f();
        this.f157390m.mo134253a();
    }
}
