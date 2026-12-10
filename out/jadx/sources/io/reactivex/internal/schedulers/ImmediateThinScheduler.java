package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public final class ImmediateThinScheduler extends Scheduler {

    /* JADX INFO: renamed from: d */
    public static final Scheduler f174873d = new ImmediateThinScheduler();

    /* JADX INFO: renamed from: f */
    static final Scheduler.Worker f174874f = new ImmediateThinWorker();

    /* JADX INFO: renamed from: g */
    static final Disposable f174875g;

    /* JADX INFO: loaded from: classes9.dex */
    static final class ImmediateThinWorker extends Scheduler.Worker {
        ImmediateThinWorker() {
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: b */
        public Disposable mo149437b(Runnable runnable) {
            runnable.run();
            return ImmediateThinScheduler.f174875g;
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: c */
        public Disposable mo149438c(Runnable runnable, long j3, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return false;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
        }

        @Override // io.reactivex.Scheduler.Worker
        /* JADX INFO: renamed from: e */
        public Disposable mo149439e(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }
    }

    static {
        Disposable disposableM149463b = Disposables.m149463b();
        f174875g = disposableM149463b;
        disposableM149463b.dispose();
    }

    private ImmediateThinScheduler() {
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return f174874f;
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: f */
    public Disposable mo149432f(Runnable runnable) {
        runnable.run();
        return f174875g;
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: g */
    public Disposable mo149433g(Runnable runnable, long j3, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: h */
    public Disposable mo149434h(Runnable runnable, long j3, long j4, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }
}
