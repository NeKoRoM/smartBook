package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewTreeObserver;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ph */
/* JADX INFO: loaded from: classes8.dex */
public final class C22247ph {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21932kh f156727a;

    public /* synthetic */ C22247ph(C21645g3 c21645g3) {
        this(c21645g3, new C21932kh(c21645g3));
    }

    public C22247ph(@NotNull C21645g3 adConfiguration, @NotNull C21932kh designProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(designProvider, "designProvider");
        this.f156727a = designProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22186oh m139802a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull k11 nativeAdPrivate, @NotNull zk0 container, @NotNull v21 nativeAdEventListener, @NotNull ViewTreeObserver.OnPreDrawListener preDrawListener, @NotNull s62 videoEventController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(preDrawListener, "preDrawListener");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        C21869jh c21869jhM138217a = this.f156727a.m138217a(context, nativeAdPrivate);
        return new C22186oh(new C22130nh(context, container, CollectionsKt.m151046r(c21869jhM138217a != null ? c21869jhM138217a.m137780a(context, adResponse, nativeAdPrivate, nativeAdEventListener, videoEventController) : null), preDrawListener));
    }
}
