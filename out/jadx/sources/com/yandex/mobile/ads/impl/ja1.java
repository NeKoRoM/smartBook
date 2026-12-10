package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ja1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static ia1 m137719a(@NotNull ad0 htmlWebViewRenderer) {
        Intrinsics.m151744j(htmlWebViewRenderer, "htmlWebViewRenderer");
        return new ia1(htmlWebViewRenderer, new Handler(Looper.getMainLooper()), new js1(), new RunnableC22110n6());
    }
}
