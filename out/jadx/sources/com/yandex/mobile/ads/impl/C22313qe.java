package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qe */
/* JADX INFO: loaded from: classes7.dex */
public final class C22313qe {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<tj0> f157268a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final j91 f157269b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n82 f157270c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ak0 f157271d;

    public C22313qe(@NotNull i42<tj0> videoAdInfo, @NotNull j91 adClickHandler, @NotNull n82 videoTracker) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(adClickHandler, "adClickHandler");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        this.f157268a = videoAdInfo;
        this.f157269b = adClickHandler;
        this.f157270c = videoTracker;
        this.f157271d = new ak0(new C21686gs());
    }

    /* JADX INFO: renamed from: a */
    public final void m140040a(@NotNull View view, @Nullable C22061me<?> c22061me) {
        String strM137689a;
        Intrinsics.m151744j(view, "view");
        if (c22061me == null || !c22061me.m138848e() || (strM137689a = this.f157271d.m134008a(this.f157268a.m137220b(), c22061me.m138845b()).m137689a()) == null) {
            return;
        }
        view.setOnClickListener(new ViewOnClickListenerC21337bf(this.f157269b, strM137689a, c22061me.m138845b(), this.f157270c));
    }
}
