package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class ParallelPeek<T> extends ParallelFlowable<T> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174504a;

    /* JADX INFO: renamed from: b */
    final Consumer f174505b;

    /* JADX INFO: renamed from: c */
    final Consumer f174506c;

    /* JADX INFO: renamed from: d */
    final Consumer f174507d;

    /* JADX INFO: renamed from: e */
    final Action f174508e;

    /* JADX INFO: renamed from: f */
    final Action f174509f;

    /* JADX INFO: renamed from: g */
    final Consumer f174510g;

    /* JADX INFO: renamed from: h */
    final LongConsumer f174511h;

    /* JADX INFO: renamed from: i */
    final Action f174512i;

    /* JADX INFO: loaded from: classes3.dex */
    static final class ParallelPeekSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f174513b;

        /* JADX INFO: renamed from: c */
        final ParallelPeek f174514c;

        /* JADX INFO: renamed from: d */
        Subscription f174515d;

        /* JADX INFO: renamed from: f */
        boolean f174516f;

        ParallelPeekSubscriber(Subscriber subscriber, ParallelPeek parallelPeek) {
            this.f174513b = subscriber;
            this.f174514c = parallelPeek;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            try {
                this.f174514c.f174512i.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
            this.f174515d.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174515d, subscription)) {
                this.f174515d = subscription;
                try {
                    this.f174514c.f174510g.accept(subscription);
                    this.f174513b.mo149384e(this);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    subscription.cancel();
                    this.f174513b.mo149384e(EmptySubscription.INSTANCE);
                    onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174516f) {
                return;
            }
            this.f174516f = true;
            try {
                this.f174514c.f174508e.run();
                this.f174513b.onComplete();
                try {
                    this.f174514c.f174509f.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f174513b.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174516f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174516f = true;
            try {
                this.f174514c.f174507d.accept(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f174513b.onError(th);
            try {
                this.f174514c.f174509f.run();
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                RxJavaPlugins.m150538s(th3);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174516f) {
                return;
            }
            try {
                this.f174514c.f174505b.accept(obj);
                this.f174513b.onNext(obj);
                try {
                    this.f174514c.f174506c.accept(obj);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            try {
                this.f174514c.f174511h.mo149485a(j3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
            this.f174515d.request(j3);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174504a.mo150253a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber[] subscriberArr2 = new Subscriber[length];
            for (int i3 = 0; i3 < length; i3++) {
                subscriberArr2[i3] = new ParallelPeekSubscriber(subscriberArr[i3], this);
            }
            this.f174504a.mo150254b(subscriberArr2);
        }
    }
}
