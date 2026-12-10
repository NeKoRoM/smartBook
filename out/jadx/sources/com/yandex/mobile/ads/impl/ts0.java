package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ts0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final js0 f158921a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ay0 f158922b;

    public /* synthetic */ ts0() {
        this(new js0(), new ay0());
    }

    public ts0(@NotNull js0 mediaSubViewBinder, @NotNull ay0 mraidWebViewFactory) {
        Intrinsics.m151744j(mediaSubViewBinder, "mediaSubViewBinder");
        Intrinsics.m151744j(mraidWebViewFactory, "mraidWebViewFactory");
        this.f158921a = mediaSubViewBinder;
        this.f158922b = mraidWebViewFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final hp1 m141170a(@NotNull CustomizableMediaView mediaView, @NotNull fq0 media, @NotNull dg0 impressionEventsObservable, @NotNull t61 nativeWebViewController, @NotNull ws0 mediaViewRenderController) throws rb2 {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(media, "media");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(nativeWebViewController, "nativeWebViewController");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Context context = mediaView.getContext();
        ay0 ay0Var = this.f158922b;
        Intrinsics.m151741g(context);
        ay0Var.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(media, "media");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(nativeWebViewController, "nativeWebViewController");
        vx0 mraidWebView = cy0.f151180c.m135121a(context).m135119b(media);
        if (mraidWebView == null) {
            try {
                mraidWebView = new vx0(context);
            } catch (Throwable unused) {
                throw new rb2();
            }
        }
        mx0 mx0VarM142264j = mraidWebView.m142264j();
        mx0VarM142264j.m139000a(impressionEventsObservable);
        mx0VarM142264j.m139001a((sw0) nativeWebViewController);
        mx0VarM142264j.m138999a((e91) nativeWebViewController);
        this.f158921a.getClass();
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
        Context context2 = mediaView.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        if (!b50.m134218a(context2, a50.f149800e)) {
            mediaView.removeAllViews();
        }
        mediaView.addView(mraidWebView, new FrameLayout.LayoutParams(-1, -1));
        xx0 xx0Var = new xx0(mraidWebView);
        return new hp1(mediaView, xx0Var, mediaViewRenderController, new x82(xx0Var));
    }
}
