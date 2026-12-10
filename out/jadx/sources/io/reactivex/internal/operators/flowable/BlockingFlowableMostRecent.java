package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subscribers.DefaultSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public final class BlockingFlowableMostRecent<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f171021b;

    /* JADX INFO: renamed from: c */
    final Object f171022c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class MostRecentSubscriber<T> extends DefaultSubscriber<T> {

        /* JADX INFO: renamed from: c */
        volatile Object f171023c;

        /* JADX INFO: loaded from: classes4.dex */
        final class Iterator implements java.util.Iterator<T> {

            /* JADX INFO: renamed from: b */
            private Object f171024b;

            Iterator() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                Object obj = MostRecentSubscriber.this.f171023c;
                this.f171024b = obj;
                return !NotificationLite.m150479m(obj);
            }

            @Override // java.util.Iterator
            public Object next() {
                try {
                    if (this.f171024b == null) {
                        this.f171024b = MostRecentSubscriber.this.f171023c;
                    }
                    if (NotificationLite.m150479m(this.f171024b)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.m150480n(this.f171024b)) {
                        throw ExceptionHelper.m150459e(NotificationLite.m150477j(this.f171024b));
                    }
                    Object objM150478k = NotificationLite.m150478k(this.f171024b);
                    this.f171024b = null;
                    return objM150478k;
                } catch (Throwable th) {
                    this.f171024b = null;
                    throw th;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        MostRecentSubscriber(Object obj) {
            this.f171023c = NotificationLite.m150481p(obj);
        }

        /* JADX INFO: renamed from: c */
        public Iterator m149584c() {
            return new Iterator();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171023c = NotificationLite.m150474e();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171023c = NotificationLite.m150476i(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171023c = NotificationLite.m150481p(obj);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        MostRecentSubscriber mostRecentSubscriber = new MostRecentSubscriber(this.f171022c);
        this.f171021b.m149379v(mostRecentSubscriber);
        return mostRecentSubscriber.m149584c();
    }
}
