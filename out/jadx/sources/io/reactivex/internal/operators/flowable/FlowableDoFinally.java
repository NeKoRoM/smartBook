package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public final class FlowableDoFinally<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Action f171391d;

    /* JADX INFO: loaded from: classes7.dex */
    static final class DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements ConditionalSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final ConditionalSubscriber f171392b;

        /* JADX INFO: renamed from: c */
        final Action f171393c;

        /* JADX INFO: renamed from: d */
        Subscription f171394d;

        /* JADX INFO: renamed from: f */
        QueueSubscription f171395f;

        /* JADX INFO: renamed from: g */
        boolean f171396g;

        DoFinallyConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Action action) {
            this.f171392b = conditionalSubscriber;
            this.f171393c = action;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171394d.cancel();
            m149648d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f171395f.clear();
        }

        /* JADX INFO: renamed from: d */
        void m149648d() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f171393c.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171394d, subscription)) {
                this.f171394d = subscription;
                if (subscription instanceof QueueSubscription) {
                    this.f171395f = (QueueSubscription) subscription;
                }
                this.f171392b.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f171395f.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            QueueSubscription queueSubscription = this.f171395f;
            if (queueSubscription == null || (i3 & 4) != 0) {
                return 0;
            }
            int iMo149502j = queueSubscription.mo149502j(i3);
            if (iMo149502j != 0) {
                this.f171396g = iMo149502j == 1;
            }
            return iMo149502j;
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            return this.f171392b.mo149534n(obj);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171392b.onComplete();
            m149648d();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171392b.onError(th);
            m149648d();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171392b.onNext(obj);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f171395f.poll();
            if (objPoll == null && this.f171396g) {
                m149648d();
            }
            return objPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171394d.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171397b;

        /* JADX INFO: renamed from: c */
        final Action f171398c;

        /* JADX INFO: renamed from: d */
        Subscription f171399d;

        /* JADX INFO: renamed from: f */
        QueueSubscription f171400f;

        /* JADX INFO: renamed from: g */
        boolean f171401g;

        DoFinallySubscriber(Subscriber subscriber, Action action) {
            this.f171397b = subscriber;
            this.f171398c = action;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171399d.cancel();
            m149649d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f171400f.clear();
        }

        /* JADX INFO: renamed from: d */
        void m149649d() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f171398c.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171399d, subscription)) {
                this.f171399d = subscription;
                if (subscription instanceof QueueSubscription) {
                    this.f171400f = (QueueSubscription) subscription;
                }
                this.f171397b.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f171400f.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            QueueSubscription queueSubscription = this.f171400f;
            if (queueSubscription == null || (i3 & 4) != 0) {
                return 0;
            }
            int iMo149502j = queueSubscription.mo149502j(i3);
            if (iMo149502j != 0) {
                this.f171401g = iMo149502j == 1;
            }
            return iMo149502j;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171397b.onComplete();
            m149649d();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171397b.onError(th);
            m149649d();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171397b.onNext(obj);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f171400f.poll();
            if (objPoll == null && this.f171401g) {
                m149649d();
            }
            return objPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171399d.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f171006c.m149379v(new DoFinallyConditionalSubscriber((ConditionalSubscriber) subscriber, this.f171391d));
        } else {
            this.f171006c.m149379v(new DoFinallySubscriber(subscriber, this.f171391d));
        }
    }
}
