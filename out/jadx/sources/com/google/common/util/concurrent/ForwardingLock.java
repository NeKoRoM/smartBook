package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
abstract class ForwardingLock implements Lock {
    ForwardingLock() {
    }

    /* JADX INFO: renamed from: a */
    abstract Lock mo82124a();

    @Override // java.util.concurrent.locks.Lock
    public void lock() {
        mo82124a().lock();
    }

    @Override // java.util.concurrent.locks.Lock
    public void lockInterruptibly() throws InterruptedException {
        mo82124a().lockInterruptibly();
    }

    @Override // java.util.concurrent.locks.Lock
    public Condition newCondition() {
        return mo82124a().newCondition();
    }

    @Override // java.util.concurrent.locks.Lock
    public boolean tryLock() {
        return mo82124a().tryLock();
    }

    @Override // java.util.concurrent.locks.Lock
    public boolean tryLock(long j3, TimeUnit timeUnit) {
        return mo82124a().tryLock(j3, timeUnit);
    }

    @Override // java.util.concurrent.locks.Lock
    public void unlock() {
        mo82124a().unlock();
    }
}
