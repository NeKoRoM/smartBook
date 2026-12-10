package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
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
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ObservableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final Callable f173177c;

    /* JADX INFO: renamed from: d */
    final ObservableSource f173178d;

    /* JADX INFO: renamed from: f */
    final Function f173179f;

    /* JADX INFO: loaded from: classes5.dex */
    static final class BufferBoundaryObserver<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173180b;

        /* JADX INFO: renamed from: c */
        final Callable f173181c;

        /* JADX INFO: renamed from: d */
        final ObservableSource f173182d;

        /* JADX INFO: renamed from: f */
        final Function f173183f;

        /* JADX INFO: renamed from: j */
        volatile boolean f173187j;

        /* JADX INFO: renamed from: l */
        volatile boolean f173189l;

        /* JADX INFO: renamed from: m */
        long f173190m;

        /* JADX INFO: renamed from: k */
        final SpscLinkedArrayQueue f173188k = new SpscLinkedArrayQueue(Observable.m149400g());

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f173184g = new CompositeDisposable();

        /* JADX INFO: renamed from: h */
        final AtomicReference f173185h = new AtomicReference();

        /* JADX INFO: renamed from: n */
        Map f173191n = new LinkedHashMap();

        /* JADX INFO: renamed from: i */
        final AtomicThrowable f173186i = new AtomicThrowable();

        /* JADX INFO: loaded from: classes4.dex */
        static final class BufferOpenObserver<Open> extends AtomicReference<Disposable> implements Observer<Open>, Disposable {

            /* JADX INFO: renamed from: b */
            final BufferBoundaryObserver f173192b;

            BufferOpenObserver(BufferBoundaryObserver bufferBoundaryObserver) {
                this.f173192b = bufferBoundaryObserver;
            }

            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a */
            public void mo104236a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return get() == DisposableHelper.DISPOSED;
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                lazySet(DisposableHelper.DISPOSED);
                this.f173192b.m150006g(this);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                lazySet(DisposableHelper.DISPOSED);
                this.f173192b.m150002b(this, th);
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                this.f173192b.m150005f(obj);
            }
        }

        BufferBoundaryObserver(Observer observer, ObservableSource observableSource, Function function, Callable callable) {
            this.f173180b = observer;
            this.f173181c = callable;
            this.f173182d = observableSource;
            this.f173183f = function;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149492i(this.f173185h, disposable)) {
                BufferOpenObserver bufferOpenObserver = new BufferOpenObserver(this);
                this.f173184g.mo149458c(bufferOpenObserver);
                this.f173182d.mo149407b(bufferOpenObserver);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150002b(Disposable disposable, Throwable th) {
            DisposableHelper.m149487a(this.f173185h);
            this.f173184g.mo149457b(disposable);
            onError(th);
        }

        /* JADX INFO: renamed from: c */
        void m150003c(BufferCloseObserver bufferCloseObserver, long j3) {
            boolean z2;
            this.f173184g.mo149457b(bufferCloseObserver);
            if (this.f173184g.m149461g() == 0) {
                DisposableHelper.m149487a(this.f173185h);
                z2 = true;
            } else {
                z2 = false;
            }
            synchronized (this) {
                try {
                    Map map = this.f173191n;
                    if (map == null) {
                        return;
                    }
                    this.f173188k.offer(map.remove(Long.valueOf(j3)));
                    if (z2) {
                        this.f173187j = true;
                    }
                    m150004e();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f173185h.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (DisposableHelper.m149487a(this.f173185h)) {
                this.f173189l = true;
                this.f173184g.dispose();
                synchronized (this) {
                    this.f173191n = null;
                }
                if (getAndIncrement() != 0) {
                    this.f173188k.clear();
                }
            }
        }

        /* JADX INFO: renamed from: e */
        void m150004e() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f173180b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f173188k;
            int iAddAndGet = 1;
            while (!this.f173189l) {
                boolean z2 = this.f173187j;
                if (z2 && this.f173186i.get() != null) {
                    spscLinkedArrayQueue.clear();
                    observer.onError(this.f173186i.m150437b());
                    return;
                }
                Collection collection = (Collection) spscLinkedArrayQueue.poll();
                boolean z3 = collection == null;
                if (z2 && z3) {
                    observer.onComplete();
                    return;
                } else if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    observer.onNext(collection);
                }
            }
            spscLinkedArrayQueue.clear();
        }

        /* JADX INFO: renamed from: f */
        void m150005f(Object obj) {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f173181c.call(), "The bufferSupplier returned a null Collection");
                ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173183f.apply(obj), "The bufferClose returned a null ObservableSource");
                long j3 = this.f173190m;
                this.f173190m = 1 + j3;
                synchronized (this) {
                    try {
                        Map map = this.f173191n;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j3), collection);
                        BufferCloseObserver bufferCloseObserver = new BufferCloseObserver(this, j3);
                        this.f173184g.mo149458c(bufferCloseObserver);
                        observableSource.mo149407b(bufferCloseObserver);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                DisposableHelper.m149487a(this.f173185h);
                onError(th2);
            }
        }

        /* JADX INFO: renamed from: g */
        void m150006g(BufferOpenObserver bufferOpenObserver) {
            this.f173184g.mo149457b(bufferOpenObserver);
            if (this.f173184g.m149461g() == 0) {
                DisposableHelper.m149487a(this.f173185h);
                this.f173187j = true;
                m150004e();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173184g.dispose();
            synchronized (this) {
                try {
                    Map map = this.f173191n;
                    if (map == null) {
                        return;
                    }
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        this.f173188k.offer((Collection) it.next());
                    }
                    this.f173191n = null;
                    this.f173187j = true;
                    m150004e();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173186i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f173184g.dispose();
            synchronized (this) {
                this.f173191n = null;
            }
            this.f173187j = true;
            m150004e();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Map map = this.f173191n;
                    if (map == null) {
                        return;
                    }
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class BufferCloseObserver<T, C extends Collection<? super T>> extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final BufferBoundaryObserver f173193b;

        /* JADX INFO: renamed from: c */
        final long f173194c;

        BufferCloseObserver(BufferBoundaryObserver bufferBoundaryObserver, long j3) {
            this.f173193b = bufferBoundaryObserver;
            this.f173194c = j3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                lazySet(disposableHelper);
                this.f173193b.m150003c(this, this.f173194c);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper) {
                RxJavaPlugins.m150538s(th);
            } else {
                lazySet(disposableHelper);
                this.f173193b.m150002b(this, th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable != disposableHelper) {
                lazySet(disposableHelper);
                disposable.dispose();
                this.f173193b.m150003c(this, this.f173194c);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(observer, this.f173178d, this.f173179f, this.f173177c);
        observer.mo104236a(bufferBoundaryObserver);
        this.f173099b.mo149407b(bufferBoundaryObserver);
    }
}
