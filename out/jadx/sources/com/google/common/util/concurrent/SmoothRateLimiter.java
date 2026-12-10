package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class SmoothRateLimiter extends RateLimiter {

    /* JADX INFO: renamed from: b */
    double f88590b;

    /* JADX INFO: loaded from: classes6.dex */
    static final class SmoothBursty extends SmoothRateLimiter {
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class SmoothWarmingUp extends SmoothRateLimiter {
    }

    @Override // com.google.common.util.concurrent.RateLimiter
    /* JADX INFO: renamed from: a */
    final double mo82184a() {
        return TimeUnit.SECONDS.toMicros(1L) / this.f88590b;
    }
}
