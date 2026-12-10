package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class ParallelFilterTry<T> extends ParallelFlowable<T> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174430a;

    /* JADX INFO: renamed from: b */
    final Predicate f174431b;

    /* JADX INFO: renamed from: c */
    final BiFunction f174432c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.ParallelFilterTry$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C247681 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f174433a;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            f174433a = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f174433a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f174433a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static abstract class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Predicate f174434b;

        /* JADX INFO: renamed from: c */
        final BiFunction f174435c;

        /* JADX INFO: renamed from: d */
        Subscription f174436d;

        /* JADX INFO: renamed from: f */
        boolean f174437f;

        BaseFilterSubscriber(Predicate predicate, BiFunction biFunction) {
            this.f174434b = predicate;
            this.f174435c = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f174436d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (mo149534n(obj) || this.f174437f) {
                return;
            }
            this.f174436d.request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j3) {
            this.f174436d.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T> {

        /* JADX INFO: renamed from: g */
        final ConditionalSubscriber f174438g;

        ParallelFilterConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Predicate predicate, BiFunction biFunction) {
            super(predicate, biFunction);
            this.f174438g = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174436d, subscription)) {
                this.f174436d = subscription;
                this.f174438g.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            int i3;
            int i4 = 2;
            if (!this.f174437f) {
                long j3 = 0;
                do {
                    try {
                        return this.f174434b.test(obj) && this.f174438g.mo149534n(obj);
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        try {
                            j3++;
                            i3 = C247681.f174433a[((ParallelFailureHandling) ObjectHelper.m149532d(this.f174435c.apply(Long.valueOf(j3), th), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            cancel();
                            Throwable[] thArr = new Throwable[i4];
                            thArr[0] = th;
                            thArr[1] = th2;
                            onError(new CompositeException(thArr));
                        }
                    }
                } while (i3 == 1);
                if (i3 != i4) {
                    if (i3 != 3) {
                        cancel();
                        onError(th);
                        return false;
                    }
                    cancel();
                    onComplete();
                }
                return false;
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174437f) {
                return;
            }
            this.f174437f = true;
            this.f174438g.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174437f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174437f = true;
                this.f174438g.onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T> {

        /* JADX INFO: renamed from: g */
        final Subscriber f174439g;

        ParallelFilterSubscriber(Subscriber subscriber, Predicate predicate, BiFunction biFunction) {
            super(predicate, biFunction);
            this.f174439g = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174436d, subscription)) {
                this.f174436d = subscription;
                this.f174439g.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            int i3;
            int i4 = 2;
            if (!this.f174437f) {
                long j3 = 0;
                do {
                    try {
                        if (!this.f174434b.test(obj)) {
                            return false;
                        }
                        this.f174439g.onNext(obj);
                        return true;
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        try {
                            j3++;
                            i3 = C247681.f174433a[((ParallelFailureHandling) ObjectHelper.m149532d(this.f174435c.apply(Long.valueOf(j3), th), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            cancel();
                            Throwable[] thArr = new Throwable[i4];
                            thArr[0] = th;
                            thArr[1] = th2;
                            onError(new CompositeException(thArr));
                        }
                    }
                } while (i3 == 1);
                if (i3 != i4) {
                    if (i3 != 3) {
                        cancel();
                        onError(th);
                        return false;
                    }
                    cancel();
                    onComplete();
                }
                return false;
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174437f) {
                return;
            }
            this.f174437f = true;
            this.f174439g.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174437f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174437f = true;
                this.f174439g.onError(th);
            }
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174430a.mo150253a();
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
                    subscriberArr2[i3] = new ParallelFilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.f174431b, this.f174432c);
                } else {
                    subscriberArr2[i3] = new ParallelFilterSubscriber(subscriber, this.f174431b, this.f174432c);
                }
            }
            this.f174430a.mo150254b(subscriberArr2);
        }
    }
}
