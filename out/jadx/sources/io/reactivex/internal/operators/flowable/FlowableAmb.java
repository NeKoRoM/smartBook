package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableAmb<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Publisher[] f171046c;

    /* JADX INFO: renamed from: d */
    final Iterable f171047d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class AmbCoordinator<T> implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171048b;

        /* JADX INFO: renamed from: c */
        final AmbInnerSubscriber[] f171049c;

        /* JADX INFO: renamed from: d */
        final AtomicInteger f171050d = new AtomicInteger();

        AmbCoordinator(Subscriber subscriber, int i3) {
            this.f171048b = subscriber;
            this.f171049c = new AmbInnerSubscriber[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m149589a(Publisher[] publisherArr) {
            AmbInnerSubscriber[] ambInnerSubscriberArr = this.f171049c;
            int length = ambInnerSubscriberArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = i3 + 1;
                ambInnerSubscriberArr[i3] = new AmbInnerSubscriber(this, i4, this.f171048b);
                i3 = i4;
            }
            this.f171050d.lazySet(0);
            this.f171048b.mo149384e(this);
            for (int i5 = 0; i5 < length && this.f171050d.get() == 0; i5++) {
                publisherArr[i5].mo149366f(ambInnerSubscriberArr[i5]);
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m149590b(int i3) {
            int i4 = 0;
            if (this.f171050d.get() != 0 || !this.f171050d.compareAndSet(0, i3)) {
                return false;
            }
            AmbInnerSubscriber[] ambInnerSubscriberArr = this.f171049c;
            int length = ambInnerSubscriberArr.length;
            while (i4 < length) {
                int i5 = i4 + 1;
                if (i5 != i3) {
                    ambInnerSubscriberArr[i4].cancel();
                }
                i4 = i5;
            }
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171050d.get() != -1) {
                this.f171050d.lazySet(-1);
                for (AmbInnerSubscriber ambInnerSubscriber : this.f171049c) {
                    ambInnerSubscriber.cancel();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                int i3 = this.f171050d.get();
                if (i3 > 0) {
                    this.f171049c[i3 - 1].request(j3);
                    return;
                }
                if (i3 == 0) {
                    for (AmbInnerSubscriber ambInnerSubscriber : this.f171049c) {
                        ambInnerSubscriber.request(j3);
                    }
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class AmbInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final AmbCoordinator f171051b;

        /* JADX INFO: renamed from: c */
        final int f171052c;

        /* JADX INFO: renamed from: d */
        final Subscriber f171053d;

        /* JADX INFO: renamed from: f */
        boolean f171054f;

        /* JADX INFO: renamed from: g */
        final AtomicLong f171055g = new AtomicLong();

        AmbInnerSubscriber(AmbCoordinator ambCoordinator, int i3, Subscriber subscriber) {
            this.f171051b = ambCoordinator;
            this.f171052c = i3;
            this.f171053d = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this, this.f171055g, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171054f) {
                this.f171053d.onComplete();
            } else if (!this.f171051b.m149590b(this.f171052c)) {
                get().cancel();
            } else {
                this.f171054f = true;
                this.f171053d.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171054f) {
                this.f171053d.onError(th);
            } else if (this.f171051b.m149590b(this.f171052c)) {
                this.f171054f = true;
                this.f171053d.onError(th);
            } else {
                get().cancel();
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171054f) {
                this.f171053d.onNext(obj);
            } else if (!this.f171051b.m149590b(this.f171052c)) {
                get().cancel();
            } else {
                this.f171054f = true;
                this.f171053d.onNext(obj);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this, this.f171055g, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        int length;
        Publisher[] publisherArr = this.f171046c;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                length = 0;
                for (Publisher publisher : this.f171047d) {
                    if (publisher == null) {
                        EmptySubscription.m150412b(new NullPointerException("One of the sources is null"), subscriber);
                        return;
                    }
                    if (length == publisherArr.length) {
                        Publisher[] publisherArr2 = new Publisher[(length >> 2) + length];
                        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                        publisherArr = publisherArr2;
                    }
                    int i3 = length + 1;
                    publisherArr[length] = publisher;
                    length = i3;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptySubscription.m150412b(th, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        if (length == 0) {
            EmptySubscription.m150411a(subscriber);
        } else if (length == 1) {
            publisherArr[0].mo149366f(subscriber);
        } else {
            new AmbCoordinator(subscriber, length).m149589a(publisherArr);
        }
    }
}
