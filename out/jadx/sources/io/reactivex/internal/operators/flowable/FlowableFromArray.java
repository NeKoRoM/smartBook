package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableFromArray<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Object[] f171558c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class ArrayConditionalSubscription<T> extends BaseArraySubscription<T> {

        /* JADX INFO: renamed from: f */
        final ConditionalSubscriber f171559f;

        ArrayConditionalSubscription(ConditionalSubscriber conditionalSubscriber, Object[] objArr) {
            super(objArr);
            this.f171559f = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* JADX INFO: renamed from: a */
        void mo149684a() {
            Object[] objArr = this.f171561b;
            int length = objArr.length;
            ConditionalSubscriber conditionalSubscriber = this.f171559f;
            for (int i3 = this.f171562c; i3 != length; i3++) {
                if (this.f171563d) {
                    return;
                }
                Object obj = objArr[i3];
                if (obj == null) {
                    conditionalSubscriber.onError(new NullPointerException("The element at index " + i3 + " is null"));
                    return;
                }
                conditionalSubscriber.mo149534n(obj);
            }
            if (this.f171563d) {
                return;
            }
            conditionalSubscriber.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* JADX INFO: renamed from: b */
        void mo149685b(long j3) {
            Object[] objArr = this.f171561b;
            int length = objArr.length;
            int i3 = this.f171562c;
            ConditionalSubscriber conditionalSubscriber = this.f171559f;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j3 || i3 == length) {
                        if (i3 == length) {
                            if (this.f171563d) {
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
                        if (this.f171563d) {
                            return;
                        }
                        Object obj = objArr[i3];
                        if (obj == null) {
                            conditionalSubscriber.onError(new NullPointerException("The element at index " + i3 + " is null"));
                            return;
                        }
                        if (conditionalSubscriber.mo149534n(obj)) {
                            j4++;
                        }
                        i3++;
                    }
                }
                this.f171562c = i3;
                j3 = addAndGet(-j4);
            } while (j3 != 0);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class ArraySubscription<T> extends BaseArraySubscription<T> {

        /* JADX INFO: renamed from: f */
        final Subscriber f171560f;

        ArraySubscription(Subscriber subscriber, Object[] objArr) {
            super(objArr);
            this.f171560f = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* JADX INFO: renamed from: a */
        void mo149684a() {
            Object[] objArr = this.f171561b;
            int length = objArr.length;
            Subscriber subscriber = this.f171560f;
            for (int i3 = this.f171562c; i3 != length; i3++) {
                if (this.f171563d) {
                    return;
                }
                Object obj = objArr[i3];
                if (obj == null) {
                    subscriber.onError(new NullPointerException("The element at index " + i3 + " is null"));
                    return;
                }
                subscriber.onNext(obj);
            }
            if (this.f171563d) {
                return;
            }
            subscriber.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromArray.BaseArraySubscription
        /* JADX INFO: renamed from: b */
        void mo149685b(long j3) {
            Object[] objArr = this.f171561b;
            int length = objArr.length;
            int i3 = this.f171562c;
            Subscriber subscriber = this.f171560f;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j3 || i3 == length) {
                        if (i3 == length) {
                            if (this.f171563d) {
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
                        if (this.f171563d) {
                            return;
                        }
                        Object obj = objArr[i3];
                        if (obj == null) {
                            subscriber.onError(new NullPointerException("The element at index " + i3 + " is null"));
                            return;
                        }
                        subscriber.onNext(obj);
                        j4++;
                        i3++;
                    }
                }
                this.f171562c = i3;
                j3 = addAndGet(-j4);
            } while (j3 != 0);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static abstract class BaseArraySubscription<T> extends BasicQueueSubscription<T> {

        /* JADX INFO: renamed from: b */
        final Object[] f171561b;

        /* JADX INFO: renamed from: c */
        int f171562c;

        /* JADX INFO: renamed from: d */
        volatile boolean f171563d;

        BaseArraySubscription(Object[] objArr) {
            this.f171561b = objArr;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo149684a();

        /* JADX INFO: renamed from: b */
        abstract void mo149685b(long j3);

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f171563d = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f171562c = this.f171561b.length;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.f171562c == this.f171561b.length;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public final int mo149502j(int i3) {
            return i3 & 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final Object poll() {
            int i3 = this.f171562c;
            Object[] objArr = this.f171561b;
            if (i3 == objArr.length) {
                return null;
            }
            this.f171562c = i3 + 1;
            return ObjectHelper.m149532d(objArr[i3], "array element is null");
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            if (SubscriptionHelper.m150426j(j3) && BackpressureHelper.m150438a(this, j3) == 0) {
                if (j3 == Long.MAX_VALUE) {
                    mo149684a();
                } else {
                    mo149685b(j3);
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.mo149384e(new ArrayConditionalSubscription((ConditionalSubscriber) subscriber, this.f171558c));
        } else {
            subscriber.mo149384e(new ArraySubscription(subscriber, this.f171558c));
        }
    }
}
