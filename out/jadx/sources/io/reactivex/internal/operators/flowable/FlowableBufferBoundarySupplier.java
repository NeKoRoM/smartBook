package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {

    /* JADX INFO: renamed from: d */
    final Callable f171119d;

    /* JADX INFO: renamed from: f */
    final Callable f171120f;

    /* JADX INFO: loaded from: classes14.dex */
    static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {

        /* JADX INFO: renamed from: c */
        final BufferBoundarySupplierSubscriber f171121c;

        /* JADX INFO: renamed from: d */
        boolean f171122d;

        BufferBoundarySubscriber(BufferBoundarySupplierSubscriber bufferBoundarySupplierSubscriber) {
            this.f171121c = bufferBoundarySupplierSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171122d) {
                return;
            }
            this.f171122d = true;
            this.f171121c.m149599q();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171122d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171122d = true;
                this.f171121c.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171122d) {
                return;
            }
            this.f171122d = true;
            m150642a();
            this.f171121c.m149599q();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class BufferBoundarySupplierSubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Subscription, Disposable {

        /* JADX INFO: renamed from: j */
        final Callable f171123j;

        /* JADX INFO: renamed from: k */
        final Callable f171124k;

        /* JADX INFO: renamed from: l */
        Subscription f171125l;

        /* JADX INFO: renamed from: m */
        final AtomicReference f171126m;

        /* JADX INFO: renamed from: n */
        Collection f171127n;

        BufferBoundarySupplierSubscriber(Subscriber subscriber, Callable callable, Callable callable2) {
            super(subscriber, new MpscLinkedQueue());
            this.f171126m = new AtomicReference();
            this.f171123j = callable;
            this.f171124k = callable2;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f175000g) {
                return;
            }
            this.f175000g = true;
            this.f171125l.cancel();
            m149598p();
            if (m150401i()) {
                this.f174999f.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171126m.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171125l.cancel();
            m149598p();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171125l, subscription)) {
                this.f171125l = subscription;
                Subscriber subscriber = this.f174998d;
                try {
                    this.f171127n = (Collection) ObjectHelper.m149532d(this.f171123j.call(), "The buffer supplied is null");
                    try {
                        Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171124k.call(), "The boundary publisher supplied is null");
                        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                        this.f171126m.set(bufferBoundarySubscriber);
                        subscriber.mo149384e(this);
                        if (this.f175000g) {
                            return;
                        }
                        subscription.request(Long.MAX_VALUE);
                        publisher.mo149366f(bufferBoundarySubscriber);
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f175000g = true;
                        subscription.cancel();
                        EmptySubscription.m150412b(th, subscriber);
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    this.f175000g = true;
                    subscription.cancel();
                    EmptySubscription.m150412b(th2, subscriber);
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
                    Collection collection = this.f171127n;
                    if (collection == null) {
                        return;
                    }
                    this.f171127n = null;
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
                    Collection collection = this.f171127n;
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
        void m149598p() {
            DisposableHelper.m149487a(this.f171126m);
        }

        /* JADX INFO: renamed from: q */
        void m149599q() {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f171123j.call(), "The buffer supplied is null");
                try {
                    Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171124k.call(), "The boundary publisher supplied is null");
                    BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                    if (DisposableHelper.m149489c(this.f171126m, bufferBoundarySubscriber)) {
                        synchronized (this) {
                            try {
                                Collection collection2 = this.f171127n;
                                if (collection2 == null) {
                                    return;
                                }
                                this.f171127n = collection;
                                publisher.mo149366f(bufferBoundarySubscriber);
                                m150403k(collection2, false, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    this.f175000g = true;
                    this.f171125l.cancel();
                    this.f174998d.onError(th2);
                }
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                cancel();
                this.f174998d.onError(th3);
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
        this.f171006c.m149379v(new BufferBoundarySupplierSubscriber(new SerializedSubscriber(subscriber), this.f171120f, this.f171119d));
    }
}
