package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableSampleWithObservable<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f173954c;

    /* JADX INFO: renamed from: d */
    final boolean f173955d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class SampleMainEmitLast<T> extends SampleMainObserver<T> {

        /* JADX INFO: renamed from: g */
        final AtomicInteger f173956g;

        /* JADX INFO: renamed from: h */
        volatile boolean f173957h;

        SampleMainEmitLast(Observer observer, ObservableSource observableSource) {
            super(observer, observableSource);
            this.f173956g = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* JADX INFO: renamed from: c */
        void mo150181c() {
            this.f173957h = true;
            if (this.f173956g.getAndIncrement() == 0) {
                m150184e();
                this.f173958b.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* JADX INFO: renamed from: g */
        void mo150182g() {
            if (this.f173956g.getAndIncrement() == 0) {
                do {
                    boolean z2 = this.f173957h;
                    m150184e();
                    if (z2) {
                        this.f173958b.onComplete();
                        return;
                    }
                } while (this.f173956g.decrementAndGet() != 0);
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class SampleMainNoLast<T> extends SampleMainObserver<T> {
        SampleMainNoLast(Observer observer, ObservableSource observableSource) {
            super(observer, observableSource);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* JADX INFO: renamed from: c */
        void mo150181c() {
            this.f173958b.onComplete();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleWithObservable.SampleMainObserver
        /* JADX INFO: renamed from: g */
        void mo150182g() {
            m150184e();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static abstract class SampleMainObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173958b;

        /* JADX INFO: renamed from: c */
        final ObservableSource f173959c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f173960d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        Disposable f173961f;

        SampleMainObserver(Observer observer, ObservableSource observableSource) {
            this.f173958b = observer;
            this.f173959c = observableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173961f, disposable)) {
                this.f173961f = disposable;
                this.f173958b.mo104236a(this);
                if (this.f173960d.get() == null) {
                    this.f173959c.mo149407b(new SamplerObserver(this));
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m150183b() {
            this.f173961f.dispose();
            mo150181c();
        }

        /* JADX INFO: renamed from: c */
        abstract void mo150181c();

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173960d.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f173960d);
            this.f173961f.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150184e() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f173958b.onNext(andSet);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m150185f(Throwable th) {
            this.f173961f.dispose();
            this.f173958b.onError(th);
        }

        /* JADX INFO: renamed from: g */
        abstract void mo150182g();

        /* JADX INFO: renamed from: i */
        boolean m150186i(Disposable disposable) {
            return DisposableHelper.m149492i(this.f173960d, disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.m149487a(this.f173960d);
            mo150181c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f173960d);
            this.f173958b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            lazySet(obj);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class SamplerObserver<T> implements Observer<Object> {

        /* JADX INFO: renamed from: b */
        final SampleMainObserver f173962b;

        SamplerObserver(SampleMainObserver sampleMainObserver) {
            this.f173962b = sampleMainObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173962b.m150186i(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173962b.m150183b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173962b.m150185f(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173962b.mo150182g();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.f173955d) {
            this.f173099b.mo149407b(new SampleMainEmitLast(serializedObserver, this.f173954c));
        } else {
            this.f173099b.mo149407b(new SampleMainNoLast(serializedObserver, this.f173954c));
        }
    }
}
