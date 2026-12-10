package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableUsing<T, D> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Callable f172366c;

    /* JADX INFO: renamed from: d */
    final Function f172367d;

    /* JADX INFO: renamed from: f */
    final Consumer f172368f;

    /* JADX INFO: renamed from: g */
    final boolean f172369g;

    /* JADX INFO: loaded from: classes14.dex */
    static final class UsingSubscriber<T, D> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172370b;

        /* JADX INFO: renamed from: c */
        final Object f172371c;

        /* JADX INFO: renamed from: d */
        final Consumer f172372d;

        /* JADX INFO: renamed from: f */
        final boolean f172373f;

        /* JADX INFO: renamed from: g */
        Subscription f172374g;

        UsingSubscriber(Subscriber subscriber, Object obj, Consumer consumer, boolean z2) {
            this.f172370b = subscriber;
            this.f172371c = obj;
            this.f172372d = consumer;
            this.f172373f = z2;
        }

        /* JADX INFO: renamed from: a */
        void m149857a() {
            if (compareAndSet(false, true)) {
                try {
                    this.f172372d.accept(this.f172371c);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            m149857a();
            this.f172374g.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172374g, subscription)) {
                this.f172374g = subscription;
                this.f172370b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.f172373f) {
                this.f172370b.onComplete();
                this.f172374g.cancel();
                m149857a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f172372d.accept(this.f172371c);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f172370b.onError(th);
                    return;
                }
            }
            this.f172374g.cancel();
            this.f172370b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f172373f) {
                this.f172370b.onError(th);
                this.f172374g.cancel();
                m149857a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f172372d.accept(this.f172371c);
                } catch (Throwable th2) {
                    th = th2;
                    Exceptions.m149474b(th);
                }
            }
            th = null;
            this.f172374g.cancel();
            if (th != null) {
                this.f172370b.onError(new CompositeException(th, th));
            } else {
                this.f172370b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172370b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f172374g.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        try {
            Object objCall = this.f172366c.call();
            try {
                ((Publisher) ObjectHelper.m149532d(this.f172367d.apply(objCall), "The sourceSupplier returned a null Publisher")).mo149366f(new UsingSubscriber(subscriber, objCall, this.f172368f, this.f172369g));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                try {
                    this.f172368f.accept(objCall);
                    EmptySubscription.m150412b(th, subscriber);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    EmptySubscription.m150412b(new CompositeException(th, th2), subscriber);
                }
            }
        } catch (Throwable th3) {
            Exceptions.m149474b(th3);
            EmptySubscription.m150412b(th3, subscriber);
        }
    }
}
