package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f41 implements j91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22428s8 f152280a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cx1 f152281b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ij1 f152282c;

    public f41(@NotNull C22428s8 adTracker, @NotNull cx1 targetUrlHandler, @NotNull ij1 reporter) {
        Intrinsics.m151744j(adTracker, "adTracker");
        Intrinsics.m151744j(targetUrlHandler, "targetUrlHandler");
        Intrinsics.m151744j(reporter, "reporter");
        this.f152280a = adTracker;
        this.f152281b = targetUrlHandler;
        this.f152282c = reporter;
    }

    @Override // com.yandex.mobile.ads.impl.j91
    /* JADX INFO: renamed from: a */
    public final void mo135475a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        this.f152280a.m140666a(url, this.f152281b, this.f152282c);
    }
}
