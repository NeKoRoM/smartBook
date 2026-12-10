package io.reactivex.processors;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public final class AsyncProcessor<T> extends FlowableProcessor<T> {

    /* JADX INFO: renamed from: g */
    static final AsyncSubscription[] f175140g = new AsyncSubscription[0];

    /* JADX INFO: renamed from: h */
    static final AsyncSubscription[] f175141h = new AsyncSubscription[0];

    /* JADX INFO: renamed from: c */
    final AtomicReference f175142c;

    /* JADX INFO: renamed from: d */
    Throwable f175143d;

    /* JADX INFO: renamed from: f */
    Object f175144f;

    /* JADX INFO: loaded from: classes8.dex */
    static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {

        /* JADX INFO: renamed from: d */
        final AsyncProcessor f175145d;

        AsyncSubscription(Subscriber subscriber, AsyncProcessor asyncProcessor) {
            super(subscriber);
            this.f175145d = asyncProcessor;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (super.m150410o()) {
                this.f175145d.m150547B(this);
            }
        }

        void onComplete() {
            if (m150409i()) {
                return;
            }
            this.f175019b.onComplete();
        }

        void onError(Throwable th) {
            if (m150409i()) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f175019b.onError(th);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    boolean m150546A(AsyncSubscription asyncSubscription) {
        AsyncSubscription[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = (AsyncSubscription[]) this.f175142c.get();
            if (asyncSubscriptionArr == f175141h) {
                return false;
            }
            int length = asyncSubscriptionArr.length;
            asyncSubscriptionArr2 = new AsyncSubscription[length + 1];
            System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, length);
            asyncSubscriptionArr2[length] = asyncSubscription;
        } while (!AbstractC0565k.m3758a(this.f175142c, asyncSubscriptionArr, asyncSubscriptionArr2));
        return true;
    }

    /* JADX INFO: renamed from: B */
    void m150547B(AsyncSubscription asyncSubscription) {
        AsyncSubscription[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = (AsyncSubscription[]) this.f175142c.get();
            int length = asyncSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (asyncSubscriptionArr[i3] == asyncSubscription) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                asyncSubscriptionArr2 = f175140g;
            } else {
                AsyncSubscription[] asyncSubscriptionArr3 = new AsyncSubscription[length - 1];
                System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr3, 0, i3);
                System.arraycopy(asyncSubscriptionArr, i3 + 1, asyncSubscriptionArr3, i3, (length - i3) - 1);
                asyncSubscriptionArr2 = asyncSubscriptionArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175142c, asyncSubscriptionArr, asyncSubscriptionArr2));
    }

    @Override // org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (this.f175142c.get() == f175141h) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        Object obj = this.f175142c.get();
        Object obj2 = f175141h;
        if (obj == obj2) {
            return;
        }
        Object obj3 = this.f175144f;
        AsyncSubscription[] asyncSubscriptionArr = (AsyncSubscription[]) this.f175142c.getAndSet(obj2);
        int i3 = 0;
        if (obj3 == null) {
            int length = asyncSubscriptionArr.length;
            while (i3 < length) {
                asyncSubscriptionArr[i3].onComplete();
                i3++;
            }
            return;
        }
        int length2 = asyncSubscriptionArr.length;
        while (i3 < length2) {
            asyncSubscriptionArr[i3].m150408d(obj3);
            i3++;
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        Object obj = this.f175142c.get();
        Object obj2 = f175141h;
        if (obj == obj2) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175144f = null;
        this.f175143d = th;
        for (AsyncSubscription asyncSubscription : (AsyncSubscription[]) this.f175142c.getAndSet(obj2)) {
            asyncSubscription.onError(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175142c.get() == f175141h) {
            return;
        }
        this.f175144f = obj;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        AsyncSubscription asyncSubscription = new AsyncSubscription(subscriber, this);
        subscriber.mo149384e(asyncSubscription);
        if (m150546A(asyncSubscription)) {
            if (asyncSubscription.m150409i()) {
                m150547B(asyncSubscription);
                return;
            }
            return;
        }
        Throwable th = this.f175143d;
        if (th != null) {
            subscriber.onError(th);
            return;
        }
        Object obj = this.f175144f;
        if (obj != null) {
            asyncSubscription.m150408d(obj);
        } else {
            asyncSubscription.onComplete();
        }
    }
}
