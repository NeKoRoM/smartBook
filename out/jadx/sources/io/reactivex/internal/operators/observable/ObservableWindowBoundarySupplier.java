package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes12.dex */
public final class ObservableWindowBoundarySupplier<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* JADX INFO: renamed from: c */
    final Callable f174291c;

    /* JADX INFO: renamed from: d */
    final int f174292d;

    /* JADX INFO: loaded from: classes5.dex */
    static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainObserver f174293c;

        /* JADX INFO: renamed from: d */
        boolean f174294d;

        WindowBoundaryInnerObserver(WindowBoundaryMainObserver windowBoundaryMainObserver) {
            this.f174293c = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174294d) {
                return;
            }
            this.f174294d = true;
            this.f174293c.m150226e();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174294d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174294d = true;
                this.f174293c.m150227f(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174294d) {
                return;
            }
            this.f174294d = true;
            dispose();
            this.f174293c.m150228g(this);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: n */
        static final WindowBoundaryInnerObserver f174295n = new WindowBoundaryInnerObserver(null);

        /* JADX INFO: renamed from: o */
        static final Object f174296o = new Object();

        /* JADX INFO: renamed from: b */
        final Observer f174297b;

        /* JADX INFO: renamed from: c */
        final int f174298c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f174299d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        final AtomicInteger f174300f = new AtomicInteger(1);

        /* JADX INFO: renamed from: g */
        final MpscLinkedQueue f174301g = new MpscLinkedQueue();

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f174302h = new AtomicThrowable();

        /* JADX INFO: renamed from: i */
        final AtomicBoolean f174303i = new AtomicBoolean();

        /* JADX INFO: renamed from: j */
        final Callable f174304j;

        /* JADX INFO: renamed from: k */
        Disposable f174305k;

        /* JADX INFO: renamed from: l */
        volatile boolean f174306l;

        /* JADX INFO: renamed from: m */
        UnicastSubject f174307m;

        WindowBoundaryMainObserver(Observer observer, int i3, Callable callable) {
            this.f174297b = observer;
            this.f174298c = i3;
            this.f174304j = callable;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174305k, disposable)) {
                this.f174305k = disposable;
                this.f174297b.mo104236a(this);
                this.f174301g.offer(f174296o);
                m150225c();
            }
        }

        /* JADX INFO: renamed from: b */
        void m150224b() {
            AtomicReference atomicReference = this.f174299d;
            WindowBoundaryInnerObserver windowBoundaryInnerObserver = f174295n;
            Disposable disposable = (Disposable) atomicReference.getAndSet(windowBoundaryInnerObserver);
            if (disposable == null || disposable == windowBoundaryInnerObserver) {
                return;
            }
            disposable.dispose();
        }

        /* JADX INFO: renamed from: c */
        void m150225c() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f174297b;
            MpscLinkedQueue mpscLinkedQueue = this.f174301g;
            AtomicThrowable atomicThrowable = this.f174302h;
            int iAddAndGet = 1;
            while (this.f174300f.get() != 0) {
                UnicastSubject unicastSubject = this.f174307m;
                boolean z2 = this.f174306l;
                if (z2 && atomicThrowable.get() != null) {
                    mpscLinkedQueue.clear();
                    Throwable thM150437b = atomicThrowable.m150437b();
                    if (unicastSubject != null) {
                        this.f174307m = null;
                        unicastSubject.onError(thM150437b);
                    }
                    observer.onError(thM150437b);
                    return;
                }
                Object objPoll = mpscLinkedQueue.poll();
                boolean z3 = objPoll == null;
                if (z2 && z3) {
                    Throwable thM150437b2 = atomicThrowable.m150437b();
                    if (thM150437b2 == null) {
                        if (unicastSubject != null) {
                            this.f174307m = null;
                            unicastSubject.onComplete();
                        }
                        observer.onComplete();
                        return;
                    }
                    if (unicastSubject != null) {
                        this.f174307m = null;
                        unicastSubject.onError(thM150437b2);
                    }
                    observer.onError(thM150437b2);
                    return;
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f174296o) {
                    unicastSubject.onNext(objPoll);
                } else {
                    if (unicastSubject != null) {
                        this.f174307m = null;
                        unicastSubject.onComplete();
                    }
                    if (!this.f174303i.get()) {
                        UnicastSubject unicastSubjectM150633I = UnicastSubject.m150633I(this.f174298c, this);
                        this.f174307m = unicastSubjectM150633I;
                        this.f174300f.getAndIncrement();
                        try {
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f174304j.call(), "The other Callable returned a null ObservableSource");
                            WindowBoundaryInnerObserver windowBoundaryInnerObserver = new WindowBoundaryInnerObserver(this);
                            if (AbstractC0565k.m3758a(this.f174299d, null, windowBoundaryInnerObserver)) {
                                observableSource.mo149407b(windowBoundaryInnerObserver);
                                observer.onNext(unicastSubjectM150633I);
                            }
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            atomicThrowable.m150436a(th);
                            this.f174306l = true;
                        }
                    }
                }
            }
            mpscLinkedQueue.clear();
            this.f174307m = null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174303i.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174303i.compareAndSet(false, true)) {
                m150224b();
                if (this.f174300f.decrementAndGet() == 0) {
                    this.f174305k.dispose();
                }
            }
        }

        /* JADX INFO: renamed from: e */
        void m150226e() {
            this.f174305k.dispose();
            this.f174306l = true;
            m150225c();
        }

        /* JADX INFO: renamed from: f */
        void m150227f(Throwable th) {
            this.f174305k.dispose();
            if (!this.f174302h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174306l = true;
                m150225c();
            }
        }

        /* JADX INFO: renamed from: g */
        void m150228g(WindowBoundaryInnerObserver windowBoundaryInnerObserver) {
            AbstractC0565k.m3758a(this.f174299d, windowBoundaryInnerObserver, null);
            this.f174301g.offer(f174296o);
            m150225c();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            m150224b();
            this.f174306l = true;
            m150225c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            m150224b();
            if (!this.f174302h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174306l = true;
                m150225c();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174301g.offer(obj);
            m150225c();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f174300f.decrementAndGet() == 0) {
                this.f174305k.dispose();
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new WindowBoundaryMainObserver(observer, this.f174292d, this.f174291c));
    }
}
