package com.yandex.mobile.ads.impl;

import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mw */
/* JADX INFO: loaded from: classes14.dex */
public final class C22093mw {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final TimeUnit f155725a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Lazy f155726b;

    public C22093mw(@NotNull TimeUnit timeUnit) {
        Intrinsics.m151744j(timeUnit, "timeUnit");
        this.f155725a = timeUnit;
        this.f155726b = LazyKt.m150666b(new C22025lw(this));
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ long m138994a(C22093mw c22093mw) {
        c22093mw.getClass();
        return 1L;
    }

    /* JADX INFO: renamed from: a */
    public final long m138996a() {
        return ((Number) this.f155726b.getValue()).longValue();
    }
}
