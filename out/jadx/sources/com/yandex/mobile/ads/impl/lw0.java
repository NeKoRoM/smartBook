package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class lw0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final lw0 f155242a = new lw0();

    /* JADX INFO: renamed from: b */
    private static boolean f155243b;

    private lw0() {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m138663a() {
        return f155243b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m138664b() {
        f155243b = true;
    }
}
