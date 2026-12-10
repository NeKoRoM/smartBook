package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Notification;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes5.dex */
public final class BlockingFlowableLatest<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final Publisher f171017b;

    /* JADX INFO: loaded from: classes.dex */
    static final class LatestSubscriberIterator<T> extends DisposableSubscriber<Notification<T>> implements Iterator<T> {

        /* JADX INFO: renamed from: c */
        final Semaphore f171018c = new Semaphore(0);

        /* JADX INFO: renamed from: d */
        final AtomicReference f171019d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        Notification f171020f;

        LatestSubscriberIterator() {
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification notification) {
            if (this.f171019d.getAndSet(notification) == null) {
                this.f171018c.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Notification notification = this.f171020f;
            if (notification != null && notification.m149396g()) {
                throw ExceptionHelper.m150459e(this.f171020f.m149393d());
            }
            Notification notification2 = this.f171020f;
            if ((notification2 == null || notification2.m149397h()) && this.f171020f == null) {
                try {
                    BlockingHelper.m150444a();
                    this.f171018c.acquire();
                    Notification notification3 = (Notification) this.f171019d.getAndSet(null);
                    this.f171020f = notification3;
                    if (notification3.m149396g()) {
                        throw ExceptionHelper.m150459e(notification3.m149393d());
                    }
                } catch (InterruptedException e3) {
                    dispose();
                    this.f171020f = Notification.m149391b(e3);
                    throw ExceptionHelper.m150459e(e3);
                }
            }
            return this.f171020f.m149397h();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext() || !this.f171020f.m149397h()) {
                throw new NoSuchElementException();
            }
            Object objM149394e = this.f171020f.m149394e();
            this.f171020f = null;
            return objM149394e;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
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
        LatestSubscriberIterator latestSubscriberIterator = new LatestSubscriberIterator();
        Flowable.m149362g(this.f171017b).m149368j().m149379v(latestSubscriberIterator);
        return latestSubscriberIterator;
    }
}
