package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableInterval extends Flowable<Long> {

    /* JADX INFO: renamed from: c */
    final Scheduler f171686c;

    /* JADX INFO: renamed from: d */
    final long f171687d;

    /* JADX INFO: renamed from: f */
    final long f171688f;

    /* JADX INFO: renamed from: g */
    final TimeUnit f171689g;

    /* JADX INFO: loaded from: classes7.dex */
    static final class IntervalSubscriber extends AtomicLong implements Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f171690b;

        /* JADX INFO: renamed from: c */
        long f171691c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f171692d = new AtomicReference();

        IntervalSubscriber(Subscriber subscriber) {
            this.f171690b = subscriber;
        }

        /* JADX INFO: renamed from: a */
        public void m149727a(Disposable disposable) {
            DisposableHelper.m149492i(this.f171692d, disposable);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.m149487a(this.f171692d);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f171692d.get() != DisposableHelper.DISPOSED) {
                if (get() != 0) {
                    Subscriber subscriber = this.f171690b;
                    long j3 = this.f171691c;
                    this.f171691c = j3 + 1;
                    subscriber.onNext(Long.valueOf(j3));
                    BackpressureHelper.m150442e(this, 1L);
                    return;
                }
                this.f171690b.onError(new MissingBackpressureException("Can't deliver value " + this.f171691c + " due to lack of requests"));
                DisposableHelper.m149487a(this.f171692d);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(subscriber);
        subscriber.mo149384e(intervalSubscriber);
        Scheduler scheduler = this.f171686c;
        if (!(scheduler instanceof TrampolineScheduler)) {
            intervalSubscriber.m149727a(scheduler.mo149434h(intervalSubscriber, this.f171687d, this.f171688f, this.f171689g));
            return;
        }
        Scheduler.Worker workerMo149430c = scheduler.mo149430c();
        intervalSubscriber.m149727a(workerMo149430c);
        workerMo149430c.mo149439e(intervalSubscriber, this.f171687d, this.f171688f, this.f171689g);
    }
}
