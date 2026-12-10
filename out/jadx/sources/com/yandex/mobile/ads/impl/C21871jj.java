package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jj */
/* JADX INFO: loaded from: classes9.dex */
public final class C21871jj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f154218a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22776xq f154219b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22905zr f154220c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Context f154221d;

    @JvmOverloads
    public C21871jj(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull r20 adPlayer, @NotNull hq1 videoPlayer, @NotNull Context applicationContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adPlayer, "adPlayer");
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        this.f154218a = sdkEnvironmentModule;
        this.f154219b = adPlayer;
        this.f154220c = videoPlayer;
        this.f154221d = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21737hj m137788a(@NotNull ViewGroup adViewGroup, @NotNull List<g42> friendlyOverlays, @NotNull C22458sq instreamAd) {
        Intrinsics.m151744j(adViewGroup, "adViewGroup");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        Intrinsics.m151744j(instreamAd, "instreamAd");
        C22517tq c22517tq = new C22517tq(this.f154221d, this.f154218a, instreamAd, this.f154219b, this.f154220c);
        return new C21737hj(adViewGroup, friendlyOverlays, c22517tq, new WeakReference(adViewGroup), new gh0(c22517tq), null);
    }
}
