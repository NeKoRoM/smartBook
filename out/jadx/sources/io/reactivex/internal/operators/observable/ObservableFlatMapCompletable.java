package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class ObservableFlatMapCompletable<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173514c;

    /* JADX INFO: renamed from: d */
    final boolean f173515d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class FlatMapCompletableMainObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173516b;

        /* JADX INFO: renamed from: d */
        final Function f173518d;

        /* JADX INFO: renamed from: f */
        final boolean f173519f;

        /* JADX INFO: renamed from: h */
        Disposable f173521h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173522i;

        /* JADX INFO: renamed from: c */
        final AtomicThrowable f173517c = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f173520g = new CompositeDisposable();

        /* JADX INFO: loaded from: classes14.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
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

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapCompletableMainObserver.this.m150054b(this);
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                FlatMapCompletableMainObserver.this.m150055c(this, th);
            }
        }

        FlatMapCompletableMainObserver(Observer observer, Function function, boolean z2) {
            this.f173516b = observer;
            this.f173518d = function;
            this.f173519f = z2;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173521h, disposable)) {
                this.f173521h = disposable;
                this.f173516b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150054b(InnerObserver innerObserver) {
            this.f173520g.mo149457b(innerObserver);
            onComplete();
        }

        /* JADX INFO: renamed from: c */
        void m150055c(InnerObserver innerObserver, Throwable th) {
            this.f173520g.mo149457b(innerObserver);
            onError(th);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173521h.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173522i = true;
            this.f173521h.dispose();
            this.f173520g.dispose();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return i3 & 2;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thM150437b = this.f173517c.m150437b();
                if (thM150437b != null) {
                    this.f173516b.onError(thM150437b);
                } else {
                    this.f173516b.onComplete();
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173517c.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173519f) {
                if (decrementAndGet() == 0) {
                    this.f173516b.onError(this.f173517c.m150437b());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.f173516b.onError(this.f173517c.m150437b());
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f173518d.apply(obj), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.f173522i || !this.f173520g.mo149458c(innerObserver)) {
                    return;
                }
                completableSource.mo149356b(innerObserver);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173521h.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            return null;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new FlatMapCompletableMainObserver(observer, this.f173514c, this.f173515d));
    }
}
