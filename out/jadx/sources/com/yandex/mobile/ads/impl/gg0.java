package com.yandex.mobile.ads.impl;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class gg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hg0 f152781a;

    /* JADX INFO: renamed from: b */
    private boolean f152782b;

    /* JADX INFO: renamed from: c */
    private boolean f152783c;

    public gg0(@NotNull hg0 impressionReporter) {
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        this.f152781a = impressionReporter;
    }

    /* JADX INFO: renamed from: a */
    public final void m136686a() {
        this.f152782b = false;
        this.f152783c = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m136687b() {
        if (this.f152782b) {
            return;
        }
        this.f152782b = true;
        this.f152781a.m136992a(dj1.EnumC21483b.f151574x);
    }

    /* JADX INFO: renamed from: c */
    public final void m136688c() {
        if (this.f152783c) {
            return;
        }
        this.f152783c = true;
        this.f152781a.m136994a(dj1.EnumC21483b.f151575y, MapsKt.m151196g(TuplesKt.m150704a("failure_tracked", Boolean.FALSE)));
    }
}
