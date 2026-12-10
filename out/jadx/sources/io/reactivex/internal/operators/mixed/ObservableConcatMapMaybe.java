package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableConcatMapMaybe<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final Observable f173023b;

    /* JADX INFO: renamed from: c */
    final Function f173024c;

    /* JADX INFO: renamed from: d */
    final ErrorMode f173025d;

    /* JADX INFO: renamed from: f */
    final int f173026f;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173027b;

        /* JADX INFO: renamed from: c */
        final Function f173028c;

        /* JADX INFO: renamed from: d */
        final AtomicThrowable f173029d = new AtomicThrowable();

        /* JADX INFO: renamed from: f */
        final ConcatMapMaybeObserver f173030f = new ConcatMapMaybeObserver(this);

        /* JADX INFO: renamed from: g */
        final SimplePlainQueue f173031g;

        /* JADX INFO: renamed from: h */
        final ErrorMode f173032h;

        /* JADX INFO: renamed from: i */
        Disposable f173033i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173034j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173035k;

        /* JADX INFO: renamed from: l */
        Object f173036l;

        /* JADX INFO: renamed from: m */
        volatile int f173037m;

        /* JADX INFO: loaded from: classes9.dex */
        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* JADX INFO: renamed from: b */
            final ConcatMapMaybeMainObserver f173038b;

            ConcatMapMaybeObserver(ConcatMapMaybeMainObserver concatMapMaybeMainObserver) {
                this.f173038b = concatMapMaybeMainObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149970b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f173038b.m149967c();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f173038b.m149968e(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f173038b.m149969f(obj);
            }
        }

        ConcatMapMaybeMainObserver(Observer observer, Function function, int i3, ErrorMode errorMode) {
            this.f173027b = observer;
            this.f173028c = function;
            this.f173032h = errorMode;
            this.f173031g = new SpscLinkedArrayQueue(i3);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173033i, disposable)) {
                this.f173033i = disposable;
                this.f173027b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149966b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f173027b;
            ErrorMode errorMode = this.f173032h;
            SimplePlainQueue simplePlainQueue = this.f173031g;
            AtomicThrowable atomicThrowable = this.f173029d;
            int iAddAndGet = 1;
            while (true) {
                if (!this.f173035k) {
                    int i3 = this.f173037m;
                    if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i3 == 0))) {
                        break;
                    }
                    if (i3 == 0) {
                        boolean z2 = this.f173034j;
                        Object objPoll = simplePlainQueue.poll();
                        boolean z3 = objPoll == null;
                        if (z2 && z3) {
                            Throwable thM150437b = atomicThrowable.m150437b();
                            if (thM150437b == null) {
                                observer.onComplete();
                                return;
                            } else {
                                observer.onError(thM150437b);
                                return;
                            }
                        }
                        if (!z3) {
                            try {
                                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f173028c.apply(objPoll), "The mapper returned a null MaybeSource");
                                this.f173037m = 1;
                                maybeSource.mo149385b(this.f173030f);
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f173033i.dispose();
                                simplePlainQueue.clear();
                                atomicThrowable.m150436a(th);
                                observer.onError(atomicThrowable.m150437b());
                                return;
                            }
                        }
                    } else if (i3 == 2) {
                        Object obj = this.f173036l;
                        this.f173036l = null;
                        observer.onNext(obj);
                        this.f173037m = 0;
                    }
                } else {
                    simplePlainQueue.clear();
                    this.f173036l = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            simplePlainQueue.clear();
            this.f173036l = null;
            observer.onError(atomicThrowable.m150437b());
        }

        /* JADX INFO: renamed from: c */
        void m149967c() {
            this.f173037m = 0;
            m149966b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173035k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173035k = true;
            this.f173033i.dispose();
            this.f173030f.m149970b();
            if (getAndIncrement() == 0) {
                this.f173031g.clear();
                this.f173036l = null;
            }
        }

        /* JADX INFO: renamed from: e */
        void m149968e(Throwable th) {
            if (!this.f173029d.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173032h != ErrorMode.END) {
                this.f173033i.dispose();
            }
            this.f173037m = 0;
            m149966b();
        }

        /* JADX INFO: renamed from: f */
        void m149969f(Object obj) {
            this.f173036l = obj;
            this.f173037m = 2;
            m149966b();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173034j = true;
            m149966b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173029d.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173032h == ErrorMode.IMMEDIATE) {
                this.f173030f.m149970b();
            }
            this.f173034j = true;
            m149966b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173031g.offer(obj);
            m149966b();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (ScalarXMapZHelper.m149989b(this.f173023b, this.f173024c, observer)) {
            return;
        }
        this.f173023b.mo149407b(new ConcatMapMaybeMainObserver(observer, this.f173024c, this.f173026f, this.f173025d));
    }
}
