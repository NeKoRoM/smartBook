package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class Striped<L> {

    private static class CompactStriped<L> extends PowerOfTwoStriped<L> {
    }

    @VisibleForTesting
    static class LargeLazyStriped<L> extends PowerOfTwoStriped<L> {
    }

    private static class PaddedLock extends ReentrantLock {
    }

    private static class PaddedSemaphore extends Semaphore {
    }

    private static abstract class PowerOfTwoStriped<L> extends Striped<L> {
    }

    @VisibleForTesting
    static class SmallLazyStriped<L> extends PowerOfTwoStriped<L> {

        private static final class ArrayReference<L> extends WeakReference<L> {
        }
    }

    private static final class WeakSafeCondition extends ForwardingCondition {

        /* JADX INFO: renamed from: a */
        private final Condition f88591a;

        /* JADX INFO: renamed from: b */
        private final WeakSafeReadWriteLock f88592b;

        WeakSafeCondition(Condition condition, WeakSafeReadWriteLock weakSafeReadWriteLock) {
            this.f88591a = condition;
            this.f88592b = weakSafeReadWriteLock;
        }

        @Override // com.google.common.util.concurrent.ForwardingCondition
        /* JADX INFO: renamed from: a */
        Condition mo82119a() {
            return this.f88591a;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class WeakSafeLock extends ForwardingLock {

        /* JADX INFO: renamed from: b */
        private final Lock f88593b;

        /* JADX INFO: renamed from: c */
        private final WeakSafeReadWriteLock f88594c;

        WeakSafeLock(Lock lock, WeakSafeReadWriteLock weakSafeReadWriteLock) {
            this.f88593b = lock;
            this.f88594c = weakSafeReadWriteLock;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock
        /* JADX INFO: renamed from: a */
        Lock mo82124a() {
            return this.f88593b;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock, java.util.concurrent.locks.Lock
        public Condition newCondition() {
            return new WeakSafeCondition(this.f88593b.newCondition(), this.f88594c);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class WeakSafeReadWriteLock implements ReadWriteLock {

        /* JADX INFO: renamed from: b */
        private final ReadWriteLock f88595b;

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return new WeakSafeLock(this.f88595b.readLock(), this);
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return new WeakSafeLock(this.f88595b.writeLock(), this);
        }
    }
}
