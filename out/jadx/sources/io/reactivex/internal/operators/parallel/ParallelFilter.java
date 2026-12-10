package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class ParallelFilter<T> extends ParallelFlowable<T> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174423a;

    /* JADX INFO: renamed from: b */
    final Predicate f174424b;

    /* JADX INFO: loaded from: classes4.dex */
    static abstract class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Predicate f174425b;

        /* JADX INFO: renamed from: c */
        Subscription f174426c;

        /* JADX INFO: renamed from: d */
        boolean f174427d;

        BaseFilterSubscriber(Predicate predicate) {
            this.f174425b = predicate;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f174426c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (mo149534n(obj) || this.f174427d) {
                return;
            }
            this.f174426c.request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            this.f174426c.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T> {

        /* JADX INFO: renamed from: f */
        final ConditionalSubscriber f174428f;

        ParallelFilterConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Predicate predicate) {
            super(predicate);
            this.f174428f = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174426c, subscription)) {
                this.f174426c = subscription;
                this.f174428f.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            if (!this.f174427d) {
                try {
                    if (this.f174425b.test(obj)) {
                        return this.f174428f.mo149534n(obj);
                    }
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174427d) {
                return;
            }
            this.f174427d = true;
            this.f174428f.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174427d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174427d = true;
                this.f174428f.onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T> {

        /* JADX INFO: renamed from: f */
        final Subscriber f174429f;

        ParallelFilterSubscriber(Subscriber subscriber, Predicate predicate) {
            super(predicate);
            this.f174429f = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174426c, subscription)) {
                this.f174426c = subscription;
                this.f174429f.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            if (!this.f174427d) {
                try {
                    if (this.f174425b.test(obj)) {
                        this.f174429f.onNext(obj);
                        return true;
                    }
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174427d) {
                return;
            }
            this.f174427d = true;
            this.f174429f.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174427d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174427d = true;
                this.f174429f.onError(th);
            }
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174423a.mo150253a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber[] subscriberArr2 = new Subscriber[length];
            for (int i3 = 0; i3 < length; i3++) {
                Subscriber subscriber = subscriberArr[i3];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i3] = new ParallelFilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.f174424b);
                } else {
                    subscriberArr2[i3] = new ParallelFilterSubscriber(subscriber, this.f174424b);
                }
            }
            this.f174423a.mo150254b(subscriberArr2);
        }
    }
}
