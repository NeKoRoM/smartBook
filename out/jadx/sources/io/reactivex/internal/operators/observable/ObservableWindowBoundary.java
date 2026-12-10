package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableWindowBoundary<T, B> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f174258c;

    /* JADX INFO: renamed from: d */
    final int f174259d;

    /* JADX INFO: loaded from: classes14.dex */
    static final class WindowBoundaryInnerObserver<T, B> extends DisposableObserver<B> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainObserver f174260c;

        /* JADX INFO: renamed from: d */
        boolean f174261d;

        WindowBoundaryInnerObserver(WindowBoundaryMainObserver windowBoundaryMainObserver) {
            this.f174260c = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174261d) {
                return;
            }
            this.f174261d = true;
            this.f174260c.m150216c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174261d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174261d = true;
                this.f174260c.m150217e(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174261d) {
                return;
            }
            this.f174260c.m150218f();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: m */
        static final Object f174262m = new Object();

        /* JADX INFO: renamed from: b */
        final Observer f174263b;

        /* JADX INFO: renamed from: c */
        final int f174264c;

        /* JADX INFO: renamed from: d */
        final WindowBoundaryInnerObserver f174265d = new WindowBoundaryInnerObserver(this);

        /* JADX INFO: renamed from: f */
        final AtomicReference f174266f = new AtomicReference();

        /* JADX INFO: renamed from: g */
        final AtomicInteger f174267g = new AtomicInteger(1);

        /* JADX INFO: renamed from: h */
        final MpscLinkedQueue f174268h = new MpscLinkedQueue();

        /* JADX INFO: renamed from: i */
        final AtomicThrowable f174269i = new AtomicThrowable();

        /* JADX INFO: renamed from: j */
        final AtomicBoolean f174270j = new AtomicBoolean();

        /* JADX INFO: renamed from: k */
        volatile boolean f174271k;

        /* JADX INFO: renamed from: l */
        UnicastSubject f174272l;

        WindowBoundaryMainObserver(Observer observer, int i3) {
            this.f174263b = observer;
            this.f174264c = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149492i(this.f174266f, disposable)) {
                m150218f();
            }
        }

        /* JADX INFO: renamed from: b */
        void m150215b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f174263b;
            MpscLinkedQueue mpscLinkedQueue = this.f174268h;
            AtomicThrowable atomicThrowable = this.f174269i;
            int iAddAndGet = 1;
            while (this.f174267g.get() != 0) {
                UnicastSubject unicastSubject = this.f174272l;
                boolean z2 = this.f174271k;
                if (z2 && atomicThrowable.get() != null) {
                    mpscLinkedQueue.clear();
                    Throwable thM150437b = atomicThrowable.m150437b();
                    if (unicastSubject != null) {
                        this.f174272l = null;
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
                            this.f174272l = null;
                            unicastSubject.onComplete();
                        }
                        observer.onComplete();
                        return;
                    }
                    if (unicastSubject != null) {
                        this.f174272l = null;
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
                } else if (objPoll != f174262m) {
                    unicastSubject.onNext(objPoll);
                } else {
                    if (unicastSubject != null) {
                        this.f174272l = null;
                        unicastSubject.onComplete();
                    }
                    if (!this.f174270j.get()) {
                        UnicastSubject unicastSubjectM150633I = UnicastSubject.m150633I(this.f174264c, this);
                        this.f174272l = unicastSubjectM150633I;
                        this.f174267g.getAndIncrement();
                        observer.onNext(unicastSubjectM150633I);
                    }
                }
            }
            mpscLinkedQueue.clear();
            this.f174272l = null;
        }

        /* JADX INFO: renamed from: c */
        void m150216c() {
            DisposableHelper.m149487a(this.f174266f);
            this.f174271k = true;
            m150215b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174270j.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174270j.compareAndSet(false, true)) {
                this.f174265d.dispose();
                if (this.f174267g.decrementAndGet() == 0) {
                    DisposableHelper.m149487a(this.f174266f);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        void m150217e(Throwable th) {
            DisposableHelper.m149487a(this.f174266f);
            if (!this.f174269i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174271k = true;
                m150215b();
            }
        }

        /* JADX INFO: renamed from: f */
        void m150218f() {
            this.f174268h.offer(f174262m);
            m150215b();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174265d.dispose();
            this.f174271k = true;
            m150215b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174265d.dispose();
            if (!this.f174269i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174271k = true;
                m150215b();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174268h.offer(obj);
            m150215b();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f174267g.decrementAndGet() == 0) {
                DisposableHelper.m149487a(this.f174266f);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        WindowBoundaryMainObserver windowBoundaryMainObserver = new WindowBoundaryMainObserver(observer, this.f174259d);
        observer.mo104236a(windowBoundaryMainObserver);
        this.f174258c.mo149407b(windowBoundaryMainObserver.f174265d);
        this.f173099b.mo149407b(windowBoundaryMainObserver);
    }
}
