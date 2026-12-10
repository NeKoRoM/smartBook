package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableRetryBiPredicate<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final BiPredicate f173920c;

    /* JADX INFO: loaded from: classes7.dex */
    static final class RetryBiObserver<T> extends AtomicInteger implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173921b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f173922c;

        /* JADX INFO: renamed from: d */
        final ObservableSource f173923d;

        /* JADX INFO: renamed from: f */
        final BiPredicate f173924f;

        /* JADX INFO: renamed from: g */
        int f173925g;

        RetryBiObserver(Observer observer, BiPredicate biPredicate, SequentialDisposable sequentialDisposable, ObservableSource observableSource) {
            this.f173921b = observer;
            this.f173922c = sequentialDisposable;
            this.f173923d = observableSource;
            this.f173924f = biPredicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173922c.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150172b() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f173922c.mo149435d()) {
                    this.f173923d.mo149407b(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173921b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            try {
                BiPredicate biPredicate = this.f173924f;
                int i3 = this.f173925g + 1;
                this.f173925g = i3;
                if (biPredicate.mo149476a(Integer.valueOf(i3), th)) {
                    m150172b();
                } else {
                    this.f173921b.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f173921b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173921b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo104236a(sequentialDisposable);
        new RetryBiObserver(observer, this.f173920c, sequentialDisposable, this.f173099b).m150172b();
    }
}
