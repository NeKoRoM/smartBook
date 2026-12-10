package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class BlockingObservableLatest<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173107b;

    /* JADX INFO: loaded from: classes.dex */
    static final class BlockingObservableLatestIterator<T> extends DisposableObserver<Notification<T>> implements Iterator<T> {

        /* JADX INFO: renamed from: c */
        Notification f173108c;

        /* JADX INFO: renamed from: d */
        final Semaphore f173109d = new Semaphore(0);

        /* JADX INFO: renamed from: f */
        final AtomicReference f173110f = new AtomicReference();

        BlockingObservableLatestIterator() {
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification notification) {
            if (this.f173110f.getAndSet(notification) == null) {
                this.f173109d.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Notification notification = this.f173108c;
            if (notification != null && notification.m149396g()) {
                throw ExceptionHelper.m150459e(this.f173108c.m149393d());
            }
            if (this.f173108c == null) {
                try {
                    BlockingHelper.m150444a();
                    this.f173109d.acquire();
                    Notification notification2 = (Notification) this.f173110f.getAndSet(null);
                    this.f173108c = notification2;
                    if (notification2.m149396g()) {
                        throw ExceptionHelper.m150459e(notification2.m149393d());
                    }
                } catch (InterruptedException e3) {
                    dispose();
                    this.f173108c = Notification.m149391b(e3);
                    throw ExceptionHelper.m150459e(e3);
                }
            }
            return this.f173108c.m149397h();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objM149394e = this.f173108c.m149394e();
            this.f173108c = null;
            return objM149394e;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            RxJavaPlugins.m150538s(th);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        BlockingObservableLatestIterator blockingObservableLatestIterator = new BlockingObservableLatestIterator();
        Observable.m149398D(this.f173107b).m149416p().mo149407b(blockingObservableLatestIterator);
        return blockingObservableLatestIterator;
    }
}
