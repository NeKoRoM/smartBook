package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k6 */
/* JADX INFO: loaded from: classes.dex */
public final class C21906k6 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final C21840j6 f154414a = new C21840j6("Fullscreen ad was already presented. Fullscreen can be presented just once.");

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final C21840j6 f154415b = new C21840j6("Fullscreen ad was already cleared. Fullscreen can't be shown.");

    @NotNull
    /* JADX INFO: renamed from: a */
    public static C21840j6 m137933a() {
        return f154415b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static C21840j6 m137934b() {
        return f154414a;
    }
}
