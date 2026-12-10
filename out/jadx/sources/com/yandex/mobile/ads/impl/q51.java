package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22215ox f157120a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l70 f157121b;

    public /* synthetic */ q51(Context context, C22874z4 c22874z4) {
        this(context, c22874z4, new C22215ox(context, c22874z4), new l70(context, c22874z4));
    }

    @JvmOverloads
    public q51(@NotNull Context context, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C22215ox defaultNativeVideoLoader, @NotNull l70 firstNativeVideoLoader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(defaultNativeVideoLoader, "defaultNativeVideoLoader");
        Intrinsics.m151744j(firstNativeVideoLoader, "firstNativeVideoLoader");
        this.f157120a = defaultNativeVideoLoader;
        this.f157121b = firstNativeVideoLoader;
    }

    /* JADX INFO: renamed from: a */
    public final void m139960a() {
        this.f157120a.m139715a();
        this.f157121b.m138482a();
    }

    /* JADX INFO: renamed from: a */
    public final void m139961a(@NotNull Context context, @NotNull i42<v51> videoAdInfo, @NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(adResponse, "adResponse");
        boolean zM134218a = b50.m134218a(context, a50.f149798c);
        if (Intrinsics.m151739e(x51.FIRST_VIDEO_PRELOADING_STRATEGY.m142663a(), adResponse.m138397C()) && zM134218a) {
            this.f157121b.m138484a(videoAdInfo.m137223e());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139962a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull y62 videoLoadListener, @NotNull C22339qt debugEventsReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(videoLoadListener, "videoLoadListener");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        C21976l7<?> c21976l7M140587b = nativeAdBlock.m140587b();
        if (!c21976l7M140587b.m138408N()) {
            videoLoadListener.mo135691d();
            return;
        }
        boolean zM134218a = b50.m134218a(context, a50.f149798c);
        if (Intrinsics.m151739e(x51.FIRST_VIDEO_PRELOADING_STRATEGY.m142663a(), c21976l7M140587b.m138397C()) && zM134218a) {
            this.f157121b.m138483a(nativeAdBlock, videoLoadListener, debugEventsReporter);
        } else {
            this.f157120a.m139716a(nativeAdBlock, videoLoadListener, debugEventsReporter);
        }
    }
}
