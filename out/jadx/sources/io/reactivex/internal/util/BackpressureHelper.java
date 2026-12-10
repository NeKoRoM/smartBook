package io.reactivex.internal.util;

import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes9.dex */
public final class BackpressureHelper {
    /* JADX INFO: renamed from: a */
    public static long m150438a(AtomicLong atomicLong, long j3) {
        long j4;
        do {
            j4 = atomicLong.get();
            if (j4 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j4, m150440c(j4, j3)));
        return j4;
    }

    /* JADX INFO: renamed from: b */
    public static long m150439b(AtomicLong atomicLong, long j3) {
        long j4;
        do {
            j4 = atomicLong.get();
            if (j4 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j4 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j4, m150440c(j4, j3)));
        return j4;
    }

    /* JADX INFO: renamed from: c */
    public static long m150440c(long j3, long j4) {
        long j5 = j3 + j4;
        if (j5 < 0) {
            return Long.MAX_VALUE;
        }
        return j5;
    }

    /* JADX INFO: renamed from: d */
    public static long m150441d(long j3, long j4) {
        long j5 = j3 * j4;
        if (((j3 | j4) >>> 31) == 0 || j5 / j3 == j4) {
            return j5;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public static long m150442e(AtomicLong atomicLong, long j3) {
        long j4;
        long j5;
        do {
            j4 = atomicLong.get();
            if (j4 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j5 = j4 - j3;
            if (j5 < 0) {
                RxJavaPlugins.m150538s(new IllegalStateException("More produced than requested: " + j5));
                j5 = 0L;
            }
        } while (!atomicLong.compareAndSet(j4, j5));
        return j5;
    }

    /* JADX INFO: renamed from: f */
    public static long m150443f(AtomicLong atomicLong, long j3) {
        long j4;
        long j5;
        do {
            j4 = atomicLong.get();
            if (j4 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j4 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j5 = j4 - j3;
            if (j5 < 0) {
                RxJavaPlugins.m150538s(new IllegalStateException("More produced than requested: " + j5));
                j5 = 0L;
            }
        } while (!atomicLong.compareAndSet(j4, j5));
        return j5;
    }
}
