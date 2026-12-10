package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableBufferTimed<T, U extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, U> {

    /* JADX INFO: renamed from: d */
    final long f171136d;

    /* JADX INFO: renamed from: f */
    final long f171137f;

    /* JADX INFO: renamed from: g */
    final TimeUnit f171138g;

    /* JADX INFO: renamed from: h */
    final Scheduler f171139h;

    /* JADX INFO: renamed from: i */
    final Callable f171140i;

    /* JADX INFO: renamed from: j */
    final int f171141j;

    /* JADX INFO: renamed from: k */
    final boolean f171142k;

    /* JADX INFO: loaded from: classes2.dex */
    static final class BufferExactBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {

        /* JADX INFO: renamed from: j */
        final Callable f171143j;

        /* JADX INFO: renamed from: k */
        final long f171144k;

        /* JADX INFO: renamed from: l */
        final TimeUnit f171145l;

        /* JADX INFO: renamed from: m */
        final int f171146m;

        /* JADX INFO: renamed from: n */
        final boolean f171147n;

        /* JADX INFO: renamed from: o */
        final Scheduler.Worker f171148o;

        /* JADX INFO: renamed from: p */
        Collection f171149p;

        /* JADX INFO: renamed from: q */
        Disposable f171150q;

        /* JADX INFO: renamed from: r */
        Subscription f171151r;

        /* JADX INFO: renamed from: s */
        long f171152s;

        /* JADX INFO: renamed from: t */
        long f171153t;

        BufferExactBoundedSubscriber(Subscriber subscriber, Callable callable, long j3, TimeUnit timeUnit, int i3, boolean z2, Scheduler.Worker worker) {
            super(subscriber, new MpscLinkedQueue());
            this.f171143j = callable;
            this.f171144k = j3;
            this.f171145l = timeUnit;
            this.f171146m = i3;
            this.f171147n = z2;
            this.f171148o = worker;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f175000g) {
                return;
            }
            this.f175000g = true;
            dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171148o.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            synchronized (this) {
                this.f171149p = null;
            }
            this.f171151r.cancel();
            this.f171148o.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171151r, subscription)) {
                this.f171151r = subscription;
                try {
                    this.f171149p = (Collection) ObjectHelper.m149532d(this.f171143j.call(), "The supplied buffer is null");
                    this.f174998d.mo149384e(this);
                    Scheduler.Worker worker = this.f171148o;
                    long j3 = this.f171144k;
                    this.f171150q = worker.mo149439e(this, j3, j3, this.f171145l);
                    subscription.request(Long.MAX_VALUE);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f171148o.dispose();
                    subscription.cancel();
                    EmptySubscription.m150412b(th, this.f174998d);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean mo149596h(Subscriber subscriber, Collection collection) {
            subscriber.onNext(collection);
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Collection collection;
            synchronized (this) {
                collection = this.f171149p;
                this.f171149p = null;
            }
            if (collection != null) {
                this.f174999f.offer(collection);
                this.f175001h = true;
                if (m150401i()) {
                    QueueDrainHelper.m150495e(this.f174999f, this.f174998d, false, this, this);
                }
                this.f171148o.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            synchronized (this) {
                this.f171149p = null;
            }
            this.f174998d.onError(th);
            this.f171148o.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f171149p;
                    if (collection == null) {
                        return;
                    }
                    collection.add(obj);
                    if (collection.size() < this.f171146m) {
                        return;
                    }
                    this.f171149p = null;
                    this.f171152s++;
                    if (this.f171147n) {
                        this.f171150q.dispose();
                    }
                    m150404l(collection, false, this);
                    try {
                        Collection collection2 = (Collection) ObjectHelper.m149532d(this.f171143j.call(), "The supplied buffer is null");
                        synchronized (this) {
                            this.f171149p = collection2;
                            this.f171153t++;
                        }
                        if (this.f171147n) {
                            Scheduler.Worker worker = this.f171148o;
                            long j3 = this.f171144k;
                            this.f171150q = worker.mo149439e(this, j3, j3, this.f171145l);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        cancel();
                        this.f174998d.onError(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f171143j.call(), "The supplied buffer is null");
                synchronized (this) {
                    Collection collection2 = this.f171149p;
                    if (collection2 != null && this.f171152s == this.f171153t) {
                        this.f171149p = collection;
                        m150404l(collection2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                this.f174998d.onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class BufferExactUnboundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {

        /* JADX INFO: renamed from: j */
        final Callable f171154j;

        /* JADX INFO: renamed from: k */
        final long f171155k;

        /* JADX INFO: renamed from: l */
        final TimeUnit f171156l;

        /* JADX INFO: renamed from: m */
        final Scheduler f171157m;

        /* JADX INFO: renamed from: n */
        Subscription f171158n;

        /* JADX INFO: renamed from: o */
        Collection f171159o;

        /* JADX INFO: renamed from: p */
        final AtomicReference f171160p;

        BufferExactUnboundedSubscriber(Subscriber subscriber, Callable callable, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, new MpscLinkedQueue());
            this.f171160p = new AtomicReference();
            this.f171154j = callable;
            this.f171155k = j3;
            this.f171156l = timeUnit;
            this.f171157m = scheduler;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f175000g = true;
            this.f171158n.cancel();
            DisposableHelper.m149487a(this.f171160p);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171160p.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171158n, subscription)) {
                this.f171158n = subscription;
                try {
                    this.f171159o = (Collection) ObjectHelper.m149532d(this.f171154j.call(), "The supplied buffer is null");
                    this.f174998d.mo149384e(this);
                    if (this.f175000g) {
                        return;
                    }
                    subscription.request(Long.MAX_VALUE);
                    Scheduler scheduler = this.f171157m;
                    long j3 = this.f171155k;
                    Disposable disposableMo149434h = scheduler.mo149434h(this, j3, j3, this.f171156l);
                    if (AbstractC0565k.m3758a(this.f171160p, null, disposableMo149434h)) {
                        return;
                    }
                    disposableMo149434h.dispose();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    cancel();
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
            DisposableHelper.m149487a(this.f171160p);
            synchronized (this) {
                try {
                    Collection collection = this.f171159o;
                    if (collection == null) {
                        return;
                    }
                    this.f171159o = null;
                    this.f174999f.offer(collection);
                    this.f175001h = true;
                    if (m150401i()) {
                        QueueDrainHelper.m150495e(this.f174999f, this.f174998d, false, null, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f171160p);
            synchronized (this) {
                this.f171159o = null;
            }
            this.f174998d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f171159o;
                    if (collection != null) {
                        collection.add(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f171154j.call(), "The supplied buffer is null");
                synchronized (this) {
                    try {
                        Collection collection2 = this.f171159o;
                        if (collection2 == null) {
                            return;
                        }
                        this.f171159o = collection;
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
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class BufferSkipBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable {

        /* JADX INFO: renamed from: j */
        final Callable f171161j;

        /* JADX INFO: renamed from: k */
        final long f171162k;

        /* JADX INFO: renamed from: l */
        final long f171163l;

        /* JADX INFO: renamed from: m */
        final TimeUnit f171164m;

        /* JADX INFO: renamed from: n */
        final Scheduler.Worker f171165n;

        /* JADX INFO: renamed from: o */
        final List f171166o;

        /* JADX INFO: renamed from: p */
        Subscription f171167p;

        /* JADX INFO: loaded from: classes4.dex */
        final class RemoveFromBuffer implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Collection f171168b;

            RemoveFromBuffer(Collection collection) {
                this.f171168b = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (BufferSkipBoundedSubscriber.this) {
                    BufferSkipBoundedSubscriber.this.f171166o.remove(this.f171168b);
                }
                BufferSkipBoundedSubscriber bufferSkipBoundedSubscriber = BufferSkipBoundedSubscriber.this;
                bufferSkipBoundedSubscriber.m150404l(this.f171168b, false, bufferSkipBoundedSubscriber.f171165n);
            }
        }

        BufferSkipBoundedSubscriber(Subscriber subscriber, Callable callable, long j3, long j4, TimeUnit timeUnit, Scheduler.Worker worker) {
            super(subscriber, new MpscLinkedQueue());
            this.f171161j = callable;
            this.f171162k = j3;
            this.f171163l = j4;
            this.f171164m = timeUnit;
            this.f171165n = worker;
            this.f171166o = new LinkedList();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f175000g = true;
            this.f171167p.cancel();
            this.f171165n.dispose();
            m149606q();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171167p, subscription)) {
                this.f171167p = subscription;
                try {
                    Collection collection = (Collection) ObjectHelper.m149532d(this.f171161j.call(), "The supplied buffer is null");
                    this.f171166o.add(collection);
                    this.f174998d.mo149384e(this);
                    subscription.request(Long.MAX_VALUE);
                    Scheduler.Worker worker = this.f171165n;
                    long j3 = this.f171163l;
                    worker.mo149439e(this, j3, j3, this.f171164m);
                    this.f171165n.mo149438c(new RemoveFromBuffer(collection), this.f171162k, this.f171164m);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f171165n.dispose();
                    subscription.cancel();
                    EmptySubscription.m150412b(th, this.f174998d);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean mo149596h(Subscriber subscriber, Collection collection) {
            subscriber.onNext(collection);
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f171166o);
                this.f171166o.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f174999f.offer((Collection) it.next());
            }
            this.f175001h = true;
            if (m150401i()) {
                QueueDrainHelper.m150495e(this.f174999f, this.f174998d, false, this.f171165n, this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f175001h = true;
            this.f171165n.dispose();
            m149606q();
            this.f174998d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Iterator it = this.f171166o.iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: q */
        void m149606q() {
            synchronized (this) {
                this.f171166o.clear();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f175000g) {
                return;
            }
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f171161j.call(), "The supplied buffer is null");
                synchronized (this) {
                    try {
                        if (this.f175000g) {
                            return;
                        }
                        this.f171166o.add(collection);
                        this.f171165n.mo149438c(new RemoveFromBuffer(collection), this.f171162k, this.f171164m);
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
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (this.f171136d == this.f171137f && this.f171141j == Integer.MAX_VALUE) {
            this.f171006c.m149379v(new BufferExactUnboundedSubscriber(new SerializedSubscriber(subscriber), this.f171140i, this.f171136d, this.f171138g, this.f171139h));
            return;
        }
        Scheduler.Worker workerMo149430c = this.f171139h.mo149430c();
        if (this.f171136d == this.f171137f) {
            this.f171006c.m149379v(new BufferExactBoundedSubscriber(new SerializedSubscriber(subscriber), this.f171140i, this.f171136d, this.f171138g, this.f171141j, this.f171142k, workerMo149430c));
        } else {
            this.f171006c.m149379v(new BufferSkipBoundedSubscriber(new SerializedSubscriber(subscriber), this.f171140i, this.f171136d, this.f171137f, this.f171138g, workerMo149430c));
        }
    }
}
