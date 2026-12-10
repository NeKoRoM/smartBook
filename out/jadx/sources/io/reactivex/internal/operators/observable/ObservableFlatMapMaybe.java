package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableFlatMapMaybe<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f173535c;

    /* JADX INFO: renamed from: d */
    final boolean f173536d;

    /* JADX INFO: loaded from: classes13.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173537b;

        /* JADX INFO: renamed from: c */
        final boolean f173538c;

        /* JADX INFO: renamed from: h */
        final Function f173542h;

        /* JADX INFO: renamed from: j */
        Disposable f173544j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173545k;

        /* JADX INFO: renamed from: d */
        final CompositeDisposable f173539d = new CompositeDisposable();

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f173541g = new AtomicThrowable();

        /* JADX INFO: renamed from: f */
        final AtomicInteger f173540f = new AtomicInteger(1);

        /* JADX INFO: renamed from: i */
        final AtomicReference f173543i = new AtomicReference();

        /* JADX INFO: loaded from: classes4.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return DisposableHelper.m149488b(get());
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapMaybeObserver.this.m150062g(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.m150063i(this, th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                FlatMapMaybeObserver.this.m150064j(this, obj);
            }
        }

        FlatMapMaybeObserver(Observer observer, Function function, boolean z2) {
            this.f173537b = observer;
            this.f173542h = function;
            this.f173538c = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173544j, disposable)) {
                this.f173544j = disposable;
                this.f173537b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150058b() {
            SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f173543i.get();
            if (spscLinkedArrayQueue != null) {
                spscLinkedArrayQueue.clear();
            }
        }

        /* JADX INFO: renamed from: c */
        void m150059c() {
            if (getAndIncrement() == 0) {
                m150060e();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173545k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173545k = true;
            this.f173544j.dispose();
            this.f173539d.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150060e() {
            Observer observer = this.f173537b;
            AtomicInteger atomicInteger = this.f173540f;
            AtomicReference atomicReference = this.f173543i;
            int iAddAndGet = 1;
            while (!this.f173545k) {
                if (!this.f173538c && this.f173541g.get() != null) {
                    Throwable thM150437b = this.f173541g.m150437b();
                    m150058b();
                    observer.onError(thM150437b);
                    return;
                }
                boolean z2 = atomicInteger.get() == 0;
                SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) atomicReference.get();
                Object objPoll = spscLinkedArrayQueue != null ? spscLinkedArrayQueue.poll() : null;
                boolean z3 = objPoll == null;
                if (z2 && z3) {
                    Throwable thM150437b2 = this.f173541g.m150437b();
                    if (thM150437b2 != null) {
                        observer.onError(thM150437b2);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    observer.onNext(objPoll);
                }
            }
            m150058b();
        }

        /* JADX INFO: renamed from: f */
        SpscLinkedArrayQueue m150061f() {
            SpscLinkedArrayQueue spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue spscLinkedArrayQueue2 = (SpscLinkedArrayQueue) this.f173543i.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.m149400g());
            } while (!AbstractC0565k.m3758a(this.f173543i, null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        /* JADX INFO: renamed from: g */
        void m150062g(InnerObserver innerObserver) {
            this.f173539d.mo149457b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z2 = this.f173540f.decrementAndGet() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f173543i.get();
                    if (!z2 || (spscLinkedArrayQueue != null && !spscLinkedArrayQueue.isEmpty())) {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        m150060e();
                        return;
                    } else {
                        Throwable thM150437b = this.f173541g.m150437b();
                        if (thM150437b != null) {
                            this.f173537b.onError(thM150437b);
                            return;
                        } else {
                            this.f173537b.onComplete();
                            return;
                        }
                    }
                }
            }
            this.f173540f.decrementAndGet();
            m150059c();
        }

        /* JADX INFO: renamed from: i */
        void m150063i(InnerObserver innerObserver, Throwable th) {
            this.f173539d.mo149457b(innerObserver);
            if (!this.f173541g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173538c) {
                this.f173544j.dispose();
                this.f173539d.dispose();
            }
            this.f173540f.decrementAndGet();
            m150059c();
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: j */
        void m150064j(InnerObserver innerObserver, Object obj) {
            SpscLinkedArrayQueue spscLinkedArrayQueueM150061f;
            this.f173539d.mo149457b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.f173537b.onNext(obj);
                    boolean z2 = this.f173540f.decrementAndGet() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f173543i.get();
                    if (z2 && (spscLinkedArrayQueue == null || spscLinkedArrayQueue.isEmpty())) {
                        Throwable thM150437b = this.f173541g.m150437b();
                        if (thM150437b != null) {
                            this.f173537b.onError(thM150437b);
                            return;
                        } else {
                            this.f173537b.onComplete();
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    spscLinkedArrayQueueM150061f = m150061f();
                    synchronized (spscLinkedArrayQueueM150061f) {
                        spscLinkedArrayQueueM150061f.offer(obj);
                    }
                    this.f173540f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                spscLinkedArrayQueueM150061f = m150061f();
                synchronized (spscLinkedArrayQueueM150061f) {
                    spscLinkedArrayQueueM150061f.offer(obj);
                    this.f173540f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            m150060e();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173540f.decrementAndGet();
            m150059c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173540f.decrementAndGet();
            if (!this.f173541g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173538c) {
                this.f173539d.dispose();
            }
            m150059c();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f173542h.apply(obj), "The mapper returned a null MaybeSource");
                this.f173540f.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.f173545k || !this.f173539d.mo149458c(innerObserver)) {
                    return;
                }
                maybeSource.mo149385b(innerObserver);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173544j.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new FlatMapMaybeObserver(observer, this.f173535c, this.f173536d));
    }
}
