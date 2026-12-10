package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Notification;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableMaterialize<T> extends AbstractFlowableWithUpstream<T, Notification<T>> {

    /* JADX INFO: loaded from: classes10.dex */
    static final class MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, Notification<T>> {
        MaterializeSubscriber(Subscriber subscriber) {
            super(subscriber);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo149733c(Notification notification) {
            if (notification.m149396g()) {
                RxJavaPlugins.m150538s(notification.m149393d());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            m150406b(Notification.m149390a());
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            m150406b(Notification.m149391b(th));
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f175008f++;
            this.f175005b.onNext(Notification.m149392c(obj));
        }
    }

    public FlowableMaterialize(Flowable flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new MaterializeSubscriber(subscriber));
    }
}
