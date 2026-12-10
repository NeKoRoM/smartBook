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
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBufferExactBoundary<T, U extends Collection<? super T>, B> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f173204c;

    /* JADX INFO: renamed from: d */
    final Callable f173205d;

    /* JADX INFO: loaded from: classes7.dex */
    static final class BufferBoundaryObserver<T, U extends Collection<? super T>, B> extends DisposableObserver<B> {

        /* JADX INFO: renamed from: c */
        final BufferExactBoundaryObserver f173206c;

        BufferBoundaryObserver(BufferExactBoundaryObserver bufferExactBoundaryObserver) {
            this.f173206c = bufferExactBoundaryObserver;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173206c.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173206c.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173206c.m150011l();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class BufferExactBoundaryObserver<T, U extends Collection<? super T>, B> extends QueueDrainObserver<T, U, U> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: i */
        final Callable f173207i;

        /* JADX INFO: renamed from: j */
        final ObservableSource f173208j;

        /* JADX INFO: renamed from: k */
        Disposable f173209k;

        /* JADX INFO: renamed from: l */
        Disposable f173210l;

        /* JADX INFO: renamed from: m */
        Collection f173211m;

        BufferExactBoundaryObserver(Observer observer, Callable callable, ObservableSource observableSource) {
            super(observer, new MpscLinkedQueue());
            this.f173207i = callable;
            this.f173208j = observableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173209k, disposable)) {
                this.f173209k = disposable;
                try {
                    this.f173211m = (Collection) ObjectHelper.m149532d(this.f173207i.call(), "The buffer supplied is null");
                    BufferBoundaryObserver bufferBoundaryObserver = new BufferBoundaryObserver(this);
                    this.f173210l = bufferBoundaryObserver;
                    this.f170807c.mo104236a(this);
                    if (this.f170809f) {
                        return;
                    }
                    this.f173208j.mo149407b(bufferBoundaryObserver);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f170809f = true;
                    disposable.dispose();
                    EmptyDisposable.m149500n(th, this.f170807c);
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
            this.f173210l.dispose();
            this.f173209k.dispose();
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
        void m150011l() {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f173207i.call(), "The buffer supplied is null");
                synchronized (this) {
                    try {
                        Collection collection2 = this.f173211m;
                        if (collection2 == null) {
                            return;
                        }
                        this.f173211m = collection;
                        m149558i(collection2, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                dispose();
                this.f170807c.onError(th2);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            synchronized (this) {
                try {
                    Collection collection = this.f173211m;
                    if (collection == null) {
                        return;
                    }
                    this.f173211m = null;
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
                    Collection collection = this.f173211m;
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
        this.f173099b.mo149407b(new BufferExactBoundaryObserver(new SerializedObserver(observer), this.f173205d, this.f173204c));
    }
}
