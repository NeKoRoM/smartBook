package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableRefCount<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final ConnectableObservable f173849b;

    /* JADX INFO: renamed from: c */
    final int f173850c;

    /* JADX INFO: renamed from: d */
    final long f173851d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f173852f;

    /* JADX INFO: renamed from: g */
    final Scheduler f173853g;

    /* JADX INFO: renamed from: h */
    RefConnection f173854h;

    /* JADX INFO: loaded from: classes10.dex */
    static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {

        /* JADX INFO: renamed from: b */
        final ObservableRefCount f173855b;

        /* JADX INFO: renamed from: c */
        Disposable f173856c;

        /* JADX INFO: renamed from: d */
        long f173857d;

        /* JADX INFO: renamed from: f */
        boolean f173858f;

        /* JADX INFO: renamed from: g */
        boolean f173859g;

        RefConnection(ObservableRefCount observableRefCount) {
            this.f173855b = observableRefCount;
        }

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
            synchronized (this.f173855b) {
                try {
                    if (this.f173859g) {
                        ((ResettableConnectable) this.f173855b.f173849b).mo149504c(disposable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f173855b.m150140J(this);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class RefCountObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173860b;

        /* JADX INFO: renamed from: c */
        final ObservableRefCount f173861c;

        /* JADX INFO: renamed from: d */
        final RefConnection f173862d;

        /* JADX INFO: renamed from: f */
        Disposable f173863f;

        RefCountObserver(Observer observer, ObservableRefCount observableRefCount, RefConnection refConnection) {
            this.f173860b = observer;
            this.f173861c = observableRefCount;
            this.f173862d = refConnection;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173863f, disposable)) {
                this.f173863f = disposable;
                this.f173860b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173863f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173863f.dispose();
            if (compareAndSet(false, true)) {
                this.f173861c.m150136F(this.f173862d);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f173861c.m150139I(this.f173862d);
                this.f173860b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173861c.m150139I(this.f173862d);
                this.f173860b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173860b.onNext(obj);
        }
    }

    /* JADX INFO: renamed from: F */
    void m150136F(RefConnection refConnection) {
        synchronized (this) {
            try {
                RefConnection refConnection2 = this.f173854h;
                if (refConnection2 != null && refConnection2 == refConnection) {
                    long j3 = refConnection.f173857d - 1;
                    refConnection.f173857d = j3;
                    if (j3 == 0 && refConnection.f173858f) {
                        if (this.f173851d == 0) {
                            m150140J(refConnection);
                            return;
                        }
                        SequentialDisposable sequentialDisposable = new SequentialDisposable();
                        refConnection.f173856c = sequentialDisposable;
                        sequentialDisposable.m149505a(this.f173853g.mo149433g(refConnection, this.f173851d, this.f173852f));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    void m150137G(RefConnection refConnection) {
        Disposable disposable = refConnection.f173856c;
        if (disposable != null) {
            disposable.dispose();
            refConnection.f173856c = null;
        }
    }

    /* JADX INFO: renamed from: H */
    void m150138H(RefConnection refConnection) {
        ObservableSource observableSource = this.f173849b;
        if (observableSource instanceof Disposable) {
            ((Disposable) observableSource).dispose();
        } else if (observableSource instanceof ResettableConnectable) {
            ((ResettableConnectable) observableSource).mo149504c(refConnection.get());
        }
    }

    /* JADX INFO: renamed from: I */
    void m150139I(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (this.f173849b instanceof ObservablePublishClassic) {
                    RefConnection refConnection2 = this.f173854h;
                    if (refConnection2 != null && refConnection2 == refConnection) {
                        this.f173854h = null;
                        m150137G(refConnection);
                    }
                    long j3 = refConnection.f173857d - 1;
                    refConnection.f173857d = j3;
                    if (j3 == 0) {
                        m150138H(refConnection);
                    }
                } else {
                    RefConnection refConnection3 = this.f173854h;
                    if (refConnection3 != null && refConnection3 == refConnection) {
                        m150137G(refConnection);
                        long j4 = refConnection.f173857d - 1;
                        refConnection.f173857d = j4;
                        if (j4 == 0) {
                            this.f173854h = null;
                            m150138H(refConnection);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    void m150140J(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (refConnection.f173857d == 0 && refConnection == this.f173854h) {
                    this.f173854h = null;
                    Disposable disposable = refConnection.get();
                    DisposableHelper.m149487a(refConnection);
                    ObservableSource observableSource = this.f173849b;
                    if (observableSource instanceof Disposable) {
                        ((Disposable) observableSource).dispose();
                    } else if (observableSource instanceof ResettableConnectable) {
                        if (disposable == null) {
                            refConnection.f173859g = true;
                        } else {
                            ((ResettableConnectable) observableSource).mo149504c(disposable);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        RefConnection refConnection;
        boolean z2;
        Disposable disposable;
        synchronized (this) {
            try {
                refConnection = this.f173854h;
                if (refConnection == null) {
                    refConnection = new RefConnection(this);
                    this.f173854h = refConnection;
                }
                long j3 = refConnection.f173857d;
                if (j3 == 0 && (disposable = refConnection.f173856c) != null) {
                    disposable.dispose();
                }
                long j4 = j3 + 1;
                refConnection.f173857d = j4;
                if (refConnection.f173858f || j4 != this.f173850c) {
                    z2 = false;
                } else {
                    z2 = true;
                    refConnection.f173858f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f173849b.mo149407b(new RefCountObserver(observer, this, refConnection));
        if (z2) {
            this.f173849b.mo150128G(refConnection);
        }
    }
}
