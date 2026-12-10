package com.yandex.mobile.ads.impl;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class oe0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final AtomicLong f156266a = new AtomicLong();

    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final long m139413a() {
        return f156266a.getAndIncrement();
    }
}
