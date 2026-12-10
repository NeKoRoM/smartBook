package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableFlatMapSingle<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f173547c;

    /* JADX INFO: renamed from: d */
    final boolean f173548d;

    /* JADX INFO: loaded from: classes2.dex */
    static final class FlatMapSingleObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173549b;

        /* JADX INFO: renamed from: c */
        final boolean f173550c;

        /* JADX INFO: renamed from: h */
        final Function f173554h;

        /* JADX INFO: renamed from: j */
        Disposable f173556j;

        /* JADX INFO: renamed from: k */
        volatile boolean f173557k;

        /* JADX INFO: renamed from: d */
        final CompositeDisposable f173551d = new CompositeDisposable();

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f173553g = new AtomicThrowable();

        /* JADX INFO: renamed from: f */
        final AtomicInteger f173552f = new AtomicInteger(1);

        /* JADX INFO: renamed from: i */
        final AtomicReference f173555i = new AtomicReference();

        /* JADX INFO: loaded from: classes3.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements SingleObserver<R>, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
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

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                FlatMapSingleObserver.this.m150069g(this, th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                FlatMapSingleObserver.this.m150070i(this, obj);
            }
        }

        FlatMapSingleObserver(Observer observer, Function function, boolean z2) {
            this.f173549b = observer;
            this.f173554h = function;
            this.f173550c = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173556j, disposable)) {
                this.f173556j = disposable;
                this.f173549b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150065b() {
            SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f173555i.get();
            if (spscLinkedArrayQueue != null) {
                spscLinkedArrayQueue.clear();
            }
        }

        /* JADX INFO: renamed from: c */
        void m150066c() {
            if (getAndIncrement() == 0) {
                m150067e();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173557k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173557k = true;
            this.f173556j.dispose();
            this.f173551d.dispose();
        }

        /* JADX INFO: renamed from: e */
        void m150067e() {
            Observer observer = this.f173549b;
            AtomicInteger atomicInteger = this.f173552f;
            AtomicReference atomicReference = this.f173555i;
            int iAddAndGet = 1;
            while (!this.f173557k) {
                if (!this.f173550c && this.f173553g.get() != null) {
                    Throwable thM150437b = this.f173553g.m150437b();
                    m150065b();
                    observer.onError(thM150437b);
                    return;
                }
                boolean z2 = atomicInteger.get() == 0;
                SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) atomicReference.get();
                Object objPoll = spscLinkedArrayQueue != null ? spscLinkedArrayQueue.poll() : null;
                boolean z3 = objPoll == null;
                if (z2 && z3) {
                    Throwable thM150437b2 = this.f173553g.m150437b();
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
            m150065b();
        }

        /* JADX INFO: renamed from: f */
        SpscLinkedArrayQueue m150068f() {
            SpscLinkedArrayQueue spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue spscLinkedArrayQueue2 = (SpscLinkedArrayQueue) this.f173555i.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.m149400g());
            } while (!AbstractC0565k.m3758a(this.f173555i, null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        /* JADX INFO: renamed from: g */
        void m150069g(InnerObserver innerObserver, Throwable th) {
            this.f173551d.mo149457b(innerObserver);
            if (!this.f173553g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173550c) {
                this.f173556j.dispose();
                this.f173551d.dispose();
            }
            this.f173552f.decrementAndGet();
            m150066c();
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: i */
        void m150070i(InnerObserver innerObserver, Object obj) {
            SpscLinkedArrayQueue spscLinkedArrayQueueM150068f;
            this.f173551d.mo149457b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.f173549b.onNext(obj);
                    boolean z2 = this.f173552f.decrementAndGet() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f173555i.get();
                    if (z2 && (spscLinkedArrayQueue == null || spscLinkedArrayQueue.isEmpty())) {
                        Throwable thM150437b = this.f173553g.m150437b();
                        if (thM150437b != null) {
                            this.f173549b.onError(thM150437b);
                            return;
                        } else {
                            this.f173549b.onComplete();
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    spscLinkedArrayQueueM150068f = m150068f();
                    synchronized (spscLinkedArrayQueueM150068f) {
                        spscLinkedArrayQueueM150068f.offer(obj);
                    }
                    this.f173552f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                spscLinkedArrayQueueM150068f = m150068f();
                synchronized (spscLinkedArrayQueueM150068f) {
                    spscLinkedArrayQueueM150068f.offer(obj);
                    this.f173552f.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            m150067e();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173552f.decrementAndGet();
            m150066c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173552f.decrementAndGet();
            if (!this.f173553g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173550c) {
                this.f173551d.dispose();
            }
            m150066c();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f173554h.apply(obj), "The mapper returned a null SingleSource");
                this.f173552f.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.f173557k || !this.f173551d.mo149458c(innerObserver)) {
                    return;
                }
                singleSource.mo149440b(innerObserver);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173556j.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new FlatMapSingleObserver(observer, this.f173547c, this.f173548d));
    }
}
