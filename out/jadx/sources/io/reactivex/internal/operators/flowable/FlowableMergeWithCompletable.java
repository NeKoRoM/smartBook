package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableMergeWithCompletable<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final CompletableSource f171752d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class MergeWithSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171753b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f171754c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final OtherObserver f171755d = new OtherObserver(this);

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f171756f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicLong f171757g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        volatile boolean f171758h;

        /* JADX INFO: renamed from: i */
        volatile boolean f171759i;

        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final MergeWithSubscriber f171760b;

            OtherObserver(MergeWithSubscriber mergeWithSubscriber) {
                this.f171760b = mergeWithSubscriber;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f171760b.m149735a();
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f171760b.m149736b(th);
            }
        }

        MergeWithSubscriber(Subscriber subscriber) {
            this.f171753b = subscriber;
        }

        /* JADX INFO: renamed from: a */
        void m149735a() {
            this.f171759i = true;
            if (this.f171758h) {
                HalfSerializer.m150461b(this.f171753b, this, this.f171756f);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149736b(Throwable th) {
            SubscriptionHelper.m150419a(this.f171754c);
            HalfSerializer.m150463d(this.f171753b, th, this, this.f171756f);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f171754c);
            DisposableHelper.m149487a(this.f171755d);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f171754c, this.f171757g, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171758h = true;
            if (this.f171759i) {
                HalfSerializer.m150461b(this.f171753b, this, this.f171756f);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f171755d);
            HalfSerializer.m150463d(this.f171753b, th, this, this.f171756f);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            HalfSerializer.m150465f(this.f171753b, obj, this, this.f171756f);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f171754c, this.f171757g, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        MergeWithSubscriber mergeWithSubscriber = new MergeWithSubscriber(subscriber);
        subscriber.mo149384e(mergeWithSubscriber);
        this.f171006c.m149379v(mergeWithSubscriber);
        this.f171752d.mo149356b(mergeWithSubscriber.f171755d);
    }
}
