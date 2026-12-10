package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.monetization.ads.fullscreen.template.view.ExtendedViewContainer;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ha */
/* JADX INFO: loaded from: classes2.dex */
public final class C21721ha {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153119a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22233pa f153120b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22171oa f153121c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21982la f153122d;

    public /* synthetic */ C21721ha(Context context, C22233pa c22233pa) {
        this(context, c22233pa, new C22171oa(), new C21982la(context));
    }

    public C21721ha(@NotNull Context context, @NotNull C22233pa adtuneWebView, @NotNull C22171oa adtuneViewProvider, @NotNull C21982la adtuneMeasureSpecProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adtuneWebView, "adtuneWebView");
        Intrinsics.m151744j(adtuneViewProvider, "adtuneViewProvider");
        Intrinsics.m151744j(adtuneMeasureSpecProvider, "adtuneMeasureSpecProvider");
        this.f153119a = context;
        this.f153120b = adtuneWebView;
        this.f153121c = adtuneViewProvider;
        this.f153122d = adtuneMeasureSpecProvider;
    }

    @SuppressLint({"InflateParams"})
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ViewGroup m136931a() {
        View viewInflate = LayoutInflater.from(this.f153119a).inflate(C21220R.layout.monetization_ads_internal_adtune_container, (ViewGroup) null);
        Intrinsics.m151742h(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup adTuneContainer = (ViewGroup) viewInflate;
        this.f153121c.getClass();
        Intrinsics.m151744j(adTuneContainer, "adTuneContainer");
        ExtendedViewContainer extendedViewContainer = (ExtendedViewContainer) adTuneContainer.findViewById(C21220R.id.adtune_content_container);
        if (extendedViewContainer != null) {
            extendedViewContainer.setMeasureSpecProvider(this.f153122d);
        }
        this.f153121c.getClass();
        Intrinsics.m151744j(adTuneContainer, "adTuneContainer");
        ViewGroup viewGroup = (ViewGroup) adTuneContainer.findViewById(C21220R.id.adtune_webview_container);
        if (viewGroup != null) {
            viewGroup.addView(this.f153120b);
        }
        return adTuneContainer;
    }
}
