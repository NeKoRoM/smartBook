package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableTimer extends Observable<Long> {

    /* JADX INFO: renamed from: b */
    final Scheduler f174211b;

    /* JADX INFO: renamed from: c */
    final long f174212c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174213d;

    /* JADX INFO: loaded from: classes2.dex */
    static final class TimerObserver extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f174214b;

        TimerObserver(Observer observer) {
            this.f174214b = observer;
        }

        /* JADX INFO: renamed from: a */
        public void m150213a(Disposable disposable) {
            DisposableHelper.m149493j(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (mo149435d()) {
                return;
            }
            this.f174214b.onNext(0L);
            lazySet(EmptyDisposable.INSTANCE);
            this.f174214b.onComplete();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        TimerObserver timerObserver = new TimerObserver(observer);
        observer.mo104236a(timerObserver);
        timerObserver.m150213a(this.f174211b.mo149433g(timerObserver, this.f174212c, this.f174213d));
    }
}
