package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableZipIterable<T, U, V> extends AbstractFlowableWithUpstream<T, V> {

    /* JADX INFO: renamed from: d */
    final Iterable f172551d;

    /* JADX INFO: renamed from: f */
    final BiFunction f172552f;

    /* JADX INFO: loaded from: classes10.dex */
    static final class ZipIterableSubscriber<T, U, V> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172553b;

        /* JADX INFO: renamed from: c */
        final Iterator f172554c;

        /* JADX INFO: renamed from: d */
        final BiFunction f172555d;

        /* JADX INFO: renamed from: f */
        Subscription f172556f;

        /* JADX INFO: renamed from: g */
        boolean f172557g;

        ZipIterableSubscriber(Subscriber subscriber, Iterator it, BiFunction biFunction) {
            this.f172553b = subscriber;
            this.f172554c = it;
            this.f172555d = biFunction;
        }

        /* JADX INFO: renamed from: a */
        void m149892a(Throwable th) {
            Exceptions.m149474b(th);
            this.f172557g = true;
            this.f172556f.cancel();
            this.f172553b.onError(th);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172556f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172556f, subscription)) {
                this.f172556f = subscription;
                this.f172553b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172557g) {
                return;
            }
            this.f172557g = true;
            this.f172553b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172557g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172557g = true;
                this.f172553b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172557g) {
                return;
            }
            try {
                try {
                    this.f172553b.onNext(ObjectHelper.m149532d(this.f172555d.apply(obj, ObjectHelper.m149532d(this.f172554c.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.f172554c.hasNext()) {
                            return;
                        }
                        this.f172557g = true;
                        this.f172556f.cancel();
                        this.f172553b.onComplete();
                    } catch (Throwable th) {
                        m149892a(th);
                    }
                } catch (Throwable th2) {
                    m149892a(th2);
                }
            } catch (Throwable th3) {
                m149892a(th3);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172556f.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        try {
            Iterator it = (Iterator) ObjectHelper.m149532d(this.f172551d.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.f171006c.m149379v(new ZipIterableSubscriber(subscriber, it, this.f172552f));
                } else {
                    EmptySubscription.m150411a(subscriber);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptySubscription.m150412b(th, subscriber);
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            EmptySubscription.m150412b(th2, subscriber);
        }
    }
}
