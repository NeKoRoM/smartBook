package com.yandex.mobile.ads.impl;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class tw0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final AtomicBoolean f159012a = new AtomicBoolean(false);

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final void m141246a() {
        if (f159012a.compareAndSet(false, true)) {
            tk0.m141123b("Yandex Mobile Ads 7.6.0 initialized successfully", new Object[0]);
        }
    }
}
