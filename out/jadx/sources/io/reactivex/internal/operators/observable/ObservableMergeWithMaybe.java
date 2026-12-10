package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableMergeWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final MaybeSource f173746c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173747b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f173748c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final OtherObserver f173749d = new OtherObserver(this);

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173750f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        volatile SimplePlainQueue f173751g;

        /* JADX INFO: renamed from: h */
        Object f173752h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173753i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173754j;

        /* JADX INFO: renamed from: k */
        volatile int f173755k;

        /* JADX INFO: loaded from: classes11.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

            /* JADX INFO: renamed from: b */
            final MergeWithObserver f173756b;

            OtherObserver(MergeWithObserver mergeWithObserver) {
                this.f173756b = mergeWithObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f173756b.m150115f();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f173756b.m150116g(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f173756b.m150117i(obj);
            }
        }

        MergeWithObserver(Observer observer) {
            this.f173747b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f173748c, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150112b() {
            if (getAndIncrement() == 0) {
                m150113c();
            }
        }

        /* JADX INFO: renamed from: c */
        void m150113c() {
            Observer observer = this.f173747b;
            int iAddAndGet = 1;
            while (!this.f173753i) {
                if (this.f173750f.get() != null) {
                    this.f173752h = null;
                    this.f173751g = null;
                    observer.onError(this.f173750f.m150437b());
                    return;
                }
                int i3 = this.f173755k;
                if (i3 == 1) {
                    Object obj = this.f173752h;
                    this.f173752h = null;
                    this.f173755k = 2;
                    observer.onNext(obj);
                    i3 = 2;
                }
                boolean z2 = this.f173754j;
                SimplePlainQueue simplePlainQueue = this.f173751g;
                Object objPoll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                boolean z3 = objPoll == null;
                if (z2 && z3 && i3 == 2) {
                    this.f173751g = null;
                    observer.onComplete();
                    return;
                } else if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    observer.onNext(objPoll);
                }
            }
            this.f173752h = null;
            this.f173751g = null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f173748c.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173753i = true;
            DisposableHelper.m149487a(this.f173748c);
            DisposableHelper.m149487a(this.f173749d);
            if (getAndIncrement() == 0) {
                this.f173751g = null;
                this.f173752h = null;
            }
        }

        /* JADX INFO: renamed from: e */
        SimplePlainQueue m150114e() {
            SimplePlainQueue simplePlainQueue = this.f173751g;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.m149400g());
            this.f173751g = spscLinkedArrayQueue;
            return spscLinkedArrayQueue;
        }

        /* JADX INFO: renamed from: f */
        void m150115f() {
            this.f173755k = 2;
            m150112b();
        }

        /* JADX INFO: renamed from: g */
        void m150116g(Throwable th) {
            if (!this.f173750f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f173748c);
                m150112b();
            }
        }

        /* JADX INFO: renamed from: i */
        void m150117i(Object obj) {
            if (compareAndSet(0, 1)) {
                this.f173747b.onNext(obj);
                this.f173755k = 2;
            } else {
                this.f173752h = obj;
                this.f173755k = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m150113c();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173754j = true;
            m150112b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173750f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f173749d);
                m150112b();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (compareAndSet(0, 1)) {
                this.f173747b.onNext(obj);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m150114e().offer(obj);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m150113c();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.mo104236a(mergeWithObserver);
        this.f173099b.mo149407b(mergeWithObserver);
        this.f173746c.mo149385b(mergeWithObserver.f173749d);
    }
}
