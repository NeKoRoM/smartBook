package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d5 */
/* JADX INFO: loaded from: classes13.dex */
public final class C21452d5 implements l31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i80 f151296a;

    public C21452d5(@NotNull i80 forceImpressionTrackingListener) {
        Intrinsics.m151744j(forceImpressionTrackingListener, "forceImpressionTrackingListener");
        this.f151296a = forceImpressionTrackingListener;
    }

    @Override // com.yandex.mobile.ads.impl.l31
    /* JADX INFO: renamed from: a */
    public final void mo134251a(@NotNull dg0 eventsObservable) {
        Intrinsics.m151744j(eventsObservable, "eventsObservable");
        eventsObservable.m135448a(this.f151296a);
    }
}
