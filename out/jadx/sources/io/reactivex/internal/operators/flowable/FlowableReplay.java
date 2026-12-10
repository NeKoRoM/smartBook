package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class FlowableReplay<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {

    /* JADX INFO: renamed from: h */
    static final Callable f171995h = new DefaultUnboundedFactory();

    /* JADX INFO: renamed from: c */
    final Flowable f171996c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f171997d;

    /* JADX INFO: renamed from: f */
    final Callable f171998f;

    /* JADX INFO: renamed from: g */
    final Publisher f171999g;

    /* JADX INFO: loaded from: classes10.dex */
    static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: b */
        Node f172000b;

        /* JADX INFO: renamed from: c */
        int f172001c;

        /* JADX INFO: renamed from: d */
        long f172002d;

        BoundedReplayBuffer() {
            Node node = new Node(null, 0L);
            this.f172000b = node;
            set(node);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public final void mo149795a(Object obj) {
            Object objMo149800f = mo149800f(NotificationLite.m150481p(obj));
            long j3 = this.f172002d + 1;
            this.f172002d = j3;
            m149797c(new Node(objMo149800f, j3));
            mo149806n();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public final void mo149796b() {
            Object objMo149800f = mo149800f(NotificationLite.m150474e());
            long j3 = this.f172002d + 1;
            this.f172002d = j3;
            m149797c(new Node(objMo149800f, j3));
            mo149807o();
        }

        /* JADX INFO: renamed from: c */
        final void m149797c(Node node) {
            this.f172000b.set(node);
            this.f172000b = node;
            this.f172001c++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: d */
        public final void mo149798d(Throwable th) {
            Object objMo149800f = mo149800f(NotificationLite.m150476i(th));
            long j3 = this.f172002d + 1;
            this.f172002d = j3;
            m149797c(new Node(objMo149800f, j3));
            mo149807o();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: e */
        public final void mo149799e(InnerSubscription innerSubscription) {
            Node node;
            synchronized (innerSubscription) {
                try {
                    if (innerSubscription.f172009g) {
                        innerSubscription.f172010h = true;
                        return;
                    }
                    innerSubscription.f172009g = true;
                    while (!innerSubscription.mo149435d()) {
                        long j3 = innerSubscription.get();
                        boolean z2 = j3 == Long.MAX_VALUE;
                        Node nodeMo149801g = (Node) innerSubscription.m149808a();
                        if (nodeMo149801g == null) {
                            nodeMo149801g = mo149801g();
                            innerSubscription.f172007d = nodeMo149801g;
                            BackpressureHelper.m150438a(innerSubscription.f172008f, nodeMo149801g.f172016c);
                        }
                        long j4 = 0;
                        while (j3 != 0 && (node = nodeMo149801g.get()) != null) {
                            Object objMo149802i = mo149802i(node.f172015b);
                            try {
                                if (NotificationLite.m150471b(objMo149802i, innerSubscription.f172006c)) {
                                    innerSubscription.f172007d = null;
                                    return;
                                }
                                j4++;
                                j3--;
                                if (innerSubscription.mo149435d()) {
                                    innerSubscription.f172007d = null;
                                    return;
                                }
                                nodeMo149801g = node;
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                innerSubscription.f172007d = null;
                                innerSubscription.dispose();
                                if (NotificationLite.m150480n(objMo149802i) || NotificationLite.m150479m(objMo149802i)) {
                                    return;
                                }
                                innerSubscription.f172006c.onError(th);
                                return;
                            }
                        }
                        if (j4 != 0) {
                            innerSubscription.f172007d = nodeMo149801g;
                            if (!z2) {
                                innerSubscription.m149809b(j4);
                            }
                        }
                        synchronized (innerSubscription) {
                            try {
                                if (!innerSubscription.f172010h) {
                                    innerSubscription.f172009g = false;
                                    return;
                                }
                                innerSubscription.f172010h = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    innerSubscription.f172007d = null;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        Object mo149800f(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: g */
        Node mo149801g() {
            return get();
        }

        /* JADX INFO: renamed from: i */
        Object mo149802i(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: j */
        final void m149803j() {
            Node node = get().get();
            if (node == null) {
                throw new IllegalStateException("Empty list!");
            }
            this.f172001c--;
            m149804k(node);
        }

        /* JADX INFO: renamed from: k */
        final void m149804k(Node node) {
            set(node);
        }

        /* JADX INFO: renamed from: m */
        final void m149805m() {
            Node node = get();
            if (node.f172015b != null) {
                Node node2 = new Node(null, 0L);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        /* JADX INFO: renamed from: n */
        void mo149806n() {
        }

        /* JADX INFO: renamed from: o */
        void mo149807o() {
            m149805m();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class ConnectableFlowableReplay<T> extends ConnectableFlowable<T> {

        /* JADX INFO: renamed from: c */
        private final ConnectableFlowable f172003c;

        /* JADX INFO: renamed from: d */
        private final Flowable f172004d;

        @Override // io.reactivex.Flowable
        /* JADX INFO: renamed from: w */
        protected void mo149380w(Subscriber subscriber) {
            this.f172004d.mo149366f(subscriber);
        }

        @Override // io.reactivex.flowables.ConnectableFlowable
        /* JADX INFO: renamed from: z */
        public void mo149475z(Consumer consumer) {
            this.f172003c.mo149475z(consumer);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class DefaultUnboundedFactory implements Callable<Object> {
        DefaultUnboundedFactory() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new UnboundedReplayBuffer(16);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class InnerSubscription<T> extends AtomicLong implements Subscription, Disposable {

        /* JADX INFO: renamed from: b */
        final ReplaySubscriber f172005b;

        /* JADX INFO: renamed from: c */
        final Subscriber f172006c;

        /* JADX INFO: renamed from: d */
        Object f172007d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f172008f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        boolean f172009g;

        /* JADX INFO: renamed from: h */
        boolean f172010h;

        InnerSubscription(ReplaySubscriber replaySubscriber, Subscriber subscriber) {
            this.f172005b = replaySubscriber;
            this.f172006c = subscriber;
        }

        /* JADX INFO: renamed from: a */
        Object m149808a() {
            return this.f172007d;
        }

        /* JADX INFO: renamed from: b */
        public long m149809b(long j3) {
            return BackpressureHelper.m150443f(this, j3);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == Long.MIN_VALUE;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f172005b.m149814c(this);
                this.f172005b.m149813b();
                this.f172007d = null;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (!SubscriptionHelper.m150426j(j3) || BackpressureHelper.m150439b(this, j3) == Long.MIN_VALUE) {
                return;
            }
            BackpressureHelper.m150438a(this.f172008f, j3);
            this.f172005b.m149813b();
            this.f172005b.f172022b.mo149799e(this);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class MulticastFlowable<R, U> extends Flowable<R> {

        /* JADX INFO: renamed from: c */
        private final Callable f172011c;

        /* JADX INFO: renamed from: d */
        private final Function f172012d;

        /* JADX INFO: loaded from: classes2.dex */
        final class DisposableConsumer implements Consumer<Disposable> {

            /* JADX INFO: renamed from: b */
            private final SubscriberResourceWrapper f172013b;

            DisposableConsumer(SubscriberResourceWrapper subscriberResourceWrapper) {
                this.f172013b = subscriberResourceWrapper;
            }

            @Override // io.reactivex.functions.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Disposable disposable) {
                this.f172013b.m150407a(disposable);
            }
        }

        @Override // io.reactivex.Flowable
        /* JADX INFO: renamed from: w */
        protected void mo149380w(Subscriber subscriber) {
            try {
                ConnectableFlowable connectableFlowable = (ConnectableFlowable) ObjectHelper.m149532d(this.f172011c.call(), "The connectableFactory returned null");
                try {
                    Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f172012d.apply(connectableFlowable), "The selector returned a null Publisher");
                    SubscriberResourceWrapper subscriberResourceWrapper = new SubscriberResourceWrapper(subscriber);
                    publisher.mo149366f(subscriberResourceWrapper);
                    connectableFlowable.mo149475z(new DisposableConsumer(subscriberResourceWrapper));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    EmptySubscription.m150412b(th, subscriber);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                EmptySubscription.m150412b(th2, subscriber);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class Node extends AtomicReference<Node> {

        /* JADX INFO: renamed from: b */
        final Object f172015b;

        /* JADX INFO: renamed from: c */
        final long f172016c;

        Node(Object obj, long j3) {
            this.f172015b = obj;
            this.f172016c = j3;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    interface ReplayBuffer<T> {
        /* JADX INFO: renamed from: a */
        void mo149795a(Object obj);

        /* JADX INFO: renamed from: b */
        void mo149796b();

        /* JADX INFO: renamed from: d */
        void mo149798d(Throwable th);

        /* JADX INFO: renamed from: e */
        void mo149799e(InnerSubscription innerSubscription);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {

        /* JADX INFO: renamed from: b */
        private final int f172017b;

        ReplayBufferTask(int i3) {
            this.f172017b = i3;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplayBuffer call() {
            return new SizeBoundReplayBuffer(this.f172017b);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class ReplayPublisher<T> implements Publisher<T> {

        /* JADX INFO: renamed from: b */
        private final AtomicReference f172018b;

        /* JADX INFO: renamed from: c */
        private final Callable f172019c;

        ReplayPublisher(AtomicReference atomicReference, Callable callable) {
            this.f172018b = atomicReference;
            this.f172019c = callable;
        }

        @Override // org.reactivestreams.Publisher
        /* JADX INFO: renamed from: f */
        public void mo149366f(Subscriber subscriber) {
            ReplaySubscriber replaySubscriber;
            while (true) {
                replaySubscriber = (ReplaySubscriber) this.f172018b.get();
                if (replaySubscriber != null) {
                    break;
                }
                try {
                    ReplaySubscriber replaySubscriber2 = new ReplaySubscriber((ReplayBuffer) this.f172019c.call());
                    if (AbstractC0565k.m3758a(this.f172018b, null, replaySubscriber2)) {
                        replaySubscriber = replaySubscriber2;
                        break;
                    }
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    EmptySubscription.m150412b(th, subscriber);
                    return;
                }
            }
            InnerSubscription innerSubscription = new InnerSubscription(replaySubscriber, subscriber);
            subscriber.mo149384e(innerSubscription);
            replaySubscriber.m149812a(innerSubscription);
            if (innerSubscription.mo149435d()) {
                replaySubscriber.m149814c(innerSubscription);
            } else {
                replaySubscriber.m149813b();
                replaySubscriber.f172022b.mo149799e(innerSubscription);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class ReplaySubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: j */
        static final InnerSubscription[] f172020j = new InnerSubscription[0];

        /* JADX INFO: renamed from: k */
        static final InnerSubscription[] f172021k = new InnerSubscription[0];

        /* JADX INFO: renamed from: b */
        final ReplayBuffer f172022b;

        /* JADX INFO: renamed from: c */
        boolean f172023c;

        /* JADX INFO: renamed from: h */
        long f172027h;

        /* JADX INFO: renamed from: i */
        long f172028i;

        /* JADX INFO: renamed from: g */
        final AtomicInteger f172026g = new AtomicInteger();

        /* JADX INFO: renamed from: d */
        final AtomicReference f172024d = new AtomicReference(f172020j);

        /* JADX INFO: renamed from: f */
        final AtomicBoolean f172025f = new AtomicBoolean();

        ReplaySubscriber(ReplayBuffer replayBuffer) {
            this.f172022b = replayBuffer;
        }

        /* JADX INFO: renamed from: a */
        boolean m149812a(InnerSubscription innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            innerSubscription.getClass();
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.f172024d.get();
                if (innerSubscriptionArr == f172021k) {
                    return false;
                }
                int length = innerSubscriptionArr.length;
                innerSubscriptionArr2 = new InnerSubscription[length + 1];
                System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
                innerSubscriptionArr2[length] = innerSubscription;
            } while (!AbstractC0565k.m3758a(this.f172024d, innerSubscriptionArr, innerSubscriptionArr2));
            return true;
        }

        /* JADX INFO: renamed from: b */
        void m149813b() {
            if (this.f172026g.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (!mo149435d()) {
                InnerSubscription[] innerSubscriptionArr = (InnerSubscription[]) this.f172024d.get();
                long j3 = this.f172027h;
                long jMax = j3;
                for (InnerSubscription innerSubscription : innerSubscriptionArr) {
                    jMax = Math.max(jMax, innerSubscription.f172008f.get());
                }
                long j4 = this.f172028i;
                Subscription subscription = get();
                long j5 = jMax - j3;
                if (j5 != 0) {
                    this.f172027h = jMax;
                    if (subscription == null) {
                        long j6 = j4 + j5;
                        if (j6 < 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        this.f172028i = j6;
                    } else if (j4 != 0) {
                        this.f172028i = 0L;
                        subscription.request(j4 + j5);
                    } else {
                        subscription.request(j5);
                    }
                } else if (j4 != 0 && subscription != null) {
                    this.f172028i = 0L;
                    subscription.request(j4);
                }
                iAddAndGet = this.f172026g.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m149814c(InnerSubscription innerSubscription) {
            InnerSubscription[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = (InnerSubscription[]) this.f172024d.get();
                int length = innerSubscriptionArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerSubscriptionArr[i3].equals(innerSubscription)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriptionArr2 = f172020j;
                } else {
                    InnerSubscription[] innerSubscriptionArr3 = new InnerSubscription[length - 1];
                    System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i3);
                    System.arraycopy(innerSubscriptionArr, i3 + 1, innerSubscriptionArr3, i3, (length - i3) - 1);
                    innerSubscriptionArr2 = innerSubscriptionArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f172024d, innerSubscriptionArr, innerSubscriptionArr2));
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172024d.get() == f172021k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172024d.set(f172021k);
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this, subscription)) {
                m149813b();
                for (InnerSubscription innerSubscription : (InnerSubscription[]) this.f172024d.get()) {
                    this.f172022b.mo149799e(innerSubscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172023c) {
                return;
            }
            this.f172023c = true;
            this.f172022b.mo149796b();
            for (InnerSubscription innerSubscription : (InnerSubscription[]) this.f172024d.getAndSet(f172021k)) {
                this.f172022b.mo149799e(innerSubscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172023c) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172023c = true;
            this.f172022b.mo149798d(th);
            for (InnerSubscription innerSubscription : (InnerSubscription[]) this.f172024d.getAndSet(f172021k)) {
                this.f172022b.mo149799e(innerSubscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172023c) {
                return;
            }
            this.f172022b.mo149795a(obj);
            for (InnerSubscription innerSubscription : (InnerSubscription[]) this.f172024d.get()) {
                this.f172022b.mo149799e(innerSubscription);
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class ScheduledReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {

        /* JADX INFO: renamed from: b */
        private final int f172029b;

        /* JADX INFO: renamed from: c */
        private final long f172030c;

        /* JADX INFO: renamed from: d */
        private final TimeUnit f172031d;

        /* JADX INFO: renamed from: f */
        private final Scheduler f172032f;

        ScheduledReplayBufferTask(int i3, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            this.f172029b = i3;
            this.f172030c = j3;
            this.f172031d = timeUnit;
            this.f172032f = scheduler;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplayBuffer call() {
            return new SizeAndTimeBoundReplayBuffer(this.f172029b, this.f172030c, this.f172031d, this.f172032f);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* JADX INFO: renamed from: f */
        final Scheduler f172033f;

        /* JADX INFO: renamed from: g */
        final long f172034g;

        /* JADX INFO: renamed from: h */
        final TimeUnit f172035h;

        /* JADX INFO: renamed from: i */
        final int f172036i;

        SizeAndTimeBoundReplayBuffer(int i3, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            this.f172033f = scheduler;
            this.f172036i = i3;
            this.f172034g = j3;
            this.f172035h = timeUnit;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: f */
        Object mo149800f(Object obj) {
            return new Timed(obj, this.f172033f.mo149431e(this.f172035h), this.f172035h);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: g */
        Node mo149801g() {
            Node node;
            long jMo149431e = this.f172033f.mo149431e(this.f172035h) - this.f172034g;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                Timed timed = (Timed) node2.f172015b;
                if (NotificationLite.m150479m(timed.m150596b()) || NotificationLite.m150480n(timed.m150596b()) || timed.m150595a() > jMo149431e) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: i */
        Object mo149802i(Object obj) {
            return ((Timed) obj).m150596b();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: n */
        void mo149806n() {
            Node node;
            long jMo149431e = this.f172033f.mo149431e(this.f172035h) - this.f172034g;
            Node node2 = get();
            Node node3 = node2.get();
            int i3 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                int i4 = this.f172001c;
                if (i4 > this.f172036i && i4 > 1) {
                    i3++;
                    this.f172001c = i4 - 1;
                    node3 = node2.get();
                } else {
                    if (((Timed) node2.f172015b).m150595a() > jMo149431e) {
                        break;
                    }
                    i3++;
                    this.f172001c--;
                    node3 = node2.get();
                }
            }
            if (i3 != 0) {
                m149804k(node);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: o */
        void mo149807o() {
            Node node;
            long jMo149431e = this.f172033f.mo149431e(this.f172035h) - this.f172034g;
            Node node2 = get();
            Node node3 = node2.get();
            int i3 = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.f172001c <= 1 || ((Timed) node2.f172015b).m150595a() > jMo149431e) {
                    break;
                }
                i3++;
                this.f172001c--;
                node3 = node2.get();
            }
            if (i3 != 0) {
                m149804k(node);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {

        /* JADX INFO: renamed from: f */
        final int f172037f;

        SizeBoundReplayBuffer(int i3) {
            this.f172037f = i3;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        /* JADX INFO: renamed from: n */
        void mo149806n() {
            if (this.f172001c > this.f172037f) {
                m149803j();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {

        /* JADX INFO: renamed from: b */
        volatile int f172038b;

        UnboundedReplayBuffer(int i3) {
            super(i3);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: a */
        public void mo149795a(Object obj) {
            add(NotificationLite.m150481p(obj));
            this.f172038b++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: b */
        public void mo149796b() {
            add(NotificationLite.m150474e());
            this.f172038b++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: d */
        public void mo149798d(Throwable th) {
            add(NotificationLite.m150476i(th));
            this.f172038b++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        /* JADX INFO: renamed from: e */
        public void mo149799e(InnerSubscription innerSubscription) {
            synchronized (innerSubscription) {
                try {
                    if (innerSubscription.f172009g) {
                        innerSubscription.f172010h = true;
                        return;
                    }
                    innerSubscription.f172009g = true;
                    Subscriber subscriber = innerSubscription.f172006c;
                    while (!innerSubscription.mo149435d()) {
                        int i3 = this.f172038b;
                        Integer num = (Integer) innerSubscription.m149808a();
                        int iIntValue = num != null ? num.intValue() : 0;
                        long j3 = innerSubscription.get();
                        long j4 = j3;
                        long j5 = 0;
                        while (j4 != 0 && iIntValue < i3) {
                            Object obj = get(iIntValue);
                            try {
                                if (NotificationLite.m150471b(obj, subscriber) || innerSubscription.mo149435d()) {
                                    return;
                                }
                                iIntValue++;
                                j4--;
                                j5++;
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                innerSubscription.dispose();
                                if (NotificationLite.m150480n(obj) || NotificationLite.m150479m(obj)) {
                                    return;
                                }
                                subscriber.onError(th);
                                return;
                            }
                        }
                        if (j5 != 0) {
                            innerSubscription.f172007d = Integer.valueOf(iIntValue);
                            if (j3 != Long.MAX_VALUE) {
                                innerSubscription.m149809b(j5);
                            }
                        }
                        synchronized (innerSubscription) {
                            try {
                                if (!innerSubscription.f172010h) {
                                    innerSubscription.f172009g = false;
                                    return;
                                }
                                innerSubscription.f172010h = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    private FlowableReplay(Publisher publisher, Flowable flowable, AtomicReference atomicReference, Callable callable) {
        this.f171999g = publisher;
        this.f171996c = flowable;
        this.f171997d = atomicReference;
        this.f171998f = callable;
    }

    /* JADX INFO: renamed from: A */
    public static ConnectableFlowable m149790A(Flowable flowable, int i3) {
        return i3 == Integer.MAX_VALUE ? m149794E(flowable) : m149793D(flowable, new ReplayBufferTask(i3));
    }

    /* JADX INFO: renamed from: B */
    public static ConnectableFlowable m149791B(Flowable flowable, long j3, TimeUnit timeUnit, Scheduler scheduler) {
        return m149792C(flowable, j3, timeUnit, scheduler, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: C */
    public static ConnectableFlowable m149792C(Flowable flowable, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3) {
        return m149793D(flowable, new ScheduledReplayBufferTask(i3, j3, timeUnit, scheduler));
    }

    /* JADX INFO: renamed from: D */
    static ConnectableFlowable m149793D(Flowable flowable, Callable callable) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.m150535p(new FlowableReplay(new ReplayPublisher(atomicReference, callable), flowable, atomicReference, callable));
    }

    /* JADX INFO: renamed from: E */
    public static ConnectableFlowable m149794E(Flowable flowable) {
        return m149793D(flowable, f171995h);
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    /* JADX INFO: renamed from: c */
    public void mo149504c(Disposable disposable) {
        AbstractC0565k.m3758a(this.f171997d, (ReplaySubscriber) disposable, null);
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171999g.mo149366f(subscriber);
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    /* JADX INFO: renamed from: z */
    public void mo149475z(Consumer consumer) {
        ReplaySubscriber replaySubscriber;
        while (true) {
            replaySubscriber = (ReplaySubscriber) this.f171997d.get();
            if (replaySubscriber != null && !replaySubscriber.mo149435d()) {
                break;
            }
            try {
                ReplaySubscriber replaySubscriber2 = new ReplaySubscriber((ReplayBuffer) this.f171998f.call());
                if (AbstractC0565k.m3758a(this.f171997d, replaySubscriber, replaySubscriber2)) {
                    replaySubscriber = replaySubscriber2;
                    break;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                throw ExceptionHelper.m150459e(th);
            }
        }
        boolean z2 = !replaySubscriber.f172025f.get() && replaySubscriber.f172025f.compareAndSet(false, true);
        try {
            consumer.accept(replaySubscriber);
            if (z2) {
                this.f171996c.m149379v(replaySubscriber);
            }
        } catch (Throwable th2) {
            if (z2) {
                replaySubscriber.f172025f.compareAndSet(true, false);
            }
            Exceptions.m149474b(th2);
            throw ExceptionHelper.m150459e(th2);
        }
    }
}
