package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class ObservableRetryPredicate<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Predicate f173926c;

    /* JADX INFO: renamed from: d */
    final long f173927d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173928b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f173929c;

        /* JADX INFO: renamed from: d */
        final ObservableSource f173930d;

        /* JADX INFO: renamed from: f */
        final Predicate f173931f;

        /* JADX INFO: renamed from: g */
        long f173932g;

        RepeatObserver(Observer observer, long j3, Predicate predicate, SequentialDisposable sequentialDisposable, ObservableSource observableSource) {
            this.f173928b = observer;
            this.f173929c = sequentialDisposable;
            this.f173930d = observableSource;
            this.f173931f = predicate;
            this.f173932g = j3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173929c.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150173b() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f173929c.mo149435d()) {
                    this.f173930d.mo149407b(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173928b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            long j3 = this.f173932g;
            if (j3 != Long.MAX_VALUE) {
                this.f173932g = j3 - 1;
            }
            if (j3 == 0) {
                this.f173928b.onError(th);
                return;
            }
            try {
                if (this.f173931f.test(th)) {
                    m150173b();
                } else {
                    this.f173928b.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f173928b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173928b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo104236a(sequentialDisposable);
        new RepeatObserver(observer, this.f173927d, this.f173926c, sequentialDisposable, this.f173099b).m150173b();
    }
}
