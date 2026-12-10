package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ij */
/* JADX INFO: loaded from: classes10.dex */
public final class C21800ij {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f153795a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22776xq f153796b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22905zr f153797c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Context f153798d;

    @JvmOverloads
    public C21800ij(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull q20 adPlayer, @NotNull gq1 videoPlayer, @NotNull Context applicationContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adPlayer, "adPlayer");
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        this.f153795a = sdkEnvironmentModule;
        this.f153796b = adPlayer;
        this.f153797c = videoPlayer;
        this.f153798d = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21676gj m137493a(@NotNull ViewGroup adViewGroup, @NotNull List<g42> friendlyOverlays, @NotNull C22458sq instreamAd) {
        Intrinsics.m151744j(adViewGroup, "adViewGroup");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        Intrinsics.m151744j(instreamAd, "instreamAd");
        C22517tq c22517tq = new C22517tq(this.f153798d, this.f153795a, instreamAd, this.f153796b, this.f153797c);
        return new C21676gj(adViewGroup, friendlyOverlays, c22517tq, new WeakReference(adViewGroup), new gh0(c22517tq), null);
    }
}
