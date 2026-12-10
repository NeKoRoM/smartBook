package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableWindowTimed<T> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* JADX INFO: renamed from: c */
    final long f174308c;

    /* JADX INFO: renamed from: d */
    final long f174309d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f174310f;

    /* JADX INFO: renamed from: g */
    final Scheduler f174311g;

    /* JADX INFO: renamed from: h */
    final long f174312h;

    /* JADX INFO: renamed from: i */
    final int f174313i;

    /* JADX INFO: renamed from: j */
    final boolean f174314j;

    /* JADX INFO: loaded from: classes13.dex */
    static final class WindowExactBoundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {

        /* JADX INFO: renamed from: i */
        final long f174315i;

        /* JADX INFO: renamed from: j */
        final TimeUnit f174316j;

        /* JADX INFO: renamed from: k */
        final Scheduler f174317k;

        /* JADX INFO: renamed from: l */
        final int f174318l;

        /* JADX INFO: renamed from: m */
        final boolean f174319m;

        /* JADX INFO: renamed from: n */
        final long f174320n;

        /* JADX INFO: renamed from: o */
        final Scheduler.Worker f174321o;

        /* JADX INFO: renamed from: p */
        long f174322p;

        /* JADX INFO: renamed from: q */
        long f174323q;

        /* JADX INFO: renamed from: r */
        Disposable f174324r;

        /* JADX INFO: renamed from: s */
        UnicastSubject f174325s;

        /* JADX INFO: renamed from: t */
        volatile boolean f174326t;

        /* JADX INFO: renamed from: u */
        final SequentialDisposable f174327u;

        static final class ConsumerIndexHolder implements Runnable {

            /* JADX INFO: renamed from: b */
            final long f174328b;

            /* JADX INFO: renamed from: c */
            final WindowExactBoundedObserver f174329c;

            ConsumerIndexHolder(long j3, WindowExactBoundedObserver windowExactBoundedObserver) {
                this.f174328b = j3;
                this.f174329c = windowExactBoundedObserver;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowExactBoundedObserver windowExactBoundedObserver = this.f174329c;
                if (((QueueDrainObserver) windowExactBoundedObserver).f170809f) {
                    windowExactBoundedObserver.f174326t = true;
                } else {
                    ((QueueDrainObserver) windowExactBoundedObserver).f170808d.offer(this);
                }
                if (windowExactBoundedObserver.m149554e()) {
                    windowExactBoundedObserver.m150232n();
                }
            }
        }

        WindowExactBoundedObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3, long j4, boolean z2) {
            super(observer, new MpscLinkedQueue());
            this.f174327u = new SequentialDisposable();
            this.f174315i = j3;
            this.f174316j = timeUnit;
            this.f174317k = scheduler;
            this.f174318l = i3;
            this.f174320n = j4;
            this.f174319m = z2;
            if (z2) {
                this.f174321o = scheduler.mo149430c();
            } else {
                this.f174321o = null;
            }
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            Disposable disposableMo149434h;
            if (DisposableHelper.m149494k(this.f174324r, disposable)) {
                this.f174324r = disposable;
                Observer observer = this.f170807c;
                observer.mo104236a(this);
                if (this.f170809f) {
                    return;
                }
                UnicastSubject unicastSubjectM150632H = UnicastSubject.m150632H(this.f174318l);
                this.f174325s = unicastSubjectM150632H;
                observer.onNext(unicastSubjectM150632H);
                ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f174323q, this);
                if (this.f174319m) {
                    Scheduler.Worker worker = this.f174321o;
                    long j3 = this.f174315i;
                    disposableMo149434h = worker.mo149439e(consumerIndexHolder, j3, j3, this.f174316j);
                } else {
                    Scheduler scheduler = this.f174317k;
                    long j4 = this.f174315i;
                    disposableMo149434h = scheduler.mo149434h(consumerIndexHolder, j4, j4, this.f174316j);
                }
                this.f174327u.m149505a(disposableMo149434h);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170809f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170809f = true;
        }

        /* JADX INFO: renamed from: m */
        void m150231m() {
            DisposableHelper.m149487a(this.f174327u);
            Scheduler.Worker worker = this.f174321o;
            if (worker != null) {
                worker.dispose();
            }
        }

        /* JADX INFO: renamed from: n */
        void m150232n() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f170808d;
            Observer observer = this.f170807c;
            UnicastSubject unicastSubjectM150632H = this.f174325s;
            int iMo149552b = 1;
            while (!this.f174326t) {
                boolean z2 = this.f170810g;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z3 = objPoll == null;
                boolean z4 = objPoll instanceof ConsumerIndexHolder;
                if (z2 && (z3 || z4)) {
                    this.f174325s = null;
                    mpscLinkedQueue.clear();
                    Throwable th = this.f170811h;
                    if (th != null) {
                        unicastSubjectM150632H.onError(th);
                    } else {
                        unicastSubjectM150632H.onComplete();
                    }
                    m150231m();
                    return;
                }
                if (z3) {
                    iMo149552b = mo149552b(-iMo149552b);
                    if (iMo149552b == 0) {
                        return;
                    }
                } else if (z4) {
                    ConsumerIndexHolder consumerIndexHolder = (ConsumerIndexHolder) objPoll;
                    if (!this.f174319m || this.f174323q == consumerIndexHolder.f174328b) {
                        unicastSubjectM150632H.onComplete();
                        this.f174322p = 0L;
                        unicastSubjectM150632H = UnicastSubject.m150632H(this.f174318l);
                        this.f174325s = unicastSubjectM150632H;
                        observer.onNext(unicastSubjectM150632H);
                    }
                } else {
                    unicastSubjectM150632H.onNext(NotificationLite.m150478k(objPoll));
                    long j3 = this.f174322p + 1;
                    if (j3 >= this.f174320n) {
                        this.f174323q++;
                        this.f174322p = 0L;
                        unicastSubjectM150632H.onComplete();
                        unicastSubjectM150632H = UnicastSubject.m150632H(this.f174318l);
                        this.f174325s = unicastSubjectM150632H;
                        this.f170807c.onNext(unicastSubjectM150632H);
                        if (this.f174319m) {
                            Disposable disposable = this.f174327u.get();
                            disposable.dispose();
                            Scheduler.Worker worker = this.f174321o;
                            ConsumerIndexHolder consumerIndexHolder2 = new ConsumerIndexHolder(this.f174323q, this);
                            long j4 = this.f174315i;
                            Disposable disposableMo149439e = worker.mo149439e(consumerIndexHolder2, j4, j4, this.f174316j);
                            if (!this.f174327u.compareAndSet(disposable, disposableMo149439e)) {
                                disposableMo149439e.dispose();
                            }
                        }
                    } else {
                        this.f174322p = j3;
                    }
                }
            }
            this.f174324r.dispose();
            mpscLinkedQueue.clear();
            m150231m();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f170810g = true;
            if (m149554e()) {
                m150232n();
            }
            this.f170807c.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f170811h = th;
            this.f170810g = true;
            if (m149554e()) {
                m150232n();
            }
            this.f170807c.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174326t) {
                return;
            }
            if (m149557h()) {
                UnicastSubject unicastSubject = this.f174325s;
                unicastSubject.onNext(obj);
                long j3 = this.f174322p + 1;
                if (j3 >= this.f174320n) {
                    this.f174323q++;
                    this.f174322p = 0L;
                    unicastSubject.onComplete();
                    UnicastSubject unicastSubjectM150632H = UnicastSubject.m150632H(this.f174318l);
                    this.f174325s = unicastSubjectM150632H;
                    this.f170807c.onNext(unicastSubjectM150632H);
                    if (this.f174319m) {
                        this.f174327u.get().dispose();
                        Scheduler.Worker worker = this.f174321o;
                        ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f174323q, this);
                        long j4 = this.f174315i;
                        DisposableHelper.m149489c(this.f174327u, worker.mo149439e(consumerIndexHolder, j4, j4, this.f174316j));
                    }
                } else {
                    this.f174322p = j3;
                }
                if (mo149552b(-1) == 0) {
                    return;
                }
            } else {
                this.f170808d.offer(NotificationLite.m150481p(obj));
                if (!m149554e()) {
                    return;
                }
            }
            m150232n();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class WindowExactUnboundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: q */
        static final Object f174330q = new Object();

        /* JADX INFO: renamed from: i */
        final long f174331i;

        /* JADX INFO: renamed from: j */
        final TimeUnit f174332j;

        /* JADX INFO: renamed from: k */
        final Scheduler f174333k;

        /* JADX INFO: renamed from: l */
        final int f174334l;

        /* JADX INFO: renamed from: m */
        Disposable f174335m;

        /* JADX INFO: renamed from: n */
        UnicastSubject f174336n;

        /* JADX INFO: renamed from: o */
        final SequentialDisposable f174337o;

        /* JADX INFO: renamed from: p */
        volatile boolean f174338p;

        WindowExactUnboundedObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3) {
            super(observer, new MpscLinkedQueue());
            this.f174337o = new SequentialDisposable();
            this.f174331i = j3;
            this.f174332j = timeUnit;
            this.f174333k = scheduler;
            this.f174334l = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174335m, disposable)) {
                this.f174335m = disposable;
                this.f174336n = UnicastSubject.m150632H(this.f174334l);
                Observer observer = this.f170807c;
                observer.mo104236a(this);
                observer.onNext(this.f174336n);
                if (this.f170809f) {
                    return;
                }
                Scheduler scheduler = this.f174333k;
                long j3 = this.f174331i;
                this.f174337o.m149505a(scheduler.mo149434h(this, j3, j3, this.f174332j));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170809f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170809f = true;
        }

        /* JADX INFO: renamed from: k */
        void m150233k() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f170808d;
            Observer observer = this.f170807c;
            UnicastSubject unicastSubjectM150632H = this.f174336n;
            int iMo149552b = 1;
            while (true) {
                boolean z2 = this.f174338p;
                boolean z3 = this.f170810g;
                Object objPoll = mpscLinkedQueue.poll();
                if (z3 && (objPoll == null || objPoll == f174330q)) {
                    break;
                }
                if (objPoll == null) {
                    iMo149552b = mo149552b(-iMo149552b);
                    if (iMo149552b == 0) {
                        return;
                    }
                } else if (objPoll == f174330q) {
                    unicastSubjectM150632H.onComplete();
                    if (z2) {
                        this.f174335m.dispose();
                    } else {
                        unicastSubjectM150632H = UnicastSubject.m150632H(this.f174334l);
                        this.f174336n = unicastSubjectM150632H;
                        observer.onNext(unicastSubjectM150632H);
                    }
                } else {
                    unicastSubjectM150632H.onNext(NotificationLite.m150478k(objPoll));
                }
            }
            this.f174336n = null;
            mpscLinkedQueue.clear();
            Throwable th = this.f170811h;
            if (th != null) {
                unicastSubjectM150632H.onError(th);
            } else {
                unicastSubjectM150632H.onComplete();
            }
            this.f174337o.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f170810g = true;
            if (m149554e()) {
                m150233k();
            }
            this.f170807c.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f170811h = th;
            this.f170810g = true;
            if (m149554e()) {
                m150233k();
            }
            this.f170807c.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174338p) {
                return;
            }
            if (m149557h()) {
                this.f174336n.onNext(obj);
                if (mo149552b(-1) == 0) {
                    return;
                }
            } else {
                this.f170808d.offer(NotificationLite.m150481p(obj));
                if (!m149554e()) {
                    return;
                }
            }
            m150233k();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f170809f) {
                this.f174338p = true;
            }
            this.f170808d.offer(f174330q);
            if (m149554e()) {
                m150233k();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class WindowSkipObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable, Runnable {

        /* JADX INFO: renamed from: i */
        final long f174339i;

        /* JADX INFO: renamed from: j */
        final long f174340j;

        /* JADX INFO: renamed from: k */
        final TimeUnit f174341k;

        /* JADX INFO: renamed from: l */
        final Scheduler.Worker f174342l;

        /* JADX INFO: renamed from: m */
        final int f174343m;

        /* JADX INFO: renamed from: n */
        final List f174344n;

        /* JADX INFO: renamed from: o */
        Disposable f174345o;

        /* JADX INFO: renamed from: p */
        volatile boolean f174346p;

        /* JADX INFO: loaded from: classes10.dex */
        final class CompletionTask implements Runnable {

            /* JADX INFO: renamed from: b */
            private final UnicastSubject f174347b;

            CompletionTask(UnicastSubject unicastSubject) {
                this.f174347b = unicastSubject;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowSkipObserver.this.m150234k(this.f174347b);
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        static final class SubjectWork<T> {

            /* JADX INFO: renamed from: a */
            final UnicastSubject f174349a;

            /* JADX INFO: renamed from: b */
            final boolean f174350b;

            SubjectWork(UnicastSubject unicastSubject, boolean z2) {
                this.f174349a = unicastSubject;
                this.f174350b = z2;
            }
        }

        WindowSkipObserver(Observer observer, long j3, long j4, TimeUnit timeUnit, Scheduler.Worker worker, int i3) {
            super(observer, new MpscLinkedQueue());
            this.f174339i = j3;
            this.f174340j = j4;
            this.f174341k = timeUnit;
            this.f174342l = worker;
            this.f174343m = i3;
            this.f174344n = new LinkedList();
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174345o, disposable)) {
                this.f174345o = disposable;
                this.f170807c.mo104236a(this);
                if (this.f170809f) {
                    return;
                }
                UnicastSubject unicastSubjectM150632H = UnicastSubject.m150632H(this.f174343m);
                this.f174344n.add(unicastSubjectM150632H);
                this.f170807c.onNext(unicastSubjectM150632H);
                this.f174342l.mo149438c(new CompletionTask(unicastSubjectM150632H), this.f174339i, this.f174341k);
                Scheduler.Worker worker = this.f174342l;
                long j3 = this.f174340j;
                worker.mo149439e(this, j3, j3, this.f174341k);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170809f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170809f = true;
        }

        /* JADX INFO: renamed from: k */
        void m150234k(UnicastSubject unicastSubject) {
            this.f170808d.offer(new SubjectWork(unicastSubject, false));
            if (m149554e()) {
                m150235l();
            }
        }

        /* JADX INFO: renamed from: l */
        void m150235l() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f170808d;
            Observer observer = this.f170807c;
            List list = this.f174344n;
            int iMo149552b = 1;
            while (!this.f174346p) {
                boolean z2 = this.f170810g;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z3 = objPoll == null;
                boolean z4 = objPoll instanceof SubjectWork;
                if (z2 && (z3 || z4)) {
                    mpscLinkedQueue.clear();
                    Throwable th = this.f170811h;
                    if (th != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((UnicastSubject) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((UnicastSubject) it2.next()).onComplete();
                        }
                    }
                    list.clear();
                    this.f174342l.dispose();
                    return;
                }
                if (z3) {
                    iMo149552b = mo149552b(-iMo149552b);
                    if (iMo149552b == 0) {
                        return;
                    }
                } else if (z4) {
                    SubjectWork subjectWork = (SubjectWork) objPoll;
                    if (!subjectWork.f174350b) {
                        list.remove(subjectWork.f174349a);
                        subjectWork.f174349a.onComplete();
                        if (list.isEmpty() && this.f170809f) {
                            this.f174346p = true;
                        }
                    } else if (!this.f170809f) {
                        UnicastSubject unicastSubjectM150632H = UnicastSubject.m150632H(this.f174343m);
                        list.add(unicastSubjectM150632H);
                        observer.onNext(unicastSubjectM150632H);
                        this.f174342l.mo149438c(new CompletionTask(unicastSubjectM150632H), this.f174339i, this.f174341k);
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((UnicastSubject) it3.next()).onNext(objPoll);
                    }
                }
            }
            this.f174345o.dispose();
            mpscLinkedQueue.clear();
            list.clear();
            this.f174342l.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f170810g = true;
            if (m149554e()) {
                m150235l();
            }
            this.f170807c.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f170811h = th;
            this.f170810g = true;
            if (m149554e()) {
                m150235l();
            }
            this.f170807c.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (m149557h()) {
                Iterator it = this.f174344n.iterator();
                while (it.hasNext()) {
                    ((UnicastSubject) it.next()).onNext(obj);
                }
                if (mo149552b(-1) == 0) {
                    return;
                }
            } else {
                this.f170808d.offer(obj);
                if (!m149554e()) {
                    return;
                }
            }
            m150235l();
        }

        @Override // java.lang.Runnable
        public void run() {
            SubjectWork subjectWork = new SubjectWork(UnicastSubject.m150632H(this.f174343m), true);
            if (!this.f170809f) {
                this.f170808d.offer(subjectWork);
            }
            if (m149554e()) {
                m150235l();
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        long j3 = this.f174308c;
        long j4 = this.f174309d;
        if (j3 != j4) {
            this.f173099b.mo149407b(new WindowSkipObserver(serializedObserver, j3, j4, this.f174310f, this.f174311g.mo149430c(), this.f174313i));
            return;
        }
        long j5 = this.f174312h;
        if (j5 == Long.MAX_VALUE) {
            this.f173099b.mo149407b(new WindowExactUnboundedObserver(serializedObserver, this.f174308c, this.f174310f, this.f174311g, this.f174313i));
        } else {
            this.f173099b.mo149407b(new WindowExactBoundedObserver(serializedObserver, j3, this.f174310f, this.f174311g, this.f174313i, j5, this.f174314j));
        }
    }
}
