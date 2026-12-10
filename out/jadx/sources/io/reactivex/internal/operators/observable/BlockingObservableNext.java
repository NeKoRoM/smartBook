package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes13.dex */
public final class BlockingObservableNext<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173116b;

    /* JADX INFO: loaded from: classes10.dex */
    static final class NextIterator<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        private final NextObserver f173117b;

        /* JADX INFO: renamed from: c */
        private final ObservableSource f173118c;

        /* JADX INFO: renamed from: d */
        private Object f173119d;

        /* JADX INFO: renamed from: f */
        private boolean f173120f = true;

        /* JADX INFO: renamed from: g */
        private boolean f173121g = true;

        /* JADX INFO: renamed from: h */
        private Throwable f173122h;

        /* JADX INFO: renamed from: i */
        private boolean f173123i;

        NextIterator(ObservableSource observableSource, NextObserver nextObserver) {
            this.f173118c = observableSource;
            this.f173117b = nextObserver;
        }

        /* JADX INFO: renamed from: a */
        private boolean m149994a() {
            if (!this.f173123i) {
                this.f173123i = true;
                this.f173117b.m149996e();
                new ObservableMaterialize(this.f173118c).mo149407b(this.f173117b);
            }
            try {
                Notification notificationM149997f = this.f173117b.m149997f();
                if (notificationM149997f.m149397h()) {
                    this.f173121g = false;
                    this.f173119d = notificationM149997f.m149394e();
                    return true;
                }
                this.f173120f = false;
                if (notificationM149997f.m149395f()) {
                    return false;
                }
                Throwable thM149393d = notificationM149997f.m149393d();
                this.f173122h = thM149393d;
                throw ExceptionHelper.m150459e(thM149393d);
            } catch (InterruptedException e3) {
                this.f173117b.dispose();
                this.f173122h = e3;
                throw ExceptionHelper.m150459e(e3);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f173122h;
            if (th != null) {
                throw ExceptionHelper.m150459e(th);
            }
            if (this.f173120f) {
                return !this.f173121g || m149994a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            Throwable th = this.f173122h;
            if (th != null) {
                throw ExceptionHelper.m150459e(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f173121g = true;
            return this.f173119d;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class NextObserver<T> extends DisposableObserver<Notification<T>> {

        /* JADX INFO: renamed from: c */
        private final BlockingQueue f173124c = new ArrayBlockingQueue(1);

        /* JADX INFO: renamed from: d */
        final AtomicInteger f173125d = new AtomicInteger();

        NextObserver() {
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(Notification notification) {
            if (this.f173125d.getAndSet(0) == 1 || !notification.m149397h()) {
                while (!this.f173124c.offer(notification)) {
                    Notification notification2 = (Notification) this.f173124c.poll();
                    if (notification2 != null && !notification2.m149397h()) {
                        notification = notification2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        void m149996e() {
            this.f173125d.set(1);
        }

        /* JADX INFO: renamed from: f */
        public Notification m149997f() {
            m149996e();
            BlockingHelper.m150444a();
            return (Notification) this.f173124c.take();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            RxJavaPlugins.m150538s(th);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new NextIterator(this.f173116b, new NextObserver());
    }
}
