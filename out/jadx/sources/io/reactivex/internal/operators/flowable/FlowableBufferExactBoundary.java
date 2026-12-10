package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class FlowableBufferExactBoundary<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {

    /* JADX INFO: renamed from: d */
    final Publisher f171128d;

    /* JADX INFO: renamed from: f */
    final Callable f171129f;

    /* JADX INFO: loaded from: classes6.dex */
    static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {

        /* JADX INFO: renamed from: c */
        final BufferExactBoundarySubscriber f171130c;

        BufferBoundarySubscriber(BufferExactBoundarySubscriber bufferExactBoundarySubscriber) {
            this.f171130c = bufferExactBoundarySubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171130c.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171130c.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171130c.m149601p();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class BufferExactBoundarySubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Subscription, Disposable {

        /* JADX INFO: renamed from: j */
        final Callable f171131j;

        /* JADX INFO: renamed from: k */
        final Publisher f171132k;

        /* JADX INFO: renamed from: l */
        Subscription f171133l;

        /* JADX INFO: renamed from: m */
        Disposable f171134m;

        /* JADX INFO: renamed from: n */
        Collection f171135n;

        BufferExactBoundarySubscriber(Subscriber subscriber, Callable callable, Publisher publisher) {
            super(subscriber, new MpscLinkedQueue());
            this.f171131j = callable;
            this.f171132k = publisher;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f175000g) {
                return;
            }
            this.f175000g = true;
            this.f171134m.dispose();
            this.f171133l.cancel();
            if (m150401i()) {
                this.f174999f.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f175000g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171133l, subscription)) {
                this.f171133l = subscription;
                try {
                    this.f171135n = (Collection) ObjectHelper.m149532d(this.f171131j.call(), "The buffer supplied is null");
                    BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                    this.f171134m = bufferBoundarySubscriber;
                    this.f174998d.mo149384e(this);
                    if (this.f175000g) {
                        return;
                    }
                    subscription.request(Long.MAX_VALUE);
                    this.f171132k.mo149366f(bufferBoundarySubscriber);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f175000g = true;
                    subscription.cancel();
                    EmptySubscription.m150412b(th, this.f174998d);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean mo149596h(Subscriber subscriber, Collection collection) {
            this.f174998d.onNext(collection);
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            synchronized (this) {
                try {
                    Collection collection = this.f171135n;
                    if (collection == null) {
                        return;
                    }
                    this.f171135n = null;
                    this.f174999f.offer(collection);
                    this.f175001h = true;
                    if (m150401i()) {
                        QueueDrainHelper.m150495e(this.f174999f, this.f174998d, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            cancel();
            this.f174998d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f171135n;
                    if (collection == null) {
                        return;
                    }
                    collection.add(obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: p */
        void m149601p() {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f171131j.call(), "The buffer supplied is null");
                synchronized (this) {
                    try {
                        Collection collection2 = this.f171135n;
                        if (collection2 == null) {
                            return;
                        }
                        this.f171135n = collection;
                        m150403k(collection2, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                cancel();
                this.f174998d.onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new BufferExactBoundarySubscriber(new SerializedSubscriber(subscriber), this.f171129f, this.f171128d));
    }
}
