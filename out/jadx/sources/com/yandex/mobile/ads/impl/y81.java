package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class y81 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final AbstractC22817y7 f161321a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lr0 f161322b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21767i3 f161323c;

    public y81(@NotNull qf2 adSession, @NotNull lr0 mediaEvents, @NotNull C21767i3 adEvents) {
        Intrinsics.m151744j(adSession, "adSession");
        Intrinsics.m151744j(mediaEvents, "mediaEvents");
        Intrinsics.m151744j(adEvents, "adEvents");
        this.f161321a = adSession;
        this.f161322b = mediaEvents;
        this.f161323c = adEvents;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21767i3 m143105a() {
        return this.f161323c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final AbstractC22817y7 m143106b() {
        return this.f161321a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final lr0 m143107c() {
        return this.f161322b;
    }
}
