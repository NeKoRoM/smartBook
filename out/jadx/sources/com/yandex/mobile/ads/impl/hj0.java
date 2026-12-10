package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class hj0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bf0 f153232a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f153233b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21543ef f153234c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rf0 f153235d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21686gs f153236e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final tf0 f153237f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hj0$a */
    public interface InterfaceC21738a {
        /* JADX INFO: renamed from: h */
        void mo137039h(@NotNull i42<tj0> i42Var);
    }

    public hj0(@NotNull bf0 imageLoadManager, @NotNull C22874z4 adLoadingPhasesManager) {
        Intrinsics.m151744j(imageLoadManager, "imageLoadManager");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        this.f153232a = imageLoadManager;
        this.f153233b = adLoadingPhasesManager;
        this.f153234c = new C21543ef();
        this.f153235d = new rf0();
        this.f153236e = new C21686gs();
        this.f153237f = new tf0();
    }

    /* JADX INFO: renamed from: a */
    public final void m137038a(@NotNull i42 videoAdInfo, @NotNull hf0 imageProvider, @NotNull sj0 loadListener) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(loadListener, "loadListener");
        C21686gs c21686gs = this.f153236e;
        C21625fs c21625fsM137220b = videoAdInfo.m137220b();
        c21686gs.getClass();
        List<? extends C22061me<?>> listM136795a = C21686gs.m136795a(c21625fsM137220b);
        Set<mf0> setM141073a = this.f153237f.m141073a(listM136795a, null);
        C22874z4 c22874z4 = this.f153233b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161267n;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this.f153232a.m134401a(setM141073a, new ij0(this, listM136795a, imageProvider, loadListener, videoAdInfo));
    }
}
