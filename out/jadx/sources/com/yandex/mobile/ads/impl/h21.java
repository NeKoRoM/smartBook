package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h21 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: e */
    static final /* synthetic */ KProperty<Object>[] f153064e = {C22170o9.m139387a(h21.class, "viewReference", "getViewReference()Landroid/view/View;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nz1.InterfaceC22154a f153065a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final d21 f153066b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private c21 f153067c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vh1 f153068d;

    public h21(@NotNull View view, @NotNull u31 trackingListener, @NotNull d21 globalLayoutListenerFactory) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(trackingListener, "trackingListener");
        Intrinsics.m151744j(globalLayoutListenerFactory, "globalLayoutListenerFactory");
        this.f153065a = trackingListener;
        this.f153066b = globalLayoutListenerFactory;
        this.f153068d = wh1.m142438a(view);
    }

    /* JADX INFO: renamed from: a */
    public final void m136877a() {
        vh1 vh1Var = this.f153068d;
        KProperty<?>[] kPropertyArr = f153064e;
        View view = (View) vh1Var.getValue(this, kPropertyArr[0]);
        if (view != null) {
            view.addOnAttachStateChangeListener(this);
        }
        View nativeAdView = (View) this.f153068d.getValue(this, kPropertyArr[0]);
        if (nativeAdView != null && nativeAdView.isAttachedToWindow()) {
            d21 d21Var = this.f153066b;
            nz1.InterfaceC22154a trackingListener = this.f153065a;
            d21Var.getClass();
            Intrinsics.m151744j(nativeAdView, "nativeAdView");
            Intrinsics.m151744j(trackingListener, "trackingListener");
            c21 c21Var = new c21(nativeAdView, trackingListener);
            this.f153067c = c21Var;
            c21Var.m134689a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m136878b() {
        c21 c21Var = this.f153067c;
        if (c21Var != null) {
            c21Var.m134690b();
        }
        this.f153067c = null;
        View view = (View) this.f153068d.getValue(this, f153064e[0]);
        if (view != null) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        this.f153065a.mo139296a();
        View nativeAdView = (View) this.f153068d.getValue(this, f153064e[0]);
        if (nativeAdView != null && nativeAdView.isAttachedToWindow()) {
            d21 d21Var = this.f153066b;
            nz1.InterfaceC22154a trackingListener = this.f153065a;
            d21Var.getClass();
            Intrinsics.m151744j(nativeAdView, "nativeAdView");
            Intrinsics.m151744j(trackingListener, "trackingListener");
            c21 c21Var = new c21(nativeAdView, trackingListener);
            this.f153067c = c21Var;
            c21Var.m134689a();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        c21 c21Var = this.f153067c;
        if (c21Var != null) {
            c21Var.m134690b();
        }
        this.f153067c = null;
        this.f153065a.mo139297b();
    }
}
