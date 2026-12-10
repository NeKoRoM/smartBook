package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableRepeatUntil<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final BooleanSupplier f173869c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class RepeatUntilObserver<T> extends AtomicInteger implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173870b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f173871c;

        /* JADX INFO: renamed from: d */
        final ObservableSource f173872d;

        /* JADX INFO: renamed from: f */
        final BooleanSupplier f173873f;

        RepeatUntilObserver(Observer observer, BooleanSupplier booleanSupplier, SequentialDisposable sequentialDisposable, ObservableSource observableSource) {
            this.f173870b = observer;
            this.f173871c = sequentialDisposable;
            this.f173872d = observableSource;
            this.f173873f = booleanSupplier;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173871c.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150143b() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.f173872d.mo149407b(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            try {
                if (this.f173873f.mo149477a()) {
                    this.f173870b.onComplete();
                } else {
                    m150143b();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173870b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173870b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173870b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo104236a(sequentialDisposable);
        new RepeatUntilObserver(observer, this.f173869c, sequentialDisposable, this.f173099b).m150143b();
    }
}
