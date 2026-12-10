package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class ParallelDoOnNextTry<T> extends ParallelFlowable<T> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174409a;

    /* JADX INFO: renamed from: b */
    final Consumer f174410b;

    /* JADX INFO: renamed from: c */
    final BiFunction f174411c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.ParallelDoOnNextTry$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C247671 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f174412a;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            f174412a = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f174412a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f174412a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class ParallelDoOnNextConditionalSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final ConditionalSubscriber f174413b;

        /* JADX INFO: renamed from: c */
        final Consumer f174414c;

        /* JADX INFO: renamed from: d */
        final BiFunction f174415d;

        /* JADX INFO: renamed from: f */
        Subscription f174416f;

        /* JADX INFO: renamed from: g */
        boolean f174417g;

        ParallelDoOnNextConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Consumer consumer, BiFunction biFunction) {
            this.f174413b = conditionalSubscriber;
            this.f174414c = consumer;
            this.f174415d = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174416f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174416f, subscription)) {
                this.f174416f = subscription;
                this.f174413b.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            int i3;
            if (this.f174417g) {
                return false;
            }
            long j3 = 0;
            do {
                try {
                    this.f174414c.accept(obj);
                    return this.f174413b.mo149534n(obj);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    try {
                        j3++;
                        i3 = C247671.f174412a[((ParallelFailureHandling) ObjectHelper.m149532d(this.f174415d.apply(Long.valueOf(j3), th), "The errorHandler returned a null item")).ordinal()];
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
            if (this.f174417g) {
                return;
            }
            this.f174417g = true;
            this.f174413b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174417g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174417g = true;
                this.f174413b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj) || this.f174417g) {
                return;
            }
            this.f174416f.request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f174416f.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class ParallelDoOnNextSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f174418b;

        /* JADX INFO: renamed from: c */
        final Consumer f174419c;

        /* JADX INFO: renamed from: d */
        final BiFunction f174420d;

        /* JADX INFO: renamed from: f */
        Subscription f174421f;

        /* JADX INFO: renamed from: g */
        boolean f174422g;

        ParallelDoOnNextSubscriber(Subscriber subscriber, Consumer consumer, BiFunction biFunction) {
            this.f174418b = subscriber;
            this.f174419c = consumer;
            this.f174420d = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174421f.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174421f, subscription)) {
                this.f174421f = subscription;
                this.f174418b.mo149384e(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            int i3;
            if (this.f174422g) {
                return false;
            }
            long j3 = 0;
            do {
                try {
                    this.f174419c.accept(obj);
                    this.f174418b.onNext(obj);
                    return true;
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    try {
                        j3++;
                        i3 = C247671.f174412a[((ParallelFailureHandling) ObjectHelper.m149532d(this.f174420d.apply(Long.valueOf(j3), th), "The errorHandler returned a null item")).ordinal()];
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
            if (this.f174422g) {
                return;
            }
            this.f174422g = true;
            this.f174418b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174422g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174422g = true;
                this.f174418b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj)) {
                return;
            }
            this.f174421f.request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f174421f.request(j3);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174409a.mo150253a();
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
                    subscriberArr2[i3] = new ParallelDoOnNextConditionalSubscriber((ConditionalSubscriber) subscriber, this.f174410b, this.f174411c);
                } else {
                    subscriberArr2[i3] = new ParallelDoOnNextSubscriber(subscriber, this.f174410b, this.f174411c);
                }
            }
            this.f174409a.mo150254b(subscriberArr2);
        }
    }
}
