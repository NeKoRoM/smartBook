package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Notification;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes9.dex */
public final class BlockingFlowableNext<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final Publisher f171026b;

    /* JADX INFO: loaded from: classes14.dex */
    static final class NextIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        private final NextSubscriber f171027b;

        /* JADX INFO: renamed from: c */
        private final Publisher f171028c;

        /* JADX INFO: renamed from: d */
        private Object f171029d;

        /* JADX INFO: renamed from: f */
        private boolean f171030f = true;

        /* JADX INFO: renamed from: g */
        private boolean f171031g = true;

        /* JADX INFO: renamed from: h */
        private Throwable f171032h;

        /* JADX INFO: renamed from: i */
        private boolean f171033i;

        NextIterator(Publisher publisher, NextSubscriber nextSubscriber) {
            this.f171028c = publisher;
            this.f171027b = nextSubscriber;
        }

        /* JADX INFO: renamed from: a */
        private boolean m149585a() {
            try {
                if (!this.f171033i) {
                    this.f171033i = true;
                    this.f171027b.m149587f();
                    Flowable.m149362g(this.f171028c).m149368j().m149379v(this.f171027b);
                }
                Notification notificationM149588g = this.f171027b.m149588g();
                if (notificationM149588g.m149397h()) {
                    this.f171031g = false;
                    this.f171029d = notificationM149588g.m149394e();
                    return true;
                }
                this.f171030f = false;
                if (notificationM149588g.m149395f()) {
                    return false;
                }
                if (!notificationM149588g.m149396g()) {
                    throw new IllegalStateException("Should not reach here");
                }
                Throwable thM149393d = notificationM149588g.m149393d();
                this.f171032h = thM149393d;
                throw ExceptionHelper.m150459e(thM149393d);
            } catch (InterruptedException e3) {
                this.f171027b.dispose();
                this.f171032h = e3;
                throw ExceptionHelper.m150459e(e3);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f171032h;
            if (th != null) {
                throw ExceptionHelper.m150459e(th);
            }
            if (this.f171030f) {
                return !this.f171031g || m149585a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            Throwable th = this.f171032h;
            if (th != null) {
                throw ExceptionHelper.m150459e(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f171031g = true;
            return this.f171029d;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class NextSubscriber<T> extends DisposableSubscriber<Notification<T>> {

        /* JADX INFO: renamed from: c */
        private final BlockingQueue f171034c = new ArrayBlockingQueue(1);

        /* JADX INFO: renamed from: d */
        final AtomicInteger f171035d = new AtomicInteger();

        NextSubscriber() {
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification notification) {
            if (this.f171035d.getAndSet(0) == 1 || !notification.m149397h()) {
                while (!this.f171034c.offer(notification)) {
                    Notification notification2 = (Notification) this.f171034c.poll();
                    if (notification2 != null && !notification2.m149397h()) {
                        notification = notification2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: f */
        void m149587f() {
            this.f171035d.set(1);
        }

        /* JADX INFO: renamed from: g */
        public Notification m149588g() {
            m149587f();
            BlockingHelper.m150444a();
            return (Notification) this.f171034c.take();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            RxJavaPlugins.m150538s(th);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new NextIterator(this.f171026b, new NextSubscriber());
    }
}
