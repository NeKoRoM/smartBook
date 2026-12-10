package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableIntervalRange extends Observable<Long> {

    /* JADX INFO: renamed from: b */
    final Scheduler f173684b;

    /* JADX INFO: renamed from: c */
    final long f173685c;

    /* JADX INFO: renamed from: d */
    final long f173686d;

    /* JADX INFO: renamed from: f */
    final long f173687f;

    /* JADX INFO: renamed from: g */
    final long f173688g;

    /* JADX INFO: renamed from: h */
    final TimeUnit f173689h;

    /* JADX INFO: loaded from: classes9.dex */
    static final class IntervalRangeObserver extends AtomicReference<Disposable> implements Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f173690b;

        /* JADX INFO: renamed from: c */
        final long f173691c;

        /* JADX INFO: renamed from: d */
        long f173692d;

        IntervalRangeObserver(Observer observer, long j3, long j4) {
            this.f173690b = observer;
            this.f173692d = j3;
            this.f173691c = j4;
        }

        /* JADX INFO: renamed from: a */
        public void m150105a(Disposable disposable) {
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
            if (mo149435d()) {
                return;
            }
            long j3 = this.f173692d;
            this.f173690b.onNext(Long.valueOf(j3));
            if (j3 != this.f173691c) {
                this.f173692d = j3 + 1;
            } else {
                DisposableHelper.m149487a(this);
                this.f173690b.onComplete();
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
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(observer, this.f173685c, this.f173686d);
        observer.mo104236a(intervalRangeObserver);
        Scheduler scheduler = this.f173684b;
        if (!(scheduler instanceof TrampolineScheduler)) {
            intervalRangeObserver.m150105a(scheduler.mo149434h(intervalRangeObserver, this.f173687f, this.f173688g, this.f173689h));
            return;
        }
        Scheduler.Worker workerMo149430c = scheduler.mo149430c();
        intervalRangeObserver.m150105a(workerMo149430c);
        workerMo149430c.mo149439e(intervalRangeObserver, this.f173687f, this.f173688g, this.f173689h);
    }
}
