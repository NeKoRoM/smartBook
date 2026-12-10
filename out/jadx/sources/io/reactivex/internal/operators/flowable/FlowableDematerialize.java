package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableDematerialize<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171367d;

    /* JADX INFO: loaded from: classes10.dex */
    static final class DematerializeSubscriber<T, R> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171368b;

        /* JADX INFO: renamed from: c */
        final Function f171369c;

        /* JADX INFO: renamed from: d */
        boolean f171370d;

        /* JADX INFO: renamed from: f */
        Subscription f171371f;

        DematerializeSubscriber(Subscriber subscriber, Function function) {
            this.f171368b = subscriber;
            this.f171369c = function;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171371f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171371f, subscription)) {
                this.f171371f = subscription;
                this.f171368b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171370d) {
                return;
            }
            this.f171370d = true;
            this.f171368b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171370d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171370d = true;
                this.f171368b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171370d) {
                if (obj instanceof Notification) {
                    Notification notification = (Notification) obj;
                    if (notification.m149396g()) {
                        RxJavaPlugins.m150538s(notification.m149393d());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                Notification notification2 = (Notification) ObjectHelper.m149532d(this.f171369c.apply(obj), "The selector returned a null Notification");
                if (notification2.m149396g()) {
                    this.f171371f.cancel();
                    onError(notification2.m149393d());
                } else if (!notification2.m149395f()) {
                    this.f171368b.onNext(notification2.m149394e());
                } else {
                    this.f171371f.cancel();
                    onComplete();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171371f.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171371f.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new DematerializeSubscriber(subscriber, this.f171367d));
    }
}
