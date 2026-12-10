package io.reactivex.processors;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class PublishProcessor<T> extends FlowableProcessor<T> {

    /* JADX INFO: renamed from: f */
    static final PublishSubscription[] f175180f = new PublishSubscription[0];

    /* JADX INFO: renamed from: g */
    static final PublishSubscription[] f175181g = new PublishSubscription[0];

    /* JADX INFO: renamed from: c */
    final AtomicReference f175182c;

    /* JADX INFO: renamed from: d */
    Throwable f175183d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class PublishSubscription<T> extends AtomicLong implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f175184b;

        /* JADX INFO: renamed from: c */
        final PublishProcessor f175185c;

        PublishSubscription(Subscriber subscriber, PublishProcessor publishProcessor) {
            this.f175184b = subscriber;
            this.f175185c = publishProcessor;
        }

        /* JADX INFO: renamed from: a */
        public boolean m150564a() {
            return get() == Long.MIN_VALUE;
        }

        /* JADX INFO: renamed from: b */
        public void m150565b() {
            if (get() != Long.MIN_VALUE) {
                this.f175184b.onComplete();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m150566c(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.f175184b.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f175185c.m150563B(this);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m150567d(Object obj) {
            long j3 = get();
            if (j3 == Long.MIN_VALUE) {
                return;
            }
            if (j3 != 0) {
                this.f175184b.onNext(obj);
                BackpressureHelper.m150443f(this, 1L);
            } else {
                cancel();
                this.f175184b.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150439b(this, j3);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    boolean m150562A(PublishSubscription publishSubscription) {
        PublishSubscription[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = (PublishSubscription[]) this.f175182c.get();
            if (publishSubscriptionArr == f175180f) {
                return false;
            }
            int length = publishSubscriptionArr.length;
            publishSubscriptionArr2 = new PublishSubscription[length + 1];
            System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr2, 0, length);
            publishSubscriptionArr2[length] = publishSubscription;
        } while (!AbstractC0565k.m3758a(this.f175182c, publishSubscriptionArr, publishSubscriptionArr2));
        return true;
    }

    /* JADX INFO: renamed from: B */
    void m150563B(PublishSubscription publishSubscription) {
        PublishSubscription[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = (PublishSubscription[]) this.f175182c.get();
            if (publishSubscriptionArr == f175180f || publishSubscriptionArr == f175181g) {
                return;
            }
            int length = publishSubscriptionArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (publishSubscriptionArr[i3] == publishSubscription) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                publishSubscriptionArr2 = f175181g;
            } else {
                PublishSubscription[] publishSubscriptionArr3 = new PublishSubscription[length - 1];
                System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr3, 0, i3);
                System.arraycopy(publishSubscriptionArr, i3 + 1, publishSubscriptionArr3, i3, (length - i3) - 1);
                publishSubscriptionArr2 = publishSubscriptionArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175182c, publishSubscriptionArr, publishSubscriptionArr2));
    }

    @Override // org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (this.f175182c.get() == f175180f) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        Object obj = this.f175182c.get();
        Object obj2 = f175180f;
        if (obj == obj2) {
            return;
        }
        for (PublishSubscription publishSubscription : (PublishSubscription[]) this.f175182c.getAndSet(obj2)) {
            publishSubscription.m150565b();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        Object obj = this.f175182c.get();
        Object obj2 = f175180f;
        if (obj == obj2) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175183d = th;
        for (PublishSubscription publishSubscription : (PublishSubscription[]) this.f175182c.getAndSet(obj2)) {
            publishSubscription.m150566c(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishSubscription publishSubscription : (PublishSubscription[]) this.f175182c.get()) {
            publishSubscription.m150567d(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        PublishSubscription publishSubscription = new PublishSubscription(subscriber, this);
        subscriber.mo149384e(publishSubscription);
        if (m150562A(publishSubscription)) {
            if (publishSubscription.m150564a()) {
                m150563B(publishSubscription);
            }
        } else {
            Throwable th = this.f175183d;
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onComplete();
            }
        }
    }
}
