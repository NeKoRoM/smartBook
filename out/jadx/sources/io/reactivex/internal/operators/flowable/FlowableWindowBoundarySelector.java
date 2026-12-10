package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableWindowBoundarySelector<T, B, V> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* JADX INFO: renamed from: d */
    final Publisher f172427d;

    /* JADX INFO: renamed from: f */
    final Function f172428f;

    /* JADX INFO: renamed from: g */
    final int f172429g;

    /* JADX INFO: loaded from: classes12.dex */
    static final class OperatorWindowBoundaryCloseSubscriber<T, V> extends DisposableSubscriber<V> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainSubscriber f172430c;

        /* JADX INFO: renamed from: d */
        final UnicastProcessor f172431d;

        /* JADX INFO: renamed from: f */
        boolean f172432f;

        OperatorWindowBoundaryCloseSubscriber(WindowBoundaryMainSubscriber windowBoundaryMainSubscriber, UnicastProcessor unicastProcessor) {
            this.f172430c = windowBoundaryMainSubscriber;
            this.f172431d = unicastProcessor;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172432f) {
                return;
            }
            this.f172432f = true;
            this.f172430c.m149864o(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172432f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172432f = true;
                this.f172430c.m149866q(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            m150642a();
            onComplete();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class OperatorWindowBoundaryOpenSubscriber<T, B> extends DisposableSubscriber<B> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainSubscriber f172433c;

        OperatorWindowBoundaryOpenSubscriber(WindowBoundaryMainSubscriber windowBoundaryMainSubscriber) {
            this.f172433c = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172433c.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172433c.m149866q(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172433c.m149867r(obj);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class WindowBoundaryMainSubscriber<T, B, V> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {

        /* JADX INFO: renamed from: j */
        final Publisher f172434j;

        /* JADX INFO: renamed from: k */
        final Function f172435k;

        /* JADX INFO: renamed from: l */
        final int f172436l;

        /* JADX INFO: renamed from: m */
        final CompositeDisposable f172437m;

        /* JADX INFO: renamed from: n */
        Subscription f172438n;

        /* JADX INFO: renamed from: o */
        final AtomicReference f172439o;

        /* JADX INFO: renamed from: p */
        final List f172440p;

        /* JADX INFO: renamed from: q */
        final AtomicLong f172441q;

        /* JADX INFO: renamed from: r */
        final AtomicBoolean f172442r;

        WindowBoundaryMainSubscriber(Subscriber subscriber, Publisher publisher, Function function, int i3) {
            super(subscriber, new MpscLinkedQueue());
            this.f172439o = new AtomicReference();
            AtomicLong atomicLong = new AtomicLong();
            this.f172441q = atomicLong;
            this.f172442r = new AtomicBoolean();
            this.f172434j = publisher;
            this.f172435k = function;
            this.f172436l = i3;
            this.f172437m = new CompositeDisposable();
            this.f172440p = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172442r.compareAndSet(false, true)) {
                DisposableHelper.m149487a(this.f172439o);
                if (this.f172441q.decrementAndGet() == 0) {
                    this.f172438n.cancel();
                }
            }
        }

        void dispose() {
            this.f172437m.dispose();
            DisposableHelper.m149487a(this.f172439o);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172438n, subscription)) {
                this.f172438n = subscription;
                this.f174998d.mo149384e(this);
                if (this.f172442r.get()) {
                    return;
                }
                OperatorWindowBoundaryOpenSubscriber operatorWindowBoundaryOpenSubscriber = new OperatorWindowBoundaryOpenSubscriber(this);
                if (AbstractC0565k.m3758a(this.f172439o, null, operatorWindowBoundaryOpenSubscriber)) {
                    subscription.request(Long.MAX_VALUE);
                    this.f172434j.mo149366f(operatorWindowBoundaryOpenSubscriber);
                }
            }
        }

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* JADX INFO: renamed from: h */
        public boolean mo149596h(Subscriber subscriber, Object obj) {
            return false;
        }

        /* JADX INFO: renamed from: o */
        void m149864o(OperatorWindowBoundaryCloseSubscriber operatorWindowBoundaryCloseSubscriber) {
            this.f172437m.mo149457b(operatorWindowBoundaryCloseSubscriber);
            this.f174999f.offer(new WindowOperation(operatorWindowBoundaryCloseSubscriber.f172431d, null));
            if (m150401i()) {
                m149865p();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f175001h) {
                return;
            }
            this.f175001h = true;
            if (m150401i()) {
                m149865p();
            }
            if (this.f172441q.decrementAndGet() == 0) {
                this.f172437m.dispose();
            }
            this.f174998d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f175001h) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f175002i = th;
            this.f175001h = true;
            if (m150401i()) {
                m149865p();
            }
            if (this.f172441q.decrementAndGet() == 0) {
                this.f172437m.dispose();
            }
            this.f174998d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f175001h) {
                return;
            }
            if (m150402j()) {
                Iterator it = this.f172440p.iterator();
                while (it.hasNext()) {
                    ((UnicastProcessor) it.next()).onNext(obj);
                }
                if (mo150397b(-1) == 0) {
                    return;
                }
            } else {
                this.f174999f.offer(NotificationLite.m150481p(obj));
                if (!m150401i()) {
                    return;
                }
            }
            m149865p();
        }

        /* JADX INFO: renamed from: p */
        void m149865p() {
            SimplePlainQueue simplePlainQueue = this.f174999f;
            Subscriber subscriber = this.f174998d;
            List list = this.f172440p;
            int iMo150397b = 1;
            while (true) {
                boolean z2 = this.f175001h;
                Object objPoll = simplePlainQueue.poll();
                boolean z3 = objPoll == null;
                if (z2 && z3) {
                    dispose();
                    Throwable th = this.f175002i;
                    if (th != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((UnicastProcessor) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((UnicastProcessor) it2.next()).onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (z3) {
                    iMo150397b = mo150397b(-iMo150397b);
                    if (iMo150397b == 0) {
                        return;
                    }
                } else if (objPoll instanceof WindowOperation) {
                    WindowOperation windowOperation = (WindowOperation) objPoll;
                    UnicastProcessor unicastProcessor = windowOperation.f172443a;
                    if (unicastProcessor != null) {
                        if (list.remove(unicastProcessor)) {
                            windowOperation.f172443a.onComplete();
                            if (this.f172441q.decrementAndGet() == 0) {
                                dispose();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f172442r.get()) {
                        UnicastProcessor unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172436l);
                        long jMo150400g = mo150400g();
                        if (jMo150400g != 0) {
                            list.add(unicastProcessorM150581C);
                            subscriber.onNext(unicastProcessorM150581C);
                            if (jMo150400g != Long.MAX_VALUE) {
                                mo150396a(1L);
                            }
                            try {
                                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f172435k.apply(windowOperation.f172444b), "The publisher supplied is null");
                                OperatorWindowBoundaryCloseSubscriber operatorWindowBoundaryCloseSubscriber = new OperatorWindowBoundaryCloseSubscriber(this, unicastProcessorM150581C);
                                if (this.f172437m.mo149458c(operatorWindowBoundaryCloseSubscriber)) {
                                    this.f172441q.getAndIncrement();
                                    publisher.mo149366f(operatorWindowBoundaryCloseSubscriber);
                                }
                            } catch (Throwable th2) {
                                cancel();
                                subscriber.onError(th2);
                            }
                        } else {
                            cancel();
                            subscriber.onError(new MissingBackpressureException("Could not deliver new window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((UnicastProcessor) it3.next()).onNext(NotificationLite.m150478k(objPoll));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: q */
        void m149866q(Throwable th) {
            this.f172438n.cancel();
            this.f172437m.dispose();
            DisposableHelper.m149487a(this.f172439o);
            this.f174998d.onError(th);
        }

        /* JADX INFO: renamed from: r */
        void m149867r(Object obj) {
            this.f174999f.offer(new WindowOperation(null, obj));
            if (m150401i()) {
                m149865p();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }
    }

    static final class WindowOperation<T, B> {

        /* JADX INFO: renamed from: a */
        final UnicastProcessor f172443a;

        /* JADX INFO: renamed from: b */
        final Object f172444b;

        WindowOperation(UnicastProcessor unicastProcessor, Object obj) {
            this.f172443a = unicastProcessor;
            this.f172444b = obj;
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new WindowBoundaryMainSubscriber(new SerializedSubscriber(subscriber), this.f172427d, this.f172428f, this.f172429g));
    }
}
