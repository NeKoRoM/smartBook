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

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableIntervalRange extends Flowable<Long> {

    /* JADX INFO: renamed from: c */
    final Scheduler f171693c;

    /* JADX INFO: renamed from: d */
    final long f171694d;

    /* JADX INFO: renamed from: f */
    final long f171695f;

    /* JADX INFO: renamed from: g */
    final long f171696g;

    /* JADX INFO: renamed from: h */
    final long f171697h;

    /* JADX INFO: renamed from: i */
    final TimeUnit f171698i;

    /* JADX INFO: loaded from: classes9.dex */
    static final class IntervalRangeSubscriber extends AtomicLong implements Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f171699b;

        /* JADX INFO: renamed from: c */
        final long f171700c;

        /* JADX INFO: renamed from: d */
        long f171701d;

        /* JADX INFO: renamed from: f */
        final AtomicReference f171702f = new AtomicReference();

        IntervalRangeSubscriber(Subscriber subscriber, long j3, long j4) {
            this.f171699b = subscriber;
            this.f171701d = j3;
            this.f171700c = j4;
        }

        /* JADX INFO: renamed from: a */
        public void m149728a(Disposable disposable) {
            DisposableHelper.m149492i(this.f171702f, disposable);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.m149487a(this.f171702f);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f171702f.get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper) {
                long j3 = get();
                if (j3 == 0) {
                    this.f171699b.onError(new MissingBackpressureException("Can't deliver value " + this.f171701d + " due to lack of requests"));
                    DisposableHelper.m149487a(this.f171702f);
                    return;
                }
                long j4 = this.f171701d;
                this.f171699b.onNext(Long.valueOf(j4));
                if (j4 == this.f171700c) {
                    if (this.f171702f.get() != disposableHelper) {
                        this.f171699b.onComplete();
                    }
                    DisposableHelper.m149487a(this.f171702f);
                } else {
                    this.f171701d = j4 + 1;
                    if (j3 != Long.MAX_VALUE) {
                        decrementAndGet();
                    }
                }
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
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(subscriber, this.f171694d, this.f171695f);
        subscriber.mo149384e(intervalRangeSubscriber);
        Scheduler scheduler = this.f171693c;
        if (!(scheduler instanceof TrampolineScheduler)) {
            intervalRangeSubscriber.m149728a(scheduler.mo149434h(intervalRangeSubscriber, this.f171696g, this.f171697h, this.f171698i));
            return;
        }
        Scheduler.Worker workerMo149430c = scheduler.mo149430c();
        intervalRangeSubscriber.m149728a(workerMo149430c);
        workerMo149430c.mo149439e(intervalRangeSubscriber, this.f171696g, this.f171697h, this.f171698i);
    }
}
