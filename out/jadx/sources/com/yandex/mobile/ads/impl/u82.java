package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class u82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final t82 f159153a;

    public u82(@NotNull t82 videoViewProvider) {
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        this.f159153a = videoViewProvider;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141371a() {
        View view = this.f159153a.getView();
        return (view == null || w92.m142375d(view) || w92.m142372b(view) < 1) ? false : true;
    }
}
