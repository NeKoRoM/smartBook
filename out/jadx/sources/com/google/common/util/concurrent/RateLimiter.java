package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class RateLimiter {

    /* JADX INFO: renamed from: a */
    private volatile Object f88544a;

    static abstract class SleepingStopwatch {

        /* JADX INFO: renamed from: com.google.common.util.concurrent.RateLimiter$SleepingStopwatch$1 */
        class C114681 extends SleepingStopwatch {
        }
    }

    /* JADX INFO: renamed from: c */
    private Object m82183c() {
        Object obj = this.f88544a;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.f88544a;
                    if (obj == null) {
                        obj = new Object();
                        this.f88544a = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    abstract double mo82184a();

    /* JADX INFO: renamed from: b */
    public final double m82185b() {
        double dMo82184a;
        synchronized (m82183c()) {
            dMo82184a = mo82184a();
        }
        return dMo82184a;
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(m82185b()));
    }
}
