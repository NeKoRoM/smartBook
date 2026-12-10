package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class Monitor {

    /* JADX INFO: renamed from: a */
    private final ReentrantLock f88522a;

    /* JADX INFO: renamed from: b */
    private Guard f88523b;

    /* JADX INFO: loaded from: classes13.dex */
    public static abstract class Guard {

        /* JADX INFO: renamed from: a */
        final Condition f88524a;

        /* JADX INFO: renamed from: b */
        Guard f88525b;

        /* JADX INFO: renamed from: a */
        public abstract boolean mo82002a();
    }

    /* JADX INFO: renamed from: c */
    private boolean m82157c(Guard guard) {
        try {
            return guard.mo82002a();
        } catch (Throwable th) {
            m82158e();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m82158e() {
        for (Guard guard = this.f88523b; guard != null; guard = guard.f88525b) {
            guard.f88524a.signalAll();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m82159f() {
        for (Guard guard = this.f88523b; guard != null; guard = guard.f88525b) {
            if (m82157c(guard)) {
                guard.f88524a.signal();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m82160a() {
        this.f88522a.lock();
    }

    /* JADX INFO: renamed from: b */
    public boolean m82161b() {
        return this.f88522a.isHeldByCurrentThread();
    }

    /* JADX INFO: renamed from: d */
    public void m82162d() {
        ReentrantLock reentrantLock = this.f88522a;
        try {
            if (reentrantLock.getHoldCount() == 1) {
                m82159f();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
