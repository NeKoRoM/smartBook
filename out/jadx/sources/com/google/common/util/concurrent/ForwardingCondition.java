package com.google.common.util.concurrent;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
abstract class ForwardingCondition implements Condition {
    ForwardingCondition() {
    }

    /* JADX INFO: renamed from: a */
    abstract Condition mo82119a();

    @Override // java.util.concurrent.locks.Condition
    public void await() throws InterruptedException {
        mo82119a().await();
    }

    @Override // java.util.concurrent.locks.Condition
    public boolean await(long j3, TimeUnit timeUnit) {
        return mo82119a().await(j3, timeUnit);
    }

    @Override // java.util.concurrent.locks.Condition
    public long awaitNanos(long j3) {
        return mo82119a().awaitNanos(j3);
    }

    @Override // java.util.concurrent.locks.Condition
    public void awaitUninterruptibly() {
        mo82119a().awaitUninterruptibly();
    }

    @Override // java.util.concurrent.locks.Condition
    public boolean awaitUntil(Date date) {
        return mo82119a().awaitUntil(date);
    }

    @Override // java.util.concurrent.locks.Condition
    public void signal() {
        mo82119a().signal();
    }

    @Override // java.util.concurrent.locks.Condition
    public void signalAll() {
        mo82119a().signalAll();
    }
}
