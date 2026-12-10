package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableWithLatestFromMany<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Publisher[] f172516d;

    /* JADX INFO: renamed from: f */
    final Iterable f172517f;

    /* JADX INFO: renamed from: g */
    final Function f172518g;

    /* JADX INFO: loaded from: classes12.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return ObjectHelper.m149532d(FlowableWithLatestFromMany.this.f172518g.apply(new Object[]{obj}), "The combiner returned a null value");
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class WithLatestFromSubscriber<T, R> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172520b;

        /* JADX INFO: renamed from: c */
        final Function f172521c;

        /* JADX INFO: renamed from: d */
        final WithLatestInnerSubscriber[] f172522d;

        /* JADX INFO: renamed from: f */
        final AtomicReferenceArray f172523f;

        /* JADX INFO: renamed from: g */
        final AtomicReference f172524g;

        /* JADX INFO: renamed from: h */
        final AtomicLong f172525h;

        /* JADX INFO: renamed from: i */
        final AtomicThrowable f172526i;

        /* JADX INFO: renamed from: j */
        volatile boolean f172527j;

        WithLatestFromSubscriber(Subscriber subscriber, Function function, int i3) {
            this.f172520b = subscriber;
            this.f172521c = function;
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = new WithLatestInnerSubscriber[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                withLatestInnerSubscriberArr[i4] = new WithLatestInnerSubscriber(this, i4);
            }
            this.f172522d = withLatestInnerSubscriberArr;
            this.f172523f = new AtomicReferenceArray(i3);
            this.f172524g = new AtomicReference();
            this.f172525h = new AtomicLong();
            this.f172526i = new AtomicThrowable();
        }

        /* JADX INFO: renamed from: a */
        void m149882a(int i3) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.f172522d;
            for (int i4 = 0; i4 < withLatestInnerSubscriberArr.length; i4++) {
                if (i4 != i3) {
                    withLatestInnerSubscriberArr[i4].m149887a();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m149883b(int i3, boolean z2) {
            if (z2) {
                return;
            }
            this.f172527j = true;
            SubscriptionHelper.m150419a(this.f172524g);
            m149882a(i3);
            HalfSerializer.m150461b(this.f172520b, this, this.f172526i);
        }

        /* JADX INFO: renamed from: c */
        void m149884c(int i3, Throwable th) {
            this.f172527j = true;
            SubscriptionHelper.m150419a(this.f172524g);
            m149882a(i3);
            HalfSerializer.m150463d(this.f172520b, th, this, this.f172526i);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m150419a(this.f172524g);
            for (WithLatestInnerSubscriber withLatestInnerSubscriber : this.f172522d) {
                withLatestInnerSubscriber.m149887a();
            }
        }

        /* JADX INFO: renamed from: d */
        void m149885d(int i3, Object obj) {
            this.f172523f.set(i3, obj);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f172524g, this.f172525h, subscription);
        }

        /* JADX INFO: renamed from: f */
        void m149886f(Publisher[] publisherArr, int i3) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.f172522d;
            AtomicReference atomicReference = this.f172524g;
            for (int i4 = 0; i4 < i3 && atomicReference.get() != SubscriptionHelper.CANCELLED; i4++) {
                publisherArr[i4].mo149366f(withLatestInnerSubscriberArr[i4]);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            if (this.f172527j) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.f172523f;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = obj;
            int i3 = 0;
            while (i3 < length) {
                Object obj2 = atomicReferenceArray.get(i3);
                if (obj2 == null) {
                    return false;
                }
                i3++;
                objArr[i3] = obj2;
            }
            try {
                HalfSerializer.m150465f(this.f172520b, ObjectHelper.m149532d(this.f172521c.apply(objArr), "The combiner returned a null value"), this, this.f172526i);
                return true;
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172527j) {
                return;
            }
            this.f172527j = true;
            m149882a(-1);
            HalfSerializer.m150461b(this.f172520b, this, this.f172526i);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172527j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172527j = true;
            m149882a(-1);
            HalfSerializer.m150463d(this.f172520b, th, this, this.f172526i);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj) || this.f172527j) {
                return;
            }
            ((Subscription) this.f172524g.get()).request(1L);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f172524g, this.f172525h, j3);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class WithLatestInnerSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {

        /* JADX INFO: renamed from: b */
        final WithLatestFromSubscriber f172528b;

        /* JADX INFO: renamed from: c */
        final int f172529c;

        /* JADX INFO: renamed from: d */
        boolean f172530d;

        WithLatestInnerSubscriber(WithLatestFromSubscriber withLatestFromSubscriber, int i3) {
            this.f172528b = withLatestFromSubscriber;
            this.f172529c = i3;
        }

        /* JADX INFO: renamed from: a */
        void m149887a() {
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172528b.m149883b(this.f172529c, this.f172530d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172528b.m149884c(this.f172529c, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (!this.f172530d) {
                this.f172530d = true;
            }
            this.f172528b.m149885d(this.f172529c, obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        int length;
        Publisher[] publisherArr = this.f172516d;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                length = 0;
                for (Publisher publisher : this.f172517f) {
                    if (length == publisherArr.length) {
                        publisherArr = (Publisher[]) Arrays.copyOf(publisherArr, (length >> 1) + length);
                    }
                    int i3 = length + 1;
                    publisherArr[length] = publisher;
                    length = i3;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptySubscription.m150412b(th, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        if (length == 0) {
            new FlowableMap(this.f171006c, new SingletonArrayFunc()).mo149380w(subscriber);
            return;
        }
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(subscriber, this.f172518g, length);
        subscriber.mo149384e(withLatestFromSubscriber);
        withLatestFromSubscriber.m149886f(publisherArr, length);
        this.f171006c.m149379v(withLatestFromSubscriber);
    }
}
