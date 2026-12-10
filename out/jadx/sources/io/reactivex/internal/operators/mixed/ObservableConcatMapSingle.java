package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableConcatMapSingle<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final Observable f173039b;

    /* JADX INFO: renamed from: c */
    final Function f173040c;

    /* JADX INFO: renamed from: d */
    final ErrorMode f173041d;

    /* JADX INFO: renamed from: f */
    final int f173042f;

    /* JADX INFO: loaded from: classes8.dex */
    static final class ConcatMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173043b;

        /* JADX INFO: renamed from: c */
        final Function f173044c;

        /* JADX INFO: renamed from: d */
        final AtomicThrowable f173045d = new AtomicThrowable();

        /* JADX INFO: renamed from: f */
        final ConcatMapSingleObserver f173046f = new ConcatMapSingleObserver(this);

        /* JADX INFO: renamed from: g */
        final SimplePlainQueue f173047g;

        /* JADX INFO: renamed from: h */
        final ErrorMode f173048h;

        /* JADX INFO: renamed from: i */
        Disposable f173049i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173050j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173051k;

        /* JADX INFO: renamed from: l */
        Object f173052l;

        /* JADX INFO: renamed from: m */
        volatile int f173053m;

        /* JADX INFO: loaded from: classes11.dex */
        static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* JADX INFO: renamed from: b */
            final ConcatMapSingleMainObserver f173054b;

            ConcatMapSingleObserver(ConcatMapSingleMainObserver concatMapSingleMainObserver) {
                this.f173054b = concatMapSingleMainObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149974b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f173054b.m149972c(th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f173054b.m149973e(obj);
            }
        }

        ConcatMapSingleMainObserver(Observer observer, Function function, int i3, ErrorMode errorMode) {
            this.f173043b = observer;
            this.f173044c = function;
            this.f173048h = errorMode;
            this.f173047g = new SpscLinkedArrayQueue(i3);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173049i, disposable)) {
                this.f173049i = disposable;
                this.f173043b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149971b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f173043b;
            ErrorMode errorMode = this.f173048h;
            SimplePlainQueue simplePlainQueue = this.f173047g;
            AtomicThrowable atomicThrowable = this.f173045d;
            int iAddAndGet = 1;
            while (true) {
                if (!this.f173051k) {
                    int i3 = this.f173053m;
                    if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i3 == 0))) {
                        break;
                    }
                    if (i3 == 0) {
                        boolean z2 = this.f173050j;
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
                                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f173044c.apply(objPoll), "The mapper returned a null SingleSource");
                                this.f173053m = 1;
                                singleSource.mo149440b(this.f173046f);
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f173049i.dispose();
                                simplePlainQueue.clear();
                                atomicThrowable.m150436a(th);
                                observer.onError(atomicThrowable.m150437b());
                                return;
                            }
                        }
                    } else if (i3 == 2) {
                        Object obj = this.f173052l;
                        this.f173052l = null;
                        observer.onNext(obj);
                        this.f173053m = 0;
                    }
                } else {
                    simplePlainQueue.clear();
                    this.f173052l = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            simplePlainQueue.clear();
            this.f173052l = null;
            observer.onError(atomicThrowable.m150437b());
        }

        /* JADX INFO: renamed from: c */
        void m149972c(Throwable th) {
            if (!this.f173045d.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173048h != ErrorMode.END) {
                this.f173049i.dispose();
            }
            this.f173053m = 0;
            m149971b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173051k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173051k = true;
            this.f173049i.dispose();
            this.f173046f.m149974b();
            if (getAndIncrement() == 0) {
                this.f173047g.clear();
                this.f173052l = null;
            }
        }

        /* JADX INFO: renamed from: e */
        void m149973e(Object obj) {
            this.f173052l = obj;
            this.f173053m = 2;
            m149971b();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173050j = true;
            m149971b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173045d.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173048h == ErrorMode.IMMEDIATE) {
                this.f173046f.m149974b();
            }
            this.f173050j = true;
            m149971b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173047g.offer(obj);
            m149971b();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (ScalarXMapZHelper.m149990c(this.f173039b, this.f173040c, observer)) {
            return;
        }
        this.f173039b.mo149407b(new ConcatMapSingleMainObserver(observer, this.f173040c, this.f173042f, this.f173041d));
    }
}
