package com.yandex.mobile.ads.impl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dp */
/* JADX INFO: loaded from: classes11.dex */
public final class C21491dp {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rh1 f151629a;

    public C21491dp() {
        this(TimeUnit.MINUTES);
    }

    public C21491dp(@NotNull rh1 delegate) {
        Intrinsics.m151744j(delegate, "delegate");
        this.f151629a = delegate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21491dp(@NotNull TimeUnit timeUnit) {
        this(new rh1(ix1.f153966h, timeUnit));
        Intrinsics.m151744j(timeUnit, "timeUnit");
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final rh1 m135525a() {
        return this.f151629a;
    }
}
