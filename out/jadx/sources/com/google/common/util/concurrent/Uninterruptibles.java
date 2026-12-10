package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Uninterruptibles {
    /* JADX INFO: renamed from: a */
    public static Object m82233a(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static Object m82234b(Future future, long j3, TimeUnit timeUnit) {
        Object obj;
        boolean z2 = false;
        try {
            long nanos = timeUnit.toNanos(j3);
            long jNanoTime = System.nanoTime() + nanos;
            while (true) {
                try {
                    obj = future.get(nanos, TimeUnit.NANOSECONDS);
                    break;
                } catch (InterruptedException unused) {
                    z2 = true;
                    nanos = jNanoTime - System.nanoTime();
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            return obj;
        } catch (Throwable th) {
            if (z2) {
                Thread.currentThread().interrupt();
            }
            throw th;
        }
    }
}
