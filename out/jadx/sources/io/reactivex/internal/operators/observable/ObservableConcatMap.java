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
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableConcatMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final Function f173300c;

    /* JADX INFO: renamed from: d */
    final int f173301d;

    /* JADX INFO: renamed from: f */
    final ErrorMode f173302f;

    /* JADX INFO: loaded from: classes7.dex */
    static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173303b;

        /* JADX INFO: renamed from: c */
        final Function f173304c;

        /* JADX INFO: renamed from: d */
        final int f173305d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173306f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final DelayErrorInnerObserver f173307g;

        /* JADX INFO: renamed from: h */
        final boolean f173308h;

        /* JADX INFO: renamed from: i */
        SimpleQueue f173309i;

        /* JADX INFO: renamed from: j */
        Disposable f173310j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173311k;

        /* JADX INFO: renamed from: l */
        volatile boolean f173312l;

        /* JADX INFO: renamed from: m */
        volatile boolean f173313m;

        /* JADX INFO: renamed from: n */
        int f173314n;

        /* JADX INFO: loaded from: classes10.dex */
        static final class DelayErrorInnerObserver<R> extends AtomicReference<Disposable> implements Observer<R> {

            /* JADX INFO: renamed from: b */
            final Observer f173315b;

            /* JADX INFO: renamed from: c */
            final ConcatMapDelayErrorObserver f173316c;

            DelayErrorInnerObserver(Observer observer, ConcatMapDelayErrorObserver concatMapDelayErrorObserver) {
                this.f173315b = observer;
                this.f173316c = concatMapDelayErrorObserver;
            }

            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a */
            public void mo104236a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m150030b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                ConcatMapDelayErrorObserver concatMapDelayErrorObserver = this.f173316c;
                concatMapDelayErrorObserver.f173311k = false;
                concatMapDelayErrorObserver.m150029b();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                ConcatMapDelayErrorObserver concatMapDelayErrorObserver = this.f173316c;
                if (!concatMapDelayErrorObserver.f173306f.m150436a(th)) {
                    RxJavaPlugins.m150538s(th);
                    return;
                }
                if (!concatMapDelayErrorObserver.f173308h) {
                    concatMapDelayErrorObserver.f173310j.dispose();
                }
                concatMapDelayErrorObserver.f173311k = false;
                concatMapDelayErrorObserver.m150029b();
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                this.f173315b.onNext(obj);
            }
        }

        ConcatMapDelayErrorObserver(Observer observer, Function function, int i3, boolean z2) {
            this.f173303b = observer;
            this.f173304c = function;
            this.f173305d = i3;
            this.f173308h = z2;
            this.f173307g = new DelayErrorInnerObserver(observer, this);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173310j, disposable)) {
                this.f173310j = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iMo149502j = queueDisposable.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f173314n = iMo149502j;
                        this.f173309i = queueDisposable;
                        this.f173312l = true;
                        this.f173303b.mo104236a(this);
                        m150029b();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f173314n = iMo149502j;
                        this.f173309i = queueDisposable;
                        this.f173303b.mo104236a(this);
                        return;
                    }
                }
                this.f173309i = new SpscLinkedArrayQueue(this.f173305d);
                this.f173303b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150029b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f173303b;
            SimpleQueue simpleQueue = this.f173309i;
            AtomicThrowable atomicThrowable = this.f173306f;
            while (true) {
                if (!this.f173311k) {
                    if (this.f173313m) {
                        simpleQueue.clear();
                        return;
                    }
                    if (!this.f173308h && atomicThrowable.get() != null) {
                        simpleQueue.clear();
                        this.f173313m = true;
                        observer.onError(atomicThrowable.m150437b());
                        return;
                    }
                    boolean z2 = this.f173312l;
                    try {
                        Object objPoll = simpleQueue.poll();
                        boolean z3 = objPoll == null;
                        if (z2 && z3) {
                            this.f173313m = true;
                            Throwable thM150437b = atomicThrowable.m150437b();
                            if (thM150437b != null) {
                                observer.onError(thM150437b);
                                return;
                            } else {
                                observer.onComplete();
                                return;
                            }
                        }
                        if (!z3) {
                            try {
                                ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173304c.apply(objPoll), "The mapper returned a null ObservableSource");
                                if (observableSource instanceof Callable) {
                                    try {
                                        Object objCall = ((Callable) observableSource).call();
                                        if (objCall != null && !this.f173313m) {
                                            observer.onNext(objCall);
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.m149474b(th);
                                        atomicThrowable.m150436a(th);
                                    }
                                } else {
                                    this.f173311k = true;
                                    observableSource.mo149407b(this.f173307g);
                                }
                            } catch (Throwable th2) {
                                Exceptions.m149474b(th2);
                                this.f173313m = true;
                                this.f173310j.dispose();
                                simpleQueue.clear();
                                atomicThrowable.m150436a(th2);
                                observer.onError(atomicThrowable.m150437b());
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        Exceptions.m149474b(th3);
                        this.f173313m = true;
                        this.f173310j.dispose();
                        atomicThrowable.m150436a(th3);
                        observer.onError(atomicThrowable.m150437b());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173313m;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173313m = true;
            this.f173310j.dispose();
            this.f173307g.m150030b();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173312l = true;
            m150029b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173306f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173312l = true;
                m150029b();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173314n == 0) {
                this.f173309i.offer(obj);
            }
            m150029b();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class SourceObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173317b;

        /* JADX INFO: renamed from: c */
        final Function f173318c;

        /* JADX INFO: renamed from: d */
        final InnerObserver f173319d;

        /* JADX INFO: renamed from: f */
        final int f173320f;

        /* JADX INFO: renamed from: g */
        SimpleQueue f173321g;

        /* JADX INFO: renamed from: h */
        Disposable f173322h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173323i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173324j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173325k;

        /* JADX INFO: renamed from: l */
        int f173326l;

        /* JADX INFO: loaded from: classes14.dex */
        static final class InnerObserver<U> extends AtomicReference<Disposable> implements Observer<U> {

            /* JADX INFO: renamed from: b */
            final Observer f173327b;

            /* JADX INFO: renamed from: c */
            final SourceObserver f173328c;

            InnerObserver(Observer observer, SourceObserver sourceObserver) {
                this.f173327b = observer;
                this.f173328c = sourceObserver;
            }

            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a */
            public void mo104236a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m150033b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                this.f173328c.m150032c();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                this.f173328c.dispose();
                this.f173327b.onError(th);
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                this.f173327b.onNext(obj);
            }
        }

        SourceObserver(Observer observer, Function function, int i3) {
            this.f173317b = observer;
            this.f173318c = function;
            this.f173320f = i3;
            this.f173319d = new InnerObserver(observer, this);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173322h, disposable)) {
                this.f173322h = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iMo149502j = queueDisposable.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f173326l = iMo149502j;
                        this.f173321g = queueDisposable;
                        this.f173325k = true;
                        this.f173317b.mo104236a(this);
                        m150031b();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f173326l = iMo149502j;
                        this.f173321g = queueDisposable;
                        this.f173317b.mo104236a(this);
                        return;
                    }
                }
                this.f173321g = new SpscLinkedArrayQueue(this.f173320f);
                this.f173317b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150031b() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f173324j) {
                if (!this.f173323i) {
                    boolean z2 = this.f173325k;
                    try {
                        Object objPoll = this.f173321g.poll();
                        boolean z3 = objPoll == null;
                        if (z2 && z3) {
                            this.f173324j = true;
                            this.f173317b.onComplete();
                            return;
                        } else if (!z3) {
                            try {
                                ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173318c.apply(objPoll), "The mapper returned a null ObservableSource");
                                this.f173323i = true;
                                observableSource.mo149407b(this.f173319d);
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                dispose();
                                this.f173321g.clear();
                                this.f173317b.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        dispose();
                        this.f173321g.clear();
                        this.f173317b.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f173321g.clear();
        }

        /* JADX INFO: renamed from: c */
        void m150032c() {
            this.f173323i = false;
            m150031b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173324j;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173324j = true;
            this.f173319d.m150033b();
            this.f173322h.dispose();
            if (getAndIncrement() == 0) {
                this.f173321g.clear();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173325k) {
                return;
            }
            this.f173325k = true;
            m150031b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173325k) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f173325k = true;
            dispose();
            this.f173317b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173325k) {
                return;
            }
            if (this.f173326l == 0) {
                this.f173321g.offer(obj);
            }
            m150031b();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        if (ObservableScalarXMap.m150187a(this.f173099b, observer, this.f173300c)) {
            return;
        }
        if (this.f173302f == ErrorMode.IMMEDIATE) {
            this.f173099b.mo149407b(new SourceObserver(new SerializedObserver(observer), this.f173300c, this.f173301d));
        } else {
            this.f173099b.mo149407b(new ConcatMapDelayErrorObserver(observer, this.f173300c, this.f173301d, this.f173302f == ErrorMode.END));
        }
    }
}
