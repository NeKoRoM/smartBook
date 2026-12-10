package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DefaultObserver;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes14.dex */
public final class BlockingObservableMostRecent<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173111b;

    /* JADX INFO: renamed from: c */
    final Object f173112c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class MostRecentObserver<T> extends DefaultObserver<T> {

        /* JADX INFO: renamed from: c */
        volatile Object f173113c;

        /* JADX INFO: loaded from: classes4.dex */
        final class Iterator implements java.util.Iterator<T> {

            /* JADX INFO: renamed from: b */
            private Object f173114b;

            Iterator() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                Object obj = MostRecentObserver.this.f173113c;
                this.f173114b = obj;
                return !NotificationLite.m150479m(obj);
            }

            @Override // java.util.Iterator
            public Object next() {
                try {
                    if (this.f173114b == null) {
                        this.f173114b = MostRecentObserver.this.f173113c;
                    }
                    if (NotificationLite.m150479m(this.f173114b)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.m150480n(this.f173114b)) {
                        throw ExceptionHelper.m150459e(NotificationLite.m150477j(this.f173114b));
                    }
                    Object objM150478k = NotificationLite.m150478k(this.f173114b);
                    this.f173114b = null;
                    return objM150478k;
                } catch (Throwable th) {
                    this.f173114b = null;
                    throw th;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        MostRecentObserver(Object obj) {
            this.f173113c = NotificationLite.m150481p(obj);
        }

        /* JADX INFO: renamed from: c */
        public Iterator m149993c() {
            return new Iterator();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173113c = NotificationLite.m150474e();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173113c = NotificationLite.m150476i(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173113c = NotificationLite.m150481p(obj);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        MostRecentObserver mostRecentObserver = new MostRecentObserver(this.f173112c);
        this.f173111b.mo149407b(mostRecentObserver);
        return mostRecentObserver.m149993c();
    }
}
