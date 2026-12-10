package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final Callable f173195c;

    /* JADX INFO: renamed from: d */
    final Callable f173196d;

    /* JADX INFO: loaded from: classes.dex */
    static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {

        /* JADX INFO: renamed from: c */
        final BufferBoundarySupplierObserver f173197c;

        /* JADX INFO: renamed from: d */
        boolean f173198d;

        BufferBoundaryObserver(BufferBoundarySupplierObserver bufferBoundarySupplierObserver) {
            this.f173197c = bufferBoundarySupplierObserver;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173198d) {
                return;
            }
            this.f173198d = true;
            this.f173197c.m150009m();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173198d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173198d = true;
                this.f173197c.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173198d) {
                return;
            }
            this.f173198d = true;
            dispose();
            this.f173197c.m150009m();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class BufferBoundarySupplierObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: i */
        final Callable f173199i;

        /* JADX INFO: renamed from: j */
        final Callable f173200j;

        /* JADX INFO: renamed from: k */
        Disposable f173201k;

        /* JADX INFO: renamed from: l */
        final AtomicReference f173202l;

        /* JADX INFO: renamed from: m */
        Collection f173203m;

        BufferBoundarySupplierObserver(Observer observer, Callable callable, Callable callable2) {
            super(observer, new MpscLinkedQueue());
            this.f173202l = new AtomicReference();
            this.f173199i = callable;
            this.f173200j = callable2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173201k, disposable)) {
                this.f173201k = disposable;
                Observer observer = this.f170807c;
                try {
                    this.f173203m = (Collection) ObjectHelper.m149532d(this.f173199i.call(), "The buffer supplied is null");
                    try {
                        ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173200j.call(), "The boundary ObservableSource supplied is null");
                        BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                        this.f173202l.set(bufferBoundaryObserver);
                        observer.mo104236a(this);
                        if (this.f170809f) {
                            return;
                        }
                        observableSource.mo149407b(bufferBoundaryObserver);
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f170809f = true;
                        disposable.dispose();
                        EmptyDisposable.m149500n(th, observer);
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    this.f170809f = true;
                    disposable.dispose();
                    EmptyDisposable.m149500n(th2, observer);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170809f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f170809f) {
                return;
            }
            this.f170809f = true;
            this.f173201k.dispose();
            m150008l();
            if (m149554e()) {
                this.f170808d.clear();
            }
        }

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo149556g(Observer observer, Collection collection) {
            this.f170807c.onNext(collection);
        }

        /* JADX INFO: renamed from: l */
        void m150008l() {
            DisposableHelper.m149487a(this.f173202l);
        }

        /* JADX INFO: renamed from: m */
        void m150009m() {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f173199i.call(), "The buffer supplied is null");
                try {
                    ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173200j.call(), "The boundary ObservableSource supplied is null");
                    BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                    if (DisposableHelper.m149489c(this.f173202l, bufferBoundaryObserver)) {
                        synchronized (this) {
                            try {
                                Collection collection2 = this.f173203m;
                                if (collection2 == null) {
                                    return;
                                }
                                this.f173203m = collection;
                                observableSource.mo149407b(bufferBoundaryObserver);
                                m149558i(collection2, false, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    this.f170809f = true;
                    this.f173201k.dispose();
                    this.f170807c.onError(th2);
                }
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                dispose();
                this.f170807c.onError(th3);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            synchronized (this) {
                try {
                    Collection collection = this.f173203m;
                    if (collection == null) {
                        return;
                    }
                    this.f173203m = null;
                    this.f170808d.offer(collection);
                    this.f170810g = true;
                    if (m149554e()) {
                        QueueDrainHelper.m150494d(this.f170808d, this.f170807c, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            dispose();
            this.f170807c.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f173203m;
                    if (collection == null) {
                        return;
                    }
                    collection.add(obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new BufferBoundarySupplierObserver(new SerializedObserver(observer), this.f173196d, this.f173195c));
    }
}
