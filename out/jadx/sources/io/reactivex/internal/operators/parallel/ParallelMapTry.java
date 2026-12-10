package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class ParallelMapTry<T, R> extends ParallelFlowable<R> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174490a;

    /* JADX INFO: renamed from: b */
    final Function f174491b;

    /* JADX INFO: renamed from: c */
    final BiFunction f174492c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.ParallelMapTry$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C247691 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f174493a;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            f174493a = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f174493a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f174493a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class ParallelMapTryConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final ConditionalSubscriber f174494b;

        /* JADX INFO: renamed from: c */
        final Function f174495c;

        /* JADX INFO: renamed from: d */
        final BiFunction f174496d;

        /* JADX INFO: renamed from: f */
        Subscription f174497f;

        /* JADX INFO: renamed from: g */
        boolean f174498g;

        ParallelMapTryConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Function function, BiFunction biFunction) {
            this.f174494b = conditionalSubscriber;
            this.f174495c = function;
            this.f174496d = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174497f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174497f, subscription)) {
                this.f174497f = subscription;
                this.f174494b.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            int i3;
            if (this.f174498g) {
                return false;
            }
            long j3 = 0;
            do {
                try {
                    return this.f174494b.mo149534n(ObjectHelper.m149532d(this.f174495c.apply(obj), "The mapper returned a null value"));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    try {
                        j3++;
                        i3 = C247691.f174493a[((ParallelFailureHandling) ObjectHelper.m149532d(this.f174496d.apply(Long.valueOf(j3), th), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        cancel();
                        onError(new CompositeException(th, th2));
                        return false;
                    }
                }
            } while (i3 == 1);
            if (i3 != 2) {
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

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174498g) {
                return;
            }
            this.f174498g = true;
            this.f174494b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174498g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174498g = true;
                this.f174494b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj) || this.f174498g) {
                return;
            }
            this.f174497f.request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f174497f.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class ParallelMapTrySubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f174499b;

        /* JADX INFO: renamed from: c */
        final Function f174500c;

        /* JADX INFO: renamed from: d */
        final BiFunction f174501d;

        /* JADX INFO: renamed from: f */
        Subscription f174502f;

        /* JADX INFO: renamed from: g */
        boolean f174503g;

        ParallelMapTrySubscriber(Subscriber subscriber, Function function, BiFunction biFunction) {
            this.f174499b = subscriber;
            this.f174500c = function;
            this.f174501d = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174502f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174502f, subscription)) {
                this.f174502f = subscription;
                this.f174499b.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            int i3;
            if (this.f174503g) {
                return false;
            }
            long j3 = 0;
            do {
                try {
                    this.f174499b.onNext(ObjectHelper.m149532d(this.f174500c.apply(obj), "The mapper returned a null value"));
                    return true;
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    try {
                        j3++;
                        i3 = C247691.f174493a[((ParallelFailureHandling) ObjectHelper.m149532d(this.f174501d.apply(Long.valueOf(j3), th), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        cancel();
                        onError(new CompositeException(th, th2));
                        return false;
                    }
                }
            } while (i3 == 1);
            if (i3 != 2) {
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

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174503g) {
                return;
            }
            this.f174503g = true;
            this.f174499b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174503g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174503g = true;
                this.f174499b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj) || this.f174503g) {
                return;
            }
            this.f174502f.request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f174502f.request(j3);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174490a.mo150253a();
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
                    subscriberArr2[i3] = new ParallelMapTryConditionalSubscriber((ConditionalSubscriber) subscriber, this.f174491b, this.f174492c);
                } else {
                    subscriberArr2[i3] = new ParallelMapTrySubscriber(subscriber, this.f174491b, this.f174492c);
                }
            }
            this.f174490a.mo150254b(subscriberArr2);
        }
    }
}
