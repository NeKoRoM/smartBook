package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Iterator;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableFromIterable<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Iterable f171568c;

    /* JADX INFO: loaded from: classes14.dex */
    static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {

        /* JADX INFO: renamed from: b */
        Iterator f171569b;

        /* JADX INFO: renamed from: c */
        volatile boolean f171570c;

        /* JADX INFO: renamed from: d */
        boolean f171571d;

        BaseRangeSubscription(Iterator it) {
            this.f171569b = it;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo149687a();

        /* JADX INFO: renamed from: b */
        abstract void mo149688b(long j3);

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f171570c = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.f171569b = null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            Iterator it = this.f171569b;
            return it == null || !it.hasNext();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public final int mo149502j(int i3) {
            return i3 & 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final Object poll() {
            Iterator it = this.f171569b;
            if (it == null) {
                return null;
            }
            if (!this.f171571d) {
                this.f171571d = true;
            } else if (!it.hasNext()) {
                return null;
            }
            return ObjectHelper.m149532d(this.f171569b.next(), "Iterator.next() returned a null value");
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            if (SubscriptionHelper.m150426j(j3) && BackpressureHelper.m150438a(this, j3) == 0) {
                if (j3 == Long.MAX_VALUE) {
                    mo149687a();
                } else {
                    mo149688b(j3);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {

        /* JADX INFO: renamed from: f */
        final ConditionalSubscriber f171572f;

        IteratorConditionalSubscription(ConditionalSubscriber conditionalSubscriber, Iterator it) {
            super(it);
            this.f171572f = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* JADX INFO: renamed from: a */
        void mo149687a() {
            Iterator it = this.f171569b;
            ConditionalSubscriber conditionalSubscriber = this.f171572f;
            while (!this.f171570c) {
                try {
                    Object next = it.next();
                    if (this.f171570c) {
                        return;
                    }
                    if (next == null) {
                        conditionalSubscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    conditionalSubscriber.mo149534n(next);
                    if (this.f171570c) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f171570c) {
                                return;
                            }
                            conditionalSubscriber.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        conditionalSubscriber.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    conditionalSubscriber.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* JADX INFO: renamed from: b */
        void mo149688b(long j3) {
            Iterator it = this.f171569b;
            ConditionalSubscriber conditionalSubscriber = this.f171572f;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j3) {
                        j3 = get();
                        if (j4 == j3) {
                            break;
                        }
                    } else {
                        if (this.f171570c) {
                            return;
                        }
                        try {
                            Object next = it.next();
                            if (this.f171570c) {
                                return;
                            }
                            if (next == null) {
                                conditionalSubscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zMo149534n = conditionalSubscriber.mo149534n(next);
                            if (this.f171570c) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f171570c) {
                                        return;
                                    }
                                    conditionalSubscriber.onComplete();
                                    return;
                                } else if (zMo149534n) {
                                    j4++;
                                }
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                conditionalSubscriber.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            conditionalSubscriber.onError(th2);
                            return;
                        }
                    }
                }
                j3 = addAndGet(-j4);
            } while (j3 != 0);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {

        /* JADX INFO: renamed from: f */
        final Subscriber f171573f;

        IteratorSubscription(Subscriber subscriber, Iterator it) {
            super(it);
            this.f171573f = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* JADX INFO: renamed from: a */
        void mo149687a() {
            Iterator it = this.f171569b;
            Subscriber subscriber = this.f171573f;
            while (!this.f171570c) {
                try {
                    Object next = it.next();
                    if (this.f171570c) {
                        return;
                    }
                    if (next == null) {
                        subscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    subscriber.onNext(next);
                    if (this.f171570c) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f171570c) {
                                return;
                            }
                            subscriber.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        subscriber.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    subscriber.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /* JADX INFO: renamed from: b */
        void mo149688b(long j3) {
            Iterator it = this.f171569b;
            Subscriber subscriber = this.f171573f;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j3) {
                        j3 = get();
                        if (j4 == j3) {
                            break;
                        }
                    } else {
                        if (this.f171570c) {
                            return;
                        }
                        try {
                            Object next = it.next();
                            if (this.f171570c) {
                                return;
                            }
                            if (next == null) {
                                subscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            subscriber.onNext(next);
                            if (this.f171570c) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f171570c) {
                                        return;
                                    }
                                    subscriber.onComplete();
                                    return;
                                }
                                j4++;
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                subscriber.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                j3 = addAndGet(-j4);
            } while (j3 != 0);
        }
    }

    public FlowableFromIterable(Iterable iterable) {
        this.f171568c = iterable;
    }

    /* JADX INFO: renamed from: z */
    public static void m149686z(Subscriber subscriber, Iterator it) {
        try {
            if (!it.hasNext()) {
                EmptySubscription.m150411a(subscriber);
            } else if (subscriber instanceof ConditionalSubscriber) {
                subscriber.mo149384e(new IteratorConditionalSubscription((ConditionalSubscriber) subscriber, it));
            } else {
                subscriber.mo149384e(new IteratorSubscription(subscriber, it));
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        try {
            m149686z(subscriber, this.f171568c.iterator());
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
