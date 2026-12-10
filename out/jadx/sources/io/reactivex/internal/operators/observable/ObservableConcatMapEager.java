package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.InnerQueuedObserverSupport;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableConcatMapEager<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f173329c;

    /* JADX INFO: renamed from: d */
    final ErrorMode f173330d;

    /* JADX INFO: renamed from: f */
    final int f173331f;

    /* JADX INFO: renamed from: g */
    final int f173332g;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable, InnerQueuedObserverSupport<R> {

        /* JADX INFO: renamed from: b */
        final Observer f173333b;

        /* JADX INFO: renamed from: c */
        final Function f173334c;

        /* JADX INFO: renamed from: d */
        final int f173335d;

        /* JADX INFO: renamed from: f */
        final int f173336f;

        /* JADX INFO: renamed from: g */
        final ErrorMode f173337g;

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f173338h = new AtomicThrowable();

        /* JADX INFO: renamed from: i */
        final ArrayDeque f173339i = new ArrayDeque();

        /* JADX INFO: renamed from: j */
        SimpleQueue f173340j;

        /* JADX INFO: renamed from: k */
        Disposable f173341k;

        /* JADX INFO: renamed from: l */
        volatile boolean f173342l;

        /* JADX INFO: renamed from: m */
        int f173343m;

        /* JADX INFO: renamed from: n */
        volatile boolean f173344n;

        /* JADX INFO: renamed from: o */
        InnerQueuedObserver f173345o;

        /* JADX INFO: renamed from: p */
        int f173346p;

        ConcatMapEagerMainObserver(Observer observer, Function function, int i3, int i4, ErrorMode errorMode) {
            this.f173333b = observer;
            this.f173334c = function;
            this.f173335d = i3;
            this.f173336f = i4;
            this.f173337g = errorMode;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173341k, disposable)) {
                this.f173341k = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iMo149502j = queueDisposable.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f173343m = iMo149502j;
                        this.f173340j = queueDisposable;
                        this.f173342l = true;
                        this.f173333b.mo104236a(this);
                        mo149547c();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f173343m = iMo149502j;
                        this.f173340j = queueDisposable;
                        this.f173333b.mo104236a(this);
                        return;
                    }
                }
                this.f173340j = new SpscLinkedArrayQueue(this.f173336f);
                this.f173333b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150034b() {
            InnerQueuedObserver innerQueuedObserver = this.f173345o;
            if (innerQueuedObserver != null) {
                innerQueuedObserver.dispose();
            }
            while (true) {
                InnerQueuedObserver innerQueuedObserver2 = (InnerQueuedObserver) this.f173339i.poll();
                if (innerQueuedObserver2 == null) {
                    return;
                } else {
                    innerQueuedObserver2.dispose();
                }
            }
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* JADX INFO: renamed from: c */
        public void mo149547c() {
            if (getAndIncrement() != 0) {
                return;
            }
            SimpleQueue simpleQueue = this.f173340j;
            ArrayDeque arrayDeque = this.f173339i;
            Observer observer = this.f173333b;
            ErrorMode errorMode = this.f173337g;
            int iAddAndGet = 1;
            while (true) {
                int i3 = this.f173346p;
                while (i3 != this.f173335d) {
                    if (this.f173344n) {
                        simpleQueue.clear();
                        m150034b();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE && this.f173338h.get() != null) {
                        simpleQueue.clear();
                        m150034b();
                        observer.onError(this.f173338h.m150437b());
                        return;
                    }
                    try {
                        Object objPoll = simpleQueue.poll();
                        if (objPoll == null) {
                            break;
                        }
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173334c.apply(objPoll), "The mapper returned a null ObservableSource");
                        InnerQueuedObserver innerQueuedObserver = new InnerQueuedObserver(this, this.f173336f);
                        arrayDeque.offer(innerQueuedObserver);
                        observableSource.mo149407b(innerQueuedObserver);
                        i3++;
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f173341k.dispose();
                        simpleQueue.clear();
                        m150034b();
                        this.f173338h.m150436a(th);
                        observer.onError(this.f173338h.m150437b());
                        return;
                    }
                }
                this.f173346p = i3;
                if (this.f173344n) {
                    simpleQueue.clear();
                    m150034b();
                    return;
                }
                if (errorMode == ErrorMode.IMMEDIATE && this.f173338h.get() != null) {
                    simpleQueue.clear();
                    m150034b();
                    observer.onError(this.f173338h.m150437b());
                    return;
                }
                InnerQueuedObserver innerQueuedObserver2 = this.f173345o;
                if (innerQueuedObserver2 == null) {
                    if (errorMode == ErrorMode.BOUNDARY && this.f173338h.get() != null) {
                        simpleQueue.clear();
                        m150034b();
                        observer.onError(this.f173338h.m150437b());
                        return;
                    }
                    boolean z2 = this.f173342l;
                    InnerQueuedObserver innerQueuedObserver3 = (InnerQueuedObserver) arrayDeque.poll();
                    boolean z3 = innerQueuedObserver3 == null;
                    if (z2 && z3) {
                        if (this.f173338h.get() == null) {
                            observer.onComplete();
                            return;
                        }
                        simpleQueue.clear();
                        m150034b();
                        observer.onError(this.f173338h.m150437b());
                        return;
                    }
                    if (!z3) {
                        this.f173345o = innerQueuedObserver3;
                    }
                    innerQueuedObserver2 = innerQueuedObserver3;
                }
                if (innerQueuedObserver2 != null) {
                    SimpleQueue simpleQueueM149545c = innerQueuedObserver2.m149545c();
                    while (true) {
                        if (this.f173344n) {
                            simpleQueue.clear();
                            m150034b();
                            return;
                        }
                        boolean zM149544b = innerQueuedObserver2.m149544b();
                        if (errorMode == ErrorMode.IMMEDIATE && this.f173338h.get() != null) {
                            simpleQueue.clear();
                            m150034b();
                            observer.onError(this.f173338h.m150437b());
                            return;
                        }
                        try {
                            Object objPoll2 = simpleQueueM149545c.poll();
                            boolean z4 = objPoll2 == null;
                            if (zM149544b && z4) {
                                this.f173345o = null;
                                this.f173346p--;
                            } else if (!z4) {
                                observer.onNext(objPoll2);
                            }
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            this.f173338h.m150436a(th2);
                            this.f173345o = null;
                            this.f173346p--;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173344n;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173344n) {
                return;
            }
            this.f173344n = true;
            this.f173341k.dispose();
            m150035i();
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* JADX INFO: renamed from: e */
        public void mo149548e(InnerQueuedObserver innerQueuedObserver, Throwable th) {
            if (!this.f173338h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173337g == ErrorMode.IMMEDIATE) {
                this.f173341k.dispose();
            }
            innerQueuedObserver.m149546e();
            mo149547c();
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* JADX INFO: renamed from: f */
        public void mo149549f(InnerQueuedObserver innerQueuedObserver) {
            innerQueuedObserver.m149546e();
            mo149547c();
        }

        @Override // io.reactivex.internal.observers.InnerQueuedObserverSupport
        /* JADX INFO: renamed from: g */
        public void mo149550g(InnerQueuedObserver innerQueuedObserver, Object obj) {
            innerQueuedObserver.m149545c().offer(obj);
            mo149547c();
        }

        /* JADX INFO: renamed from: i */
        void m150035i() {
            if (getAndIncrement() == 0) {
                do {
                    this.f173340j.clear();
                    m150034b();
                } while (decrementAndGet() != 0);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173342l = true;
            mo149547c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173338h.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173342l = true;
                mo149547c();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173343m == 0) {
                this.f173340j.offer(obj);
            }
            mo149547c();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new ConcatMapEagerMainObserver(observer, this.f173329c, this.f173331f, this.f173332g, this.f173330d));
    }
}
