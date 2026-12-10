package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24437s4 {

    /* JADX INFO: renamed from: a */
    public final SystemTimeProvider f165669a;

    public C24437s4() {
        this(new SystemTimeProvider());
    }

    public C24437s4(SystemTimeProvider systemTimeProvider) {
        this.f165669a = systemTimeProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m145794a() {
        this.f165669a.elapsedRealtime();
    }
}
