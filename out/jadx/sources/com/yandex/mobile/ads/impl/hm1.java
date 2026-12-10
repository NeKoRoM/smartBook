package com.yandex.mobile.ads.impl;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class hm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashSet f153264a = new LinkedHashSet();

    /* JADX INFO: renamed from: a */
    public final synchronized void m137060a(@NotNull gm1 route) {
        Intrinsics.m151744j(route, "route");
        this.f153264a.remove(route);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m137061b(@NotNull gm1 failedRoute) {
        Intrinsics.m151744j(failedRoute, "failedRoute");
        this.f153264a.add(failedRoute);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m137062c(@NotNull gm1 route) {
        Intrinsics.m151744j(route, "route");
        return this.f153264a.contains(route);
    }
}
