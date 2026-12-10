package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
final class OverflowAvoidingLockSupport {
    /* JADX INFO: renamed from: a */
    static void m82181a(Object obj, long j3) {
        LockSupport.parkNanos(obj, Math.min(j3, 2147483647999999999L));
    }
}
