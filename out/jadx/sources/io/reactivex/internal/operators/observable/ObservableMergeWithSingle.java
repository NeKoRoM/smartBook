package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableMergeWithSingle<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final SingleSource f173757c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173758b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f173759c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final OtherObserver f173760d = new OtherObserver(this);

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173761f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        volatile SimplePlainQueue f173762g;

        /* JADX INFO: renamed from: h */
        Object f173763h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173764i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173765j;

        /* JADX INFO: renamed from: k */
        volatile int f173766k;

        /* JADX INFO: loaded from: classes8.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

            /* JADX INFO: renamed from: b */
            final MergeWithObserver f173767b;

            OtherObserver(MergeWithObserver mergeWithObserver) {
                this.f173767b = mergeWithObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f173767b.m150121f(th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f173767b.m150122g(obj);
            }
        }

        MergeWithObserver(Observer observer) {
            this.f173758b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f173759c, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150118b() {
            if (getAndIncrement() == 0) {
                m150119c();
            }
        }

        /* JADX INFO: renamed from: c */
        void m150119c() {
            Observer observer = this.f173758b;
            int iAddAndGet = 1;
            while (!this.f173764i) {
                if (this.f173761f.get() != null) {
                    this.f173763h = null;
                    this.f173762g = null;
                    observer.onError(this.f173761f.m150437b());
                    return;
                }
                int i3 = this.f173766k;
                if (i3 == 1) {
                    Object obj = this.f173763h;
                    this.f173763h = null;
                    this.f173766k = 2;
                    observer.onNext(obj);
                    i3 = 2;
                }
                boolean z2 = this.f173765j;
                SimplePlainQueue simplePlainQueue = this.f173762g;
                Object objPoll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                boolean z3 = objPoll == null;
                if (z2 && z3 && i3 == 2) {
                    this.f173762g = null;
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
            this.f173763h = null;
            this.f173762g = null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f173759c.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173764i = true;
            DisposableHelper.m149487a(this.f173759c);
            DisposableHelper.m149487a(this.f173760d);
            if (getAndIncrement() == 0) {
                this.f173762g = null;
                this.f173763h = null;
            }
        }

        /* JADX INFO: renamed from: e */
        SimplePlainQueue m150120e() {
            SimplePlainQueue simplePlainQueue = this.f173762g;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.m149400g());
            this.f173762g = spscLinkedArrayQueue;
            return spscLinkedArrayQueue;
        }

        /* JADX INFO: renamed from: f */
        void m150121f(Throwable th) {
            if (!this.f173761f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f173759c);
                m150118b();
            }
        }

        /* JADX INFO: renamed from: g */
        void m150122g(Object obj) {
            if (compareAndSet(0, 1)) {
                this.f173758b.onNext(obj);
                this.f173766k = 2;
            } else {
                this.f173763h = obj;
                this.f173766k = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m150119c();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173765j = true;
            m150118b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173761f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f173760d);
                m150118b();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (compareAndSet(0, 1)) {
                this.f173758b.onNext(obj);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m150120e().offer(obj);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m150119c();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.mo104236a(mergeWithObserver);
        this.f173099b.mo149407b(mergeWithObserver);
        this.f173757c.mo149440b(mergeWithObserver.f173760d);
    }
}
