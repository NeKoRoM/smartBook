package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f173617c;

    /* JADX INFO: renamed from: d */
    final Function f173618d;

    /* JADX INFO: renamed from: f */
    final Function f173619f;

    /* JADX INFO: renamed from: g */
    final BiFunction f173620g;

    /* JADX INFO: loaded from: classes6.dex */
    static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, JoinSupport {

        /* JADX INFO: renamed from: p */
        static final Integer f173621p = 1;

        /* JADX INFO: renamed from: q */
        static final Integer f173622q = 2;

        /* JADX INFO: renamed from: r */
        static final Integer f173623r = 3;

        /* JADX INFO: renamed from: s */
        static final Integer f173624s = 4;

        /* JADX INFO: renamed from: b */
        final Observer f173625b;

        /* JADX INFO: renamed from: i */
        final Function f173631i;

        /* JADX INFO: renamed from: j */
        final Function f173632j;

        /* JADX INFO: renamed from: k */
        final BiFunction f173633k;

        /* JADX INFO: renamed from: m */
        int f173635m;

        /* JADX INFO: renamed from: n */
        int f173636n;

        /* JADX INFO: renamed from: o */
        volatile boolean f173637o;

        /* JADX INFO: renamed from: d */
        final CompositeDisposable f173627d = new CompositeDisposable();

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f173626c = new SpscLinkedArrayQueue(Observable.m149400g());

        /* JADX INFO: renamed from: f */
        final Map f173628f = new LinkedHashMap();

        /* JADX INFO: renamed from: g */
        final Map f173629g = new LinkedHashMap();

        /* JADX INFO: renamed from: h */
        final AtomicReference f173630h = new AtomicReference();

        /* JADX INFO: renamed from: l */
        final AtomicInteger f173634l = new AtomicInteger(2);

        GroupJoinDisposable(Observer observer, Function function, Function function2, BiFunction biFunction) {
            this.f173625b = observer;
            this.f173631i = function;
            this.f173632j = function2;
            this.f173633k = biFunction;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: a */
        public void mo150083a(Throwable th) {
            if (ExceptionHelper.m150455a(this.f173630h, th)) {
                m150089i();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: b */
        public void mo150084b(Throwable th) {
            if (!ExceptionHelper.m150455a(this.f173630h, th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173634l.decrementAndGet();
                m150089i();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: c */
        public void mo150085c(boolean z2, Object obj) {
            synchronized (this) {
                try {
                    this.f173626c.m150343p(z2 ? f173621p : f173622q, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m150089i();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173637o;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173637o) {
                return;
            }
            this.f173637o = true;
            m150088g();
            if (getAndIncrement() == 0) {
                this.f173626c.clear();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: e */
        public void mo150086e(boolean z2, LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                try {
                    this.f173626c.m150343p(z2 ? f173623r : f173624s, leftRightEndObserver);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m150089i();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: f */
        public void mo150087f(LeftRightObserver leftRightObserver) {
            this.f173627d.mo149457b(leftRightObserver);
            this.f173634l.decrementAndGet();
            m150089i();
        }

        /* JADX INFO: renamed from: g */
        void m150088g() {
            this.f173627d.dispose();
        }

        /* JADX INFO: renamed from: i */
        void m150089i() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f173626c;
            Observer observer = this.f173625b;
            int iAddAndGet = 1;
            while (!this.f173637o) {
                if (((Throwable) this.f173630h.get()) != null) {
                    spscLinkedArrayQueue.clear();
                    m150088g();
                    m150090j(observer);
                    return;
                }
                boolean z2 = this.f173634l.get() == 0;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z3 = num == null;
                if (z2 && z3) {
                    Iterator it = this.f173628f.values().iterator();
                    while (it.hasNext()) {
                        ((UnicastSubject) it.next()).onComplete();
                    }
                    this.f173628f.clear();
                    this.f173629g.clear();
                    this.f173627d.dispose();
                    observer.onComplete();
                    return;
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == f173621p) {
                        UnicastSubject unicastSubjectM150631G = UnicastSubject.m150631G();
                        int i3 = this.f173635m;
                        this.f173635m = i3 + 1;
                        this.f173628f.put(Integer.valueOf(i3), unicastSubjectM150631G);
                        try {
                            ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173631i.apply(objPoll), "The leftEnd returned a null ObservableSource");
                            LeftRightEndObserver leftRightEndObserver = new LeftRightEndObserver(this, true, i3);
                            this.f173627d.mo149458c(leftRightEndObserver);
                            observableSource.mo149407b(leftRightEndObserver);
                            if (((Throwable) this.f173630h.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m150088g();
                                m150090j(observer);
                                return;
                            } else {
                                try {
                                    observer.onNext(ObjectHelper.m149532d(this.f173633k.apply(objPoll, unicastSubjectM150631G), "The resultSelector returned a null value"));
                                    Iterator it2 = this.f173629g.values().iterator();
                                    while (it2.hasNext()) {
                                        unicastSubjectM150631G.onNext(it2.next());
                                    }
                                } catch (Throwable th) {
                                    m150091k(th, observer, spscLinkedArrayQueue);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            m150091k(th2, observer, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f173622q) {
                        int i4 = this.f173636n;
                        this.f173636n = i4 + 1;
                        this.f173629g.put(Integer.valueOf(i4), objPoll);
                        try {
                            ObservableSource observableSource2 = (ObservableSource) ObjectHelper.m149532d(this.f173632j.apply(objPoll), "The rightEnd returned a null ObservableSource");
                            LeftRightEndObserver leftRightEndObserver2 = new LeftRightEndObserver(this, false, i4);
                            this.f173627d.mo149458c(leftRightEndObserver2);
                            observableSource2.mo149407b(leftRightEndObserver2);
                            if (((Throwable) this.f173630h.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m150088g();
                                m150090j(observer);
                                return;
                            } else {
                                Iterator it3 = this.f173628f.values().iterator();
                                while (it3.hasNext()) {
                                    ((UnicastSubject) it3.next()).onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            m150091k(th3, observer, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f173623r) {
                        LeftRightEndObserver leftRightEndObserver3 = (LeftRightEndObserver) objPoll;
                        UnicastSubject unicastSubject = (UnicastSubject) this.f173628f.remove(Integer.valueOf(leftRightEndObserver3.f173640d));
                        this.f173627d.mo149456a(leftRightEndObserver3);
                        if (unicastSubject != null) {
                            unicastSubject.onComplete();
                        }
                    } else if (num == f173624s) {
                        LeftRightEndObserver leftRightEndObserver4 = (LeftRightEndObserver) objPoll;
                        this.f173629g.remove(Integer.valueOf(leftRightEndObserver4.f173640d));
                        this.f173627d.mo149456a(leftRightEndObserver4);
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        /* JADX INFO: renamed from: j */
        void m150090j(Observer observer) {
            Throwable thM150456b = ExceptionHelper.m150456b(this.f173630h);
            Iterator it = this.f173628f.values().iterator();
            while (it.hasNext()) {
                ((UnicastSubject) it.next()).onError(thM150456b);
            }
            this.f173628f.clear();
            this.f173629g.clear();
            observer.onError(thM150456b);
        }

        /* JADX INFO: renamed from: k */
        void m150091k(Throwable th, Observer observer, SpscLinkedArrayQueue spscLinkedArrayQueue) {
            Exceptions.m149474b(th);
            ExceptionHelper.m150455a(this.f173630h, th);
            spscLinkedArrayQueue.clear();
            m150088g();
            m150090j(observer);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    interface JoinSupport {
        /* JADX INFO: renamed from: a */
        void mo150083a(Throwable th);

        /* JADX INFO: renamed from: b */
        void mo150084b(Throwable th);

        /* JADX INFO: renamed from: c */
        void mo150085c(boolean z2, Object obj);

        /* JADX INFO: renamed from: e */
        void mo150086e(boolean z2, LeftRightEndObserver leftRightEndObserver);

        /* JADX INFO: renamed from: f */
        void mo150087f(LeftRightObserver leftRightObserver);
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class LeftRightEndObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final JoinSupport f173638b;

        /* JADX INFO: renamed from: c */
        final boolean f173639c;

        /* JADX INFO: renamed from: d */
        final int f173640d;

        LeftRightEndObserver(JoinSupport joinSupport, boolean z2, int i3) {
            this.f173638b = joinSupport;
            this.f173639c = z2;
            this.f173640d = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173638b.mo150086e(this.f173639c, this);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173638b.mo150083a(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (DisposableHelper.m149487a(this)) {
                this.f173638b.mo150086e(this.f173639c, this);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class LeftRightObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final JoinSupport f173641b;

        /* JADX INFO: renamed from: c */
        final boolean f173642c;

        LeftRightObserver(JoinSupport joinSupport, boolean z2) {
            this.f173641b = joinSupport;
            this.f173642c = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173641b.mo150087f(this);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173641b.mo150084b(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173641b.mo150085c(this.f173642c, obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        GroupJoinDisposable groupJoinDisposable = new GroupJoinDisposable(observer, this.f173618d, this.f173619f, this.f173620g);
        observer.mo104236a(groupJoinDisposable);
        LeftRightObserver leftRightObserver = new LeftRightObserver(groupJoinDisposable, true);
        groupJoinDisposable.f173627d.mo149458c(leftRightObserver);
        LeftRightObserver leftRightObserver2 = new LeftRightObserver(groupJoinDisposable, false);
        groupJoinDisposable.f173627d.mo149458c(leftRightObserver2);
        this.f173099b.mo149407b(leftRightObserver);
        this.f173617c.mo149407b(leftRightObserver2);
    }
}
