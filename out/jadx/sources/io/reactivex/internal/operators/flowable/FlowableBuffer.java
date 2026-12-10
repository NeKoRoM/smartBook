package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, C> {

    /* JADX INFO: renamed from: d */
    final int f171070d;

    /* JADX INFO: renamed from: f */
    final int f171071f;

    /* JADX INFO: renamed from: g */
    final Callable f171072g;

    /* JADX INFO: loaded from: classes7.dex */
    static final class PublisherBufferExactSubscriber<T, C extends Collection<? super T>> implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171073b;

        /* JADX INFO: renamed from: c */
        final Callable f171074c;

        /* JADX INFO: renamed from: d */
        final int f171075d;

        /* JADX INFO: renamed from: f */
        Collection f171076f;

        /* JADX INFO: renamed from: g */
        Subscription f171077g;

        /* JADX INFO: renamed from: h */
        boolean f171078h;

        /* JADX INFO: renamed from: i */
        int f171079i;

        PublisherBufferExactSubscriber(Subscriber subscriber, int i3, Callable callable) {
            this.f171073b = subscriber;
            this.f171075d = i3;
            this.f171074c = callable;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171077g.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171077g, subscription)) {
                this.f171077g = subscription;
                this.f171073b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171078h) {
                return;
            }
            this.f171078h = true;
            Collection collection = this.f171076f;
            if (collection != null && !collection.isEmpty()) {
                this.f171073b.onNext(collection);
            }
            this.f171073b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171078h) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171078h = true;
                this.f171073b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171078h) {
                return;
            }
            Collection collection = this.f171076f;
            if (collection == null) {
                try {
                    collection = (Collection) ObjectHelper.m149532d(this.f171074c.call(), "The bufferSupplier returned a null buffer");
                    this.f171076f = collection;
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            collection.add(obj);
            int i3 = this.f171079i + 1;
            if (i3 != this.f171075d) {
                this.f171079i = i3;
                return;
            }
            this.f171079i = 0;
            this.f171076f = null;
            this.f171073b.onNext(collection);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                this.f171077g.request(BackpressureHelper.m150441d(j3, this.f171075d));
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements FlowableSubscriber<T>, Subscription, BooleanSupplier {

        /* JADX INFO: renamed from: b */
        final Subscriber f171080b;

        /* JADX INFO: renamed from: c */
        final Callable f171081c;

        /* JADX INFO: renamed from: d */
        final int f171082d;

        /* JADX INFO: renamed from: f */
        final int f171083f;

        /* JADX INFO: renamed from: i */
        Subscription f171086i;

        /* JADX INFO: renamed from: j */
        boolean f171087j;

        /* JADX INFO: renamed from: k */
        int f171088k;

        /* JADX INFO: renamed from: l */
        volatile boolean f171089l;

        /* JADX INFO: renamed from: m */
        long f171090m;

        /* JADX INFO: renamed from: h */
        final AtomicBoolean f171085h = new AtomicBoolean();

        /* JADX INFO: renamed from: g */
        final ArrayDeque f171084g = new ArrayDeque();

        PublisherBufferOverlappingSubscriber(Subscriber subscriber, int i3, int i4, Callable callable) {
            this.f171080b = subscriber;
            this.f171082d = i3;
            this.f171083f = i4;
            this.f171081c = callable;
        }

        @Override // io.reactivex.functions.BooleanSupplier
        /* JADX INFO: renamed from: a */
        public boolean mo149477a() {
            return this.f171089l;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171089l = true;
            this.f171086i.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171086i, subscription)) {
                this.f171086i = subscription;
                this.f171080b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171087j) {
                return;
            }
            this.f171087j = true;
            long j3 = this.f171090m;
            if (j3 != 0) {
                BackpressureHelper.m150442e(this, j3);
            }
            QueueDrainHelper.m150497g(this.f171080b, this.f171084g, this, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171087j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171087j = true;
            this.f171084g.clear();
            this.f171080b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171087j) {
                return;
            }
            ArrayDeque arrayDeque = this.f171084g;
            int i3 = this.f171088k;
            int i4 = i3 + 1;
            if (i3 == 0) {
                try {
                    arrayDeque.offer((Collection) ObjectHelper.m149532d(this.f171081c.call(), "The bufferSupplier returned a null buffer"));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            Collection collection = (Collection) arrayDeque.peek();
            if (collection != null && collection.size() + 1 == this.f171082d) {
                arrayDeque.poll();
                collection.add(obj);
                this.f171090m++;
                this.f171080b.onNext(collection);
            }
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).add(obj);
            }
            if (i4 == this.f171083f) {
                i4 = 0;
            }
            this.f171088k = i4;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (!SubscriptionHelper.m150426j(j3) || QueueDrainHelper.m150499i(j3, this.f171080b, this.f171084g, this, this)) {
                return;
            }
            if (this.f171085h.get() || !this.f171085h.compareAndSet(false, true)) {
                this.f171086i.request(BackpressureHelper.m150441d(this.f171083f, j3));
            } else {
                this.f171086i.request(BackpressureHelper.m150440c(this.f171082d, BackpressureHelper.m150441d(this.f171083f, j3 - 1)));
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171091b;

        /* JADX INFO: renamed from: c */
        final Callable f171092c;

        /* JADX INFO: renamed from: d */
        final int f171093d;

        /* JADX INFO: renamed from: f */
        final int f171094f;

        /* JADX INFO: renamed from: g */
        Collection f171095g;

        /* JADX INFO: renamed from: h */
        Subscription f171096h;

        /* JADX INFO: renamed from: i */
        boolean f171097i;

        /* JADX INFO: renamed from: j */
        int f171098j;

        PublisherBufferSkipSubscriber(Subscriber subscriber, int i3, int i4, Callable callable) {
            this.f171091b = subscriber;
            this.f171093d = i3;
            this.f171094f = i4;
            this.f171092c = callable;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171096h.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171096h, subscription)) {
                this.f171096h = subscription;
                this.f171091b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171097i) {
                return;
            }
            this.f171097i = true;
            Collection collection = this.f171095g;
            this.f171095g = null;
            if (collection != null) {
                this.f171091b.onNext(collection);
            }
            this.f171091b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171097i) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171097i = true;
            this.f171095g = null;
            this.f171091b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171097i) {
                return;
            }
            Collection collection = this.f171095g;
            int i3 = this.f171098j;
            int i4 = i3 + 1;
            if (i3 == 0) {
                try {
                    collection = (Collection) ObjectHelper.m149532d(this.f171092c.call(), "The bufferSupplier returned a null buffer");
                    this.f171095g = collection;
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            if (collection != null) {
                collection.add(obj);
                if (collection.size() == this.f171093d) {
                    this.f171095g = null;
                    this.f171091b.onNext(collection);
                }
            }
            if (i4 == this.f171094f) {
                i4 = 0;
            }
            this.f171098j = i4;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                if (get() != 0 || !compareAndSet(0, 1)) {
                    this.f171096h.request(BackpressureHelper.m150441d(this.f171094f, j3));
                    return;
                }
                this.f171096h.request(BackpressureHelper.m150440c(BackpressureHelper.m150441d(j3, this.f171093d), BackpressureHelper.m150441d(this.f171094f - this.f171093d, j3 - 1)));
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        int i3 = this.f171070d;
        int i4 = this.f171071f;
        if (i3 == i4) {
            this.f171006c.m149379v(new PublisherBufferExactSubscriber(subscriber, i3, this.f171072g));
        } else if (i4 > i3) {
            this.f171006c.m149379v(new PublisherBufferSkipSubscriber(subscriber, this.f171070d, this.f171071f, this.f171072g));
        } else {
            this.f171006c.m149379v(new PublisherBufferOverlappingSubscriber(subscriber, this.f171070d, this.f171071f, this.f171072g));
        }
    }
}
