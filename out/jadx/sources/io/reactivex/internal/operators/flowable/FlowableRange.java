package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableRange extends Flowable<Integer> {

    /* JADX INFO: renamed from: c */
    final int f171925c;

    /* JADX INFO: renamed from: d */
    final int f171926d;

    /* JADX INFO: loaded from: classes14.dex */
    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Integer> {

        /* JADX INFO: renamed from: b */
        final int f171927b;

        /* JADX INFO: renamed from: c */
        int f171928c;

        /* JADX INFO: renamed from: d */
        volatile boolean f171929d;

        BaseRangeSubscription(int i3, int i4) {
            this.f171928c = i3;
            this.f171927b = i4;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo149775a();

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer poll() {
            int i3 = this.f171928c;
            if (i3 == this.f171927b) {
                return null;
            }
            this.f171928c = i3 + 1;
            return Integer.valueOf(i3);
        }

        /* JADX INFO: renamed from: c */
        abstract void mo149777c(long j3);

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f171929d = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f171928c = this.f171927b;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f171928c == this.f171927b;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public final int mo149502j(int i3) {
            return i3 & 1;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            if (SubscriptionHelper.m150426j(j3) && BackpressureHelper.m150438a(this, j3) == 0) {
                if (j3 == Long.MAX_VALUE) {
                    mo149775a();
                } else {
                    mo149777c(j3);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class RangeConditionalSubscription extends BaseRangeSubscription {

        /* JADX INFO: renamed from: f */
        final ConditionalSubscriber f171930f;

        RangeConditionalSubscription(ConditionalSubscriber conditionalSubscriber, int i3, int i4) {
            super(i3, i4);
            this.f171930f = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* JADX INFO: renamed from: a */
        void mo149775a() {
            int i3 = this.f171927b;
            ConditionalSubscriber conditionalSubscriber = this.f171930f;
            for (int i4 = this.f171928c; i4 != i3; i4++) {
                if (this.f171929d) {
                    return;
                }
                conditionalSubscriber.mo149534n(Integer.valueOf(i4));
            }
            if (this.f171929d) {
                return;
            }
            conditionalSubscriber.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* JADX INFO: renamed from: c */
        void mo149777c(long j3) {
            int i3 = this.f171927b;
            int i4 = this.f171928c;
            ConditionalSubscriber conditionalSubscriber = this.f171930f;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j3 || i4 == i3) {
                        if (i4 == i3) {
                            if (this.f171929d) {
                                return;
                            }
                            conditionalSubscriber.onComplete();
                            return;
                        } else {
                            j3 = get();
                            if (j4 == j3) {
                                break;
                            }
                        }
                    } else {
                        if (this.f171929d) {
                            return;
                        }
                        if (conditionalSubscriber.mo149534n(Integer.valueOf(i4))) {
                            j4++;
                        }
                        i4++;
                    }
                }
                this.f171928c = i4;
                j3 = addAndGet(-j4);
            } while (j3 != 0);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class RangeSubscription extends BaseRangeSubscription {

        /* JADX INFO: renamed from: f */
        final Subscriber f171931f;

        RangeSubscription(Subscriber subscriber, int i3, int i4) {
            super(i3, i4);
            this.f171931f = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* JADX INFO: renamed from: a */
        void mo149775a() {
            int i3 = this.f171927b;
            Subscriber subscriber = this.f171931f;
            for (int i4 = this.f171928c; i4 != i3; i4++) {
                if (this.f171929d) {
                    return;
                }
                subscriber.onNext(Integer.valueOf(i4));
            }
            if (this.f171929d) {
                return;
            }
            subscriber.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRange.BaseRangeSubscription
        /* JADX INFO: renamed from: c */
        void mo149777c(long j3) {
            int i3 = this.f171927b;
            int i4 = this.f171928c;
            Subscriber subscriber = this.f171931f;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j3 || i4 == i3) {
                        if (i4 == i3) {
                            if (this.f171929d) {
                                return;
                            }
                            subscriber.onComplete();
                            return;
                        } else {
                            j3 = get();
                            if (j4 == j3) {
                                break;
                            }
                        }
                    } else {
                        if (this.f171929d) {
                            return;
                        }
                        subscriber.onNext(Integer.valueOf(i4));
                        j4++;
                        i4++;
                    }
                }
                this.f171928c = i4;
                j3 = addAndGet(-j4);
            } while (j3 != 0);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.mo149384e(new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.f171925c, this.f171926d));
        } else {
            subscriber.mo149384e(new RangeSubscription(subscriber, this.f171925c, this.f171926d));
        }
    }
}
