package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableGenerate<T, S> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Callable f171578c;

    /* JADX INFO: renamed from: d */
    final BiFunction f171579d;

    /* JADX INFO: renamed from: f */
    final Consumer f171580f;

    /* JADX INFO: loaded from: classes3.dex */
    static final class GeneratorSubscription<T, S> extends AtomicLong implements Emitter<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171581b;

        /* JADX INFO: renamed from: c */
        final BiFunction f171582c;

        /* JADX INFO: renamed from: d */
        final Consumer f171583d;

        /* JADX INFO: renamed from: f */
        Object f171584f;

        /* JADX INFO: renamed from: g */
        volatile boolean f171585g;

        /* JADX INFO: renamed from: h */
        boolean f171586h;

        /* JADX INFO: renamed from: i */
        boolean f171587i;

        GeneratorSubscription(Subscriber subscriber, BiFunction biFunction, Consumer consumer, Object obj) {
            this.f171581b = subscriber;
            this.f171582c = biFunction;
            this.f171583d = consumer;
            this.f171584f = obj;
        }

        /* JADX INFO: renamed from: a */
        private void m149689a(Object obj) {
            try {
                this.f171583d.accept(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m149690b(Throwable th) {
            if (this.f171586h) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f171586h = true;
            this.f171581b.onError(th);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171585g) {
                return;
            }
            this.f171585g = true;
            if (BackpressureHelper.m150438a(this, 1L) == 0) {
                Object obj = this.f171584f;
                this.f171584f = null;
                m149689a(obj);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3) && BackpressureHelper.m150438a(this, j3) == 0) {
                Object objApply = this.f171584f;
                BiFunction biFunction = this.f171582c;
                do {
                    long j4 = 0;
                    while (true) {
                        if (j4 == j3) {
                            j3 = get();
                            if (j4 == j3) {
                                break;
                            }
                        } else {
                            if (this.f171585g) {
                                this.f171584f = null;
                                m149689a(objApply);
                                return;
                            }
                            this.f171587i = false;
                            try {
                                objApply = biFunction.apply(objApply, this);
                                if (this.f171586h) {
                                    this.f171585g = true;
                                    this.f171584f = null;
                                    m149689a(objApply);
                                    return;
                                }
                                j4++;
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f171585g = true;
                                this.f171584f = null;
                                m149690b(th);
                                m149689a(objApply);
                                return;
                            }
                        }
                    }
                    this.f171584f = objApply;
                    j3 = addAndGet(-j4);
                } while (j3 != 0);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        try {
            subscriber.mo149384e(new GeneratorSubscription(subscriber, this.f171579d, this.f171580f, this.f171578c.call()));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
