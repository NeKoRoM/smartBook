package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableWindowBoundarySelector<T, B, V> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f174273c;

    /* JADX INFO: renamed from: d */
    final Function f174274d;

    /* JADX INFO: renamed from: f */
    final int f174275f;

    /* JADX INFO: loaded from: classes.dex */
    static final class OperatorWindowBoundaryCloseObserver<T, V> extends DisposableObserver<V> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainObserver f174276c;

        /* JADX INFO: renamed from: d */
        final UnicastSubject f174277d;

        /* JADX INFO: renamed from: f */
        boolean f174278f;

        OperatorWindowBoundaryCloseObserver(WindowBoundaryMainObserver windowBoundaryMainObserver, UnicastSubject unicastSubject) {
            this.f174276c = windowBoundaryMainObserver;
            this.f174277d = unicastSubject;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174278f) {
                return;
            }
            this.f174278f = true;
            this.f174276c.m150219k(this);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174278f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174278f = true;
                this.f174276c.m150222n(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            dispose();
            onComplete();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class OperatorWindowBoundaryOpenObserver<T, B> extends DisposableObserver<B> {

        /* JADX INFO: renamed from: c */
        final WindowBoundaryMainObserver f174279c;

        OperatorWindowBoundaryOpenObserver(WindowBoundaryMainObserver windowBoundaryMainObserver) {
            this.f174279c = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174279c.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174279c.m150222n(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174279c.m150223o(obj);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class WindowBoundaryMainObserver<T, B, V> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {

        /* JADX INFO: renamed from: i */
        final ObservableSource f174280i;

        /* JADX INFO: renamed from: j */
        final Function f174281j;

        /* JADX INFO: renamed from: k */
        final int f174282k;

        /* JADX INFO: renamed from: l */
        final CompositeDisposable f174283l;

        /* JADX INFO: renamed from: m */
        Disposable f174284m;

        /* JADX INFO: renamed from: n */
        final AtomicReference f174285n;

        /* JADX INFO: renamed from: o */
        final List f174286o;

        /* JADX INFO: renamed from: p */
        final AtomicLong f174287p;

        /* JADX INFO: renamed from: q */
        final AtomicBoolean f174288q;

        WindowBoundaryMainObserver(Observer observer, ObservableSource observableSource, Function function, int i3) {
            super(observer, new MpscLinkedQueue());
            this.f174285n = new AtomicReference();
            AtomicLong atomicLong = new AtomicLong();
            this.f174287p = atomicLong;
            this.f174288q = new AtomicBoolean();
            this.f174280i = observableSource;
            this.f174281j = function;
            this.f174282k = i3;
            this.f174283l = new CompositeDisposable();
            this.f174286o = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174284m, disposable)) {
                this.f174284m = disposable;
                this.f170807c.mo104236a(this);
                if (this.f174288q.get()) {
                    return;
                }
                OperatorWindowBoundaryOpenObserver operatorWindowBoundaryOpenObserver = new OperatorWindowBoundaryOpenObserver(this);
                if (AbstractC0565k.m3758a(this.f174285n, null, operatorWindowBoundaryOpenObserver)) {
                    this.f174280i.mo149407b(operatorWindowBoundaryOpenObserver);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174288q.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174288q.compareAndSet(false, true)) {
                DisposableHelper.m149487a(this.f174285n);
                if (this.f174287p.decrementAndGet() == 0) {
                    this.f174284m.dispose();
                }
            }
        }

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* JADX INFO: renamed from: g */
        public void mo149556g(Observer observer, Object obj) {
        }

        /* JADX INFO: renamed from: k */
        void m150219k(OperatorWindowBoundaryCloseObserver operatorWindowBoundaryCloseObserver) {
            this.f174283l.mo149457b(operatorWindowBoundaryCloseObserver);
            this.f170808d.offer(new WindowOperation(operatorWindowBoundaryCloseObserver.f174277d, null));
            if (m149554e()) {
                m150221m();
            }
        }

        /* JADX INFO: renamed from: l */
        void m150220l() {
            this.f174283l.dispose();
            DisposableHelper.m149487a(this.f174285n);
        }

        /* JADX INFO: renamed from: m */
        void m150221m() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.f170808d;
            Observer observer = this.f170807c;
            List list = this.f174286o;
            int iMo149552b = 1;
            while (true) {
                boolean z2 = this.f170810g;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z3 = objPoll == null;
                if (z2 && z3) {
                    m150220l();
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
                    return;
                }
                if (z3) {
                    iMo149552b = mo149552b(-iMo149552b);
                    if (iMo149552b == 0) {
                        return;
                    }
                } else if (objPoll instanceof WindowOperation) {
                    WindowOperation windowOperation = (WindowOperation) objPoll;
                    UnicastSubject unicastSubject = windowOperation.f174289a;
                    if (unicastSubject != null) {
                        if (list.remove(unicastSubject)) {
                            windowOperation.f174289a.onComplete();
                            if (this.f174287p.decrementAndGet() == 0) {
                                m150220l();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f174288q.get()) {
                        UnicastSubject unicastSubjectM150632H = UnicastSubject.m150632H(this.f174282k);
                        list.add(unicastSubjectM150632H);
                        observer.onNext(unicastSubjectM150632H);
                        try {
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f174281j.apply(windowOperation.f174290b), "The ObservableSource supplied is null");
                            OperatorWindowBoundaryCloseObserver operatorWindowBoundaryCloseObserver = new OperatorWindowBoundaryCloseObserver(this, unicastSubjectM150632H);
                            if (this.f174283l.mo149458c(operatorWindowBoundaryCloseObserver)) {
                                this.f174287p.getAndIncrement();
                                observableSource.mo149407b(operatorWindowBoundaryCloseObserver);
                            }
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            this.f174288q.set(true);
                            observer.onError(th2);
                        }
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((UnicastSubject) it3.next()).onNext(NotificationLite.m150478k(objPoll));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: n */
        void m150222n(Throwable th) {
            this.f174284m.dispose();
            this.f174283l.dispose();
            onError(th);
        }

        /* JADX INFO: renamed from: o */
        void m150223o(Object obj) {
            this.f170808d.offer(new WindowOperation(null, obj));
            if (m149554e()) {
                m150221m();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f170810g) {
                return;
            }
            this.f170810g = true;
            if (m149554e()) {
                m150221m();
            }
            if (this.f174287p.decrementAndGet() == 0) {
                this.f174283l.dispose();
            }
            this.f170807c.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f170810g) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f170811h = th;
            this.f170810g = true;
            if (m149554e()) {
                m150221m();
            }
            if (this.f174287p.decrementAndGet() == 0) {
                this.f174283l.dispose();
            }
            this.f170807c.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (m149557h()) {
                Iterator it = this.f174286o.iterator();
                while (it.hasNext()) {
                    ((UnicastSubject) it.next()).onNext(obj);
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
            m150221m();
        }
    }

    static final class WindowOperation<T, B> {

        /* JADX INFO: renamed from: a */
        final UnicastSubject f174289a;

        /* JADX INFO: renamed from: b */
        final Object f174290b;

        WindowOperation(UnicastSubject unicastSubject, Object obj) {
            this.f174289a = unicastSubject;
            this.f174290b = obj;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new WindowBoundaryMainObserver(new SerializedObserver(observer), this.f174273c, this.f174274d, this.f174275f));
    }
}
