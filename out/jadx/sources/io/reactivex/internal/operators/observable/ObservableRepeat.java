package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableRepeat<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f173864c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173865b;

        /* JADX INFO: renamed from: c */
        final SequentialDisposable f173866c;

        /* JADX INFO: renamed from: d */
        final ObservableSource f173867d;

        /* JADX INFO: renamed from: f */
        long f173868f;

        RepeatObserver(Observer observer, long j3, SequentialDisposable sequentialDisposable, ObservableSource observableSource) {
            this.f173865b = observer;
            this.f173866c = sequentialDisposable;
            this.f173867d = observableSource;
            this.f173868f = j3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173866c.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150142b() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f173866c.mo149435d()) {
                    this.f173867d.mo149407b(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            long j3 = this.f173868f;
            if (j3 != Long.MAX_VALUE) {
                this.f173868f = j3 - 1;
            }
            if (j3 != 0) {
                m150142b();
            } else {
                this.f173865b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173865b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173865b.onNext(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.mo104236a(sequentialDisposable);
        long j3 = this.f173864c;
        new RepeatObserver(observer, j3 != Long.MAX_VALUE ? j3 - 1 : Long.MAX_VALUE, sequentialDisposable, this.f173099b).m150142b();
    }
}
