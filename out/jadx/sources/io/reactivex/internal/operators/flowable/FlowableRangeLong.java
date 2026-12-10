package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableRangeLong extends Flowable<Long> {

    /* JADX INFO: renamed from: c */
    final long f171932c;

    /* JADX INFO: renamed from: d */
    final long f171933d;

    /* JADX INFO: loaded from: classes8.dex */
    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Long> {

        /* JADX INFO: renamed from: b */
        final long f171934b;

        /* JADX INFO: renamed from: c */
        long f171935c;

        /* JADX INFO: renamed from: d */
        volatile boolean f171936d;

        BaseRangeSubscription(long j3, long j4) {
            this.f171935c = j3;
            this.f171934b = j4;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo149778a();

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long poll() {
            long j3 = this.f171935c;
            if (j3 == this.f171934b) {
                return null;
            }
            this.f171935c = 1 + j3;
            return Long.valueOf(j3);
        }

        /* JADX INFO: renamed from: c */
        abstract void mo149780c(long j3);

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f171936d = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f171935c = this.f171934b;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f171935c == this.f171934b;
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
                    mo149778a();
                } else {
                    mo149780c(j3);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class RangeConditionalSubscription extends BaseRangeSubscription {

        /* JADX INFO: renamed from: f */
        final ConditionalSubscriber f171937f;

        RangeConditionalSubscription(ConditionalSubscriber conditionalSubscriber, long j3, long j4) {
            super(j3, j4);
            this.f171937f = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* JADX INFO: renamed from: a */
        void mo149778a() {
            long j3 = this.f171934b;
            ConditionalSubscriber conditionalSubscriber = this.f171937f;
            for (long j4 = this.f171935c; j4 != j3; j4++) {
                if (this.f171936d) {
                    return;
                }
                conditionalSubscriber.mo149534n(Long.valueOf(j4));
            }
            if (this.f171936d) {
                return;
            }
            conditionalSubscriber.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* JADX INFO: renamed from: c */
        void mo149780c(long j3) {
            long j4 = this.f171934b;
            long j5 = this.f171935c;
            ConditionalSubscriber conditionalSubscriber = this.f171937f;
            do {
                long j6 = 0;
                while (true) {
                    if (j6 == j3 || j5 == j4) {
                        if (j5 == j4) {
                            if (this.f171936d) {
                                return;
                            }
                            conditionalSubscriber.onComplete();
                            return;
                        } else {
                            j3 = get();
                            if (j6 == j3) {
                                break;
                            }
                        }
                    } else {
                        if (this.f171936d) {
                            return;
                        }
                        if (conditionalSubscriber.mo149534n(Long.valueOf(j5))) {
                            j6++;
                        }
                        j5++;
                    }
                }
                this.f171935c = j5;
                j3 = addAndGet(-j6);
            } while (j3 != 0);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class RangeSubscription extends BaseRangeSubscription {

        /* JADX INFO: renamed from: f */
        final Subscriber f171938f;

        RangeSubscription(Subscriber subscriber, long j3, long j4) {
            super(j3, j4);
            this.f171938f = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* JADX INFO: renamed from: a */
        void mo149778a() {
            long j3 = this.f171934b;
            Subscriber subscriber = this.f171938f;
            for (long j4 = this.f171935c; j4 != j3; j4++) {
                if (this.f171936d) {
                    return;
                }
                subscriber.onNext(Long.valueOf(j4));
            }
            if (this.f171936d) {
                return;
            }
            subscriber.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /* JADX INFO: renamed from: c */
        void mo149780c(long j3) {
            long j4 = this.f171934b;
            long j5 = this.f171935c;
            Subscriber subscriber = this.f171938f;
            do {
                long j6 = 0;
                while (true) {
                    if (j6 == j3 || j5 == j4) {
                        if (j5 == j4) {
                            if (this.f171936d) {
                                return;
                            }
                            subscriber.onComplete();
                            return;
                        } else {
                            j3 = get();
                            if (j6 == j3) {
                                break;
                            }
                        }
                    } else {
                        if (this.f171936d) {
                            return;
                        }
                        subscriber.onNext(Long.valueOf(j5));
                        j6++;
                        j5++;
                    }
                }
                this.f171935c = j5;
                j3 = addAndGet(-j6);
            } while (j3 != 0);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.mo149384e(new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.f171932c, this.f171933d));
        } else {
            subscriber.mo149384e(new RangeSubscription(subscriber, this.f171932c, this.f171933d));
        }
    }
}
