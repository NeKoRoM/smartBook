package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableMapNotification<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171744d;

    /* JADX INFO: renamed from: f */
    final Function f171745f;

    /* JADX INFO: renamed from: g */
    final Callable f171746g;

    /* JADX INFO: loaded from: classes11.dex */
    static final class MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {

        /* JADX INFO: renamed from: g */
        final Function f171747g;

        /* JADX INFO: renamed from: h */
        final Function f171748h;

        /* JADX INFO: renamed from: i */
        final Callable f171749i;

        MapNotificationSubscriber(Subscriber subscriber, Function function, Function function2, Callable callable) {
            super(subscriber);
            this.f171747g = function;
            this.f171748h = function2;
            this.f171749i = callable;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            try {
                m150406b(ObjectHelper.m149532d(this.f171749i.call(), "The onComplete publisher returned is null"));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f175005b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            try {
                m150406b(ObjectHelper.m149532d(this.f171748h.apply(th), "The onError publisher returned is null"));
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f175005b.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            try {
                Object objM149532d = ObjectHelper.m149532d(this.f171747g.apply(obj), "The onNext publisher returned is null");
                this.f175008f++;
                this.f175005b.onNext(objM149532d);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f175005b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new MapNotificationSubscriber(subscriber, this.f171744d, this.f171745f, this.f171746g));
    }
}
