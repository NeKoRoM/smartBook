package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class SafeSubscriber<T> implements FlowableSubscriber<T>, Subscription {

    /* JADX INFO: renamed from: b */
    final Subscriber f175357b;

    /* JADX INFO: renamed from: c */
    Subscription f175358c;

    /* JADX INFO: renamed from: d */
    boolean f175359d;

    /* JADX INFO: renamed from: a */
    void m150646a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f175357b.mo149384e(EmptySubscription.INSTANCE);
            try {
                this.f175357b.onError(nullPointerException);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th2));
        }
    }

    /* JADX INFO: renamed from: b */
    void m150647b() {
        this.f175359d = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f175357b.mo149384e(EmptySubscription.INSTANCE);
            try {
                this.f175357b.onError(nullPointerException);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        try {
            this.f175358c.cancel();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150427k(this.f175358c, subscription)) {
            this.f175358c = subscription;
            try {
                this.f175357b.mo149384e(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f175359d = true;
                try {
                    subscription.cancel();
                    RxJavaPlugins.m150538s(th);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    RxJavaPlugins.m150538s(new CompositeException(th, th2));
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f175359d) {
            return;
        }
        this.f175359d = true;
        if (this.f175358c == null) {
            m150646a();
            return;
        }
        try {
            this.f175357b.onComplete();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.f175359d) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175359d = true;
        if (this.f175358c != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f175357b.onError(th);
                return;
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                RxJavaPlugins.m150538s(new CompositeException(th, th2));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f175357b.mo149384e(EmptySubscription.INSTANCE);
            try {
                this.f175357b.onError(new CompositeException(th, nullPointerException));
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                RxJavaPlugins.m150538s(new CompositeException(th, nullPointerException, th3));
            }
        } catch (Throwable th4) {
            Exceptions.m149474b(th4);
            RxJavaPlugins.m150538s(new CompositeException(th, nullPointerException, th4));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (this.f175359d) {
            return;
        }
        if (this.f175358c == null) {
            m150647b();
            return;
        }
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f175358c.cancel();
                onError(nullPointerException);
                return;
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                onError(new CompositeException(nullPointerException, th));
                return;
            }
        }
        try {
            this.f175357b.onNext(obj);
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            try {
                this.f175358c.cancel();
                onError(th2);
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                onError(new CompositeException(th2, th3));
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        try {
            this.f175358c.request(j3);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            try {
                this.f175358c.cancel();
                RxJavaPlugins.m150538s(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                RxJavaPlugins.m150538s(new CompositeException(th, th2));
            }
        }
    }
}
