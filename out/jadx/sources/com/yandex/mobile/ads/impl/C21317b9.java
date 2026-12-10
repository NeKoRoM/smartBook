package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b9 */
/* JADX INFO: loaded from: classes7.dex */
public final class C21317b9 implements l31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final h80 f150252a;

    public C21317b9(@NotNull h80 noticeForceClickController) {
        Intrinsics.m151744j(noticeForceClickController, "noticeForceClickController");
        this.f150252a = noticeForceClickController;
    }

    @Override // com.yandex.mobile.ads.impl.l31
    /* JADX INFO: renamed from: a */
    public final void mo134251a(@NotNull dg0 eventsObservable) {
        Intrinsics.m151744j(eventsObservable, "eventsObservable");
        this.f150252a.m136914a(eventsObservable);
    }
}
