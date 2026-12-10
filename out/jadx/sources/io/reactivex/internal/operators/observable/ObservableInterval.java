package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
public final class ObservableInterval extends Observable<Long> {

    /* JADX INFO: renamed from: b */
    final Scheduler f173678b;

    /* JADX INFO: renamed from: c */
    final long f173679c;

    /* JADX INFO: renamed from: d */
    final long f173680d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f173681f;

    /* JADX INFO: loaded from: classes3.dex */
    static final class IntervalObserver extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f173682b;

        /* JADX INFO: renamed from: c */
        long f173683c;

        IntervalObserver(Observer observer) {
            this.f173682b = observer;
        }

        /* JADX INFO: renamed from: a */
        public void m150104a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != DisposableHelper.DISPOSED) {
                Observer observer = this.f173682b;
                long j3 = this.f173683c;
                this.f173683c = 1 + j3;
                observer.onNext(Long.valueOf(j3));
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
    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        IntervalObserver intervalObserver = new IntervalObserver(observer);
        observer.mo104236a(intervalObserver);
        Scheduler scheduler = this.f173678b;
        if (!(scheduler instanceof TrampolineScheduler)) {
            intervalObserver.m150104a(scheduler.mo149434h(intervalObserver, this.f173679c, this.f173680d, this.f173681f));
            return;
        }
        Scheduler.Worker workerMo149430c = scheduler.mo149430c();
        intervalObserver.m150104a(workerMo149430c);
        workerMo149430c.mo149439e(intervalObserver, this.f173679c, this.f173680d, this.f173681f);
    }
}
