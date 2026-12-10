package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class nz1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21826j0 f156061a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i21 f156062b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final pz1 f156063c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private oz1 f156064d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private h21 f156065e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nz1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22154a {
        /* JADX INFO: renamed from: a */
        void mo139296a();

        /* JADX INFO: renamed from: b */
        void mo139297b();
    }

    public /* synthetic */ nz1() {
        this(new C21826j0(), new i21(), new pz1());
    }

    @JvmOverloads
    public nz1(@NotNull C21826j0 activityContextProvider, @NotNull i21 windowAttachListenerFactory, @NotNull pz1 activityLifecycleListenerFactory) {
        Intrinsics.m151744j(activityContextProvider, "activityContextProvider");
        Intrinsics.m151744j(windowAttachListenerFactory, "windowAttachListenerFactory");
        Intrinsics.m151744j(activityLifecycleListenerFactory, "activityLifecycleListenerFactory");
        this.f156061a = activityContextProvider;
        this.f156062b = windowAttachListenerFactory;
        this.f156063c = activityLifecycleListenerFactory;
    }

    /* JADX INFO: renamed from: a */
    public final void m139294a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        oz1 oz1Var = this.f156064d;
        if (oz1Var != null) {
            oz1Var.m139721b(context);
        }
        this.f156064d = null;
        h21 h21Var = this.f156065e;
        if (h21Var != null) {
            h21Var.m136878b();
        }
        this.f156065e = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m139295a(@NotNull View nativeAdView, @NotNull u31 trackingListener) {
        C21759i0 c21759i0;
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        Intrinsics.m151744j(trackingListener, "trackingListener");
        Context context = nativeAdView.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        oz1 oz1Var = this.f156064d;
        if (oz1Var != null) {
            oz1Var.m139721b(context);
        }
        Context activityContext = null;
        this.f156064d = null;
        h21 h21Var = this.f156065e;
        if (h21Var != null) {
            h21Var.m136878b();
        }
        this.f156065e = null;
        C21826j0 c21826j0 = this.f156061a;
        Context context2 = nativeAdView.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        c21826j0.getClass();
        Intrinsics.m151744j(context2, "context");
        int i3 = 0;
        while (context2 instanceof ContextWrapper) {
            int i4 = i3 + 1;
            if (i3 >= 10) {
                break;
            }
            if (context2 instanceof Activity) {
                activityContext = context2;
                break;
            } else {
                context2 = ((ContextWrapper) context2).getBaseContext();
                i3 = i4;
            }
        }
        if (activityContext != null) {
            this.f156063c.getClass();
            Intrinsics.m151744j(activityContext, "activityContext");
            Intrinsics.m151744j(trackingListener, "trackingListener");
            C21759i0 c21759i1 = C21759i0.f153396g;
            if (c21759i1 == null) {
                synchronized (C21759i0.f153395f) {
                    c21759i0 = C21759i0.f153396g;
                    if (c21759i0 == null) {
                        c21759i0 = new C21759i0();
                        C21759i0.f153396g = c21759i0;
                    }
                }
                c21759i1 = c21759i0;
            }
            oz1 oz1Var2 = new oz1(activityContext, trackingListener, c21759i1);
            this.f156064d = oz1Var2;
            oz1Var2.m139720a(activityContext);
        }
        this.f156062b.getClass();
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        Intrinsics.m151744j(trackingListener, "trackingListener");
        h21 h21Var2 = new h21(nativeAdView, trackingListener, new d21());
        this.f156065e = h21Var2;
        h21Var2.m136877a();
    }
}
