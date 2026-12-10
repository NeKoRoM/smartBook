package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableSampleTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f173943c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f173944d;

    /* JADX INFO: renamed from: f */
    final Scheduler f173945f;

    /* JADX INFO: renamed from: g */
    final boolean f173946g;

    /* JADX INFO: loaded from: classes10.dex */
    static final class SampleTimedEmitLast<T> extends SampleTimedObserver<T> {

        /* JADX INFO: renamed from: i */
        final AtomicInteger f173947i;

        SampleTimedEmitLast(Observer observer, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, j3, timeUnit, scheduler);
            this.f173947i = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        /* JADX INFO: renamed from: c */
        void mo150178c() {
            m150180e();
            if (this.f173947i.decrementAndGet() == 0) {
                this.f173948b.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f173947i.incrementAndGet() == 2) {
                m150180e();
                if (this.f173947i.decrementAndGet() == 0) {
                    this.f173948b.onComplete();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class SampleTimedNoLast<T> extends SampleTimedObserver<T> {
        SampleTimedNoLast(Observer observer, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, j3, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableSampleTimed.SampleTimedObserver
        /* JADX INFO: renamed from: c */
        void mo150178c() {
            this.f173948b.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            m150180e();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class SampleTimedObserver<T> extends AtomicReference<T> implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f173948b;

        /* JADX INFO: renamed from: c */
        final long f173949c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f173950d;

        /* JADX INFO: renamed from: f */
        final Scheduler f173951f;

        /* JADX INFO: renamed from: g */
        final AtomicReference f173952g = new AtomicReference();

        /* JADX INFO: renamed from: h */
        Disposable f173953h;

        SampleTimedObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            this.f173948b = observer;
            this.f173949c = j3;
            this.f173950d = timeUnit;
            this.f173951f = scheduler;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173953h, disposable)) {
                this.f173953h = disposable;
                this.f173948b.mo104236a(this);
                Scheduler scheduler = this.f173951f;
                long j3 = this.f173949c;
                DisposableHelper.m149489c(this.f173952g, scheduler.mo149434h(this, j3, j3, this.f173950d));
            }
        }

        /* JADX INFO: renamed from: b */
        void m150179b() {
            DisposableHelper.m149487a(this.f173952g);
        }

        /* JADX INFO: renamed from: c */
        abstract void mo150178c();

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173953h.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            m150179b();
            this.f173953h.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150180e() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f173948b.onNext(andSet);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            m150179b();
            mo150178c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            m150179b();
            this.f173948b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            lazySet(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.f173946g) {
            this.f173099b.mo149407b(new SampleTimedEmitLast(serializedObserver, this.f173943c, this.f173944d, this.f173945f));
        } else {
            this.f173099b.mo149407b(new SampleTimedNoLast(serializedObserver, this.f173943c, this.f173944d, this.f173945f));
        }
    }
}
