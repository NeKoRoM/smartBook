package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class m50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final w50 f155386a;

    public /* synthetic */ m50(C21645g3 c21645g3) {
        this(c21645g3, new w50(c21645g3));
    }

    public m50(@NotNull C21645g3 adConfiguration, @NotNull w50 designProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(designProvider, "designProvider");
        this.f155386a = designProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22186oh m138805a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull ht1 nativeAdPrivate, @NotNull List preloadedDivKitDesigns, @NotNull ViewGroup container, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull ViewTreeObserver.OnPreDrawListener preDrawListener, @NotNull s62 videoEventController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(preloadedDivKitDesigns, "preloadedDivKitDesigns");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(preDrawListener, "preDrawListener");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        v50 v50VarM142296a = this.f155386a.m142296a(context, preloadedDivKitDesigns);
        return new C22186oh(new C22130nh(context, container, CollectionsKt.m151046r(v50VarM142296a != null ? v50VarM142296a.m141911a(context, adResponse, nativeAdPrivate, nativeAdEventListener, videoEventController) : null), preDrawListener));
    }
}
