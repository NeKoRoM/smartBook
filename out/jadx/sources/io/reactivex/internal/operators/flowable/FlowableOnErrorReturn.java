package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableOnErrorReturn<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Function f171864d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T> {

        /* JADX INFO: renamed from: g */
        final Function f171865g;

        OnErrorReturnSubscriber(Subscriber subscriber, Function function) {
            super(subscriber);
            this.f171865g = function;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f175005b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            try {
                m150406b(ObjectHelper.m149532d(this.f171865g.apply(th), "The valueSupplier returned a null value"));
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f175005b.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f175008f++;
            this.f175005b.onNext(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new OnErrorReturnSubscriber(subscriber, this.f171864d));
    }
}
