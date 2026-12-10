package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableFromObservable<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    private final Observable f171574c;

    /* JADX INFO: loaded from: classes11.dex */
    static final class SubscriberObserver<T> implements Observer<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171575b;

        /* JADX INFO: renamed from: c */
        Disposable f171576c;

        SubscriberObserver(Subscriber subscriber) {
            this.f171575b = subscriber;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f171576c = disposable;
            this.f171575b.mo149384e(this);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171576c.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f171575b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f171575b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f171575b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
        }
    }

    public FlowableFromObservable(Observable observable) {
        this.f171574c = observable;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171574c.mo149407b(new SubscriberObserver(subscriber));
    }
}
