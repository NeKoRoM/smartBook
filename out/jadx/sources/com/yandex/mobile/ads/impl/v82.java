package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class v82 implements y52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final t82 f159813a;

    public v82(@NotNull t82 videoViewProvider) {
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        this.f159813a = videoViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.y52
    /* JADX INFO: renamed from: a */
    public final boolean mo141952a() {
        View view = this.f159813a.getView();
        return (view == null || w92.m142375d(view) || !w92.m142370a(view, 50)) ? false : true;
    }
}
