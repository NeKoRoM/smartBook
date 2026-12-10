package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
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
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableConcatMapCompletable<T> extends Completable {

    /* JADX INFO: renamed from: b */
    final Observable f173007b;

    /* JADX INFO: renamed from: c */
    final Function f173008c;

    /* JADX INFO: renamed from: d */
    final ErrorMode f173009d;

    /* JADX INFO: renamed from: f */
    final int f173010f;

    /* JADX INFO: loaded from: classes7.dex */
    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f173011b;

        /* JADX INFO: renamed from: c */
        final Function f173012c;

        /* JADX INFO: renamed from: d */
        final ErrorMode f173013d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173014f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final ConcatMapInnerObserver f173015g = new ConcatMapInnerObserver(this);

        /* JADX INFO: renamed from: h */
        final int f173016h;

        /* JADX INFO: renamed from: i */
        SimpleQueue f173017i;

        /* JADX INFO: renamed from: j */
        Disposable f173018j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173019k;

        /* JADX INFO: renamed from: l */
        volatile boolean f173020l;

        /* JADX INFO: renamed from: m */
        volatile boolean f173021m;

        /* JADX INFO: loaded from: classes4.dex */
        static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final ConcatMapCompletableObserver f173022b;

            ConcatMapInnerObserver(ConcatMapCompletableObserver concatMapCompletableObserver) {
                this.f173022b = concatMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149965b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f173022b.m149963c();
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f173022b.m149964e(th);
            }
        }

        ConcatMapCompletableObserver(CompletableObserver completableObserver, Function function, ErrorMode errorMode, int i3) {
            this.f173011b = completableObserver;
            this.f173012c = function;
            this.f173013d = errorMode;
            this.f173016h = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173018j, disposable)) {
                this.f173018j = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iMo149502j = queueDisposable.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f173017i = queueDisposable;
                        this.f173020l = true;
                        this.f173011b.mo149358a(this);
                        m149962b();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f173017i = queueDisposable;
                        this.f173011b.mo149358a(this);
                        return;
                    }
                }
                this.f173017i = new SpscLinkedArrayQueue(this.f173016h);
                this.f173011b.mo149358a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149962b() {
            CompletableSource completableSource;
            boolean z2;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicThrowable atomicThrowable = this.f173014f;
            ErrorMode errorMode = this.f173013d;
            while (!this.f173021m) {
                if (!this.f173019k) {
                    if (errorMode == ErrorMode.BOUNDARY && atomicThrowable.get() != null) {
                        this.f173021m = true;
                        this.f173017i.clear();
                        this.f173011b.onError(atomicThrowable.m150437b());
                        return;
                    }
                    boolean z3 = this.f173020l;
                    try {
                        Object objPoll = this.f173017i.poll();
                        if (objPoll != null) {
                            completableSource = (CompletableSource) ObjectHelper.m149532d(this.f173012c.apply(objPoll), "The mapper returned a null CompletableSource");
                            z2 = false;
                        } else {
                            completableSource = null;
                            z2 = true;
                        }
                        if (z3 && z2) {
                            this.f173021m = true;
                            Throwable thM150437b = atomicThrowable.m150437b();
                            if (thM150437b != null) {
                                this.f173011b.onError(thM150437b);
                                return;
                            } else {
                                this.f173011b.onComplete();
                                return;
                            }
                        }
                        if (!z2) {
                            this.f173019k = true;
                            completableSource.mo149356b(this.f173015g);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f173021m = true;
                        this.f173017i.clear();
                        this.f173018j.dispose();
                        atomicThrowable.m150436a(th);
                        this.f173011b.onError(atomicThrowable.m150437b());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f173017i.clear();
        }

        /* JADX INFO: renamed from: c */
        void m149963c() {
            this.f173019k = false;
            m149962b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173021m;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173021m = true;
            this.f173018j.dispose();
            this.f173015g.m149965b();
            if (getAndIncrement() == 0) {
                this.f173017i.clear();
            }
        }

        /* JADX INFO: renamed from: e */
        void m149964e(Throwable th) {
            if (!this.f173014f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173013d != ErrorMode.IMMEDIATE) {
                this.f173019k = false;
                m149962b();
                return;
            }
            this.f173021m = true;
            this.f173018j.dispose();
            Throwable thM150437b = this.f173014f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f173011b.onError(thM150437b);
            }
            if (getAndIncrement() == 0) {
                this.f173017i.clear();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173020l = true;
            m149962b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173014f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173013d != ErrorMode.IMMEDIATE) {
                this.f173020l = true;
                m149962b();
                return;
            }
            this.f173021m = true;
            this.f173015g.m149965b();
            Throwable thM150437b = this.f173014f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f173011b.onError(thM150437b);
            }
            if (getAndIncrement() == 0) {
                this.f173017i.clear();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (obj != null) {
                this.f173017i.offer(obj);
            }
            m149962b();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        if (ScalarXMapZHelper.m149988a(this.f173007b, this.f173008c, completableObserver)) {
            return;
        }
        this.f173007b.mo149407b(new ConcatMapCompletableObserver(completableObserver, this.f173008c, this.f173009d, this.f173010f));
    }
}
