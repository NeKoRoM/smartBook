package com.yandex.mobile.ads.impl;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ez0 implements ThreadFactory {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final String f152212b = "YandexAds.UrlTracker";

    /* JADX INFO: renamed from: c */
    @JvmField
    @NotNull
    public static final String f152213c = "YandexAds.BaseController";

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    public static final String f152214d = "YandexAds.AdvertisingId";

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152215a;

    public ez0(@NotNull String threadName) {
        Intrinsics.m151744j(threadName, "threadName");
        this.f152215a = threadName;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NotNull
    public final Thread newThread(@NotNull Runnable runnable) {
        Intrinsics.m151744j(runnable, "runnable");
        return new Thread(runnable, this.f152215a);
    }
}
