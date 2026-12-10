package com.yandex.mobile.ads.impl;

import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bj */
/* JADX INFO: loaded from: classes13.dex */
public final class C21346bj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final AtomicBoolean f150446a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final boolean m134496a() {
        return this.f150446a.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m134497b() {
        this.f150446a.set(true);
    }
}
