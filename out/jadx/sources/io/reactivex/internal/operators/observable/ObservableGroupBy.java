package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.observables.GroupedObservable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableGroupBy<T, K, V> extends AbstractObservableWithUpstream<T, GroupedObservable<K, V>> {

    /* JADX INFO: renamed from: c */
    final Function f173594c;

    /* JADX INFO: renamed from: d */
    final Function f173595d;

    /* JADX INFO: renamed from: f */
    final int f173596f;

    /* JADX INFO: renamed from: g */
    final boolean f173597g;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: k */
        static final Object f173598k = new Object();

        /* JADX INFO: renamed from: b */
        final Observer f173599b;

        /* JADX INFO: renamed from: c */
        final Function f173600c;

        /* JADX INFO: renamed from: d */
        final Function f173601d;

        /* JADX INFO: renamed from: f */
        final int f173602f;

        /* JADX INFO: renamed from: g */
        final boolean f173603g;

        /* JADX INFO: renamed from: i */
        Disposable f173605i;

        /* JADX INFO: renamed from: j */
        final AtomicBoolean f173606j = new AtomicBoolean();

        /* JADX INFO: renamed from: h */
        final Map f173604h = new ConcurrentHashMap();

        public GroupByObserver(Observer observer, Function function, Function function2, int i3, boolean z2) {
            this.f173599b = observer;
            this.f173600c = function;
            this.f173601d = function2;
            this.f173602f = i3;
            this.f173603g = z2;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173605i, disposable)) {
                this.f173605i = disposable;
                this.f173599b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m150076b(Object obj) {
            if (obj == null) {
                obj = f173598k;
            }
            this.f173604h.remove(obj);
            if (decrementAndGet() == 0) {
                this.f173605i.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173606j.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173606j.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f173605i.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.f173604h.values());
            this.f173604h.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((GroupedUnicast) it.next()).onComplete();
            }
            this.f173599b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.f173604h.values());
            this.f173604h.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((GroupedUnicast) it.next()).onError(th);
            }
            this.f173599b.onError(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            try {
                Object objApply = this.f173600c.apply(obj);
                Object obj2 = objApply != null ? objApply : f173598k;
                GroupedUnicast groupedUnicastM150077F = (GroupedUnicast) this.f173604h.get(obj2);
                if (groupedUnicastM150077F == null) {
                    if (this.f173606j.get()) {
                        return;
                    }
                    groupedUnicastM150077F = GroupedUnicast.m150077F(objApply, this.f173602f, this, this.f173603g);
                    this.f173604h.put(obj2, groupedUnicastM150077F);
                    getAndIncrement();
                    this.f173599b.onNext(groupedUnicastM150077F);
                }
                try {
                    groupedUnicastM150077F.onNext(ObjectHelper.m149532d(this.f173601d.apply(obj), "The value supplied is null"));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f173605i.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f173605i.dispose();
                onError(th2);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class GroupedUnicast<K, T> extends GroupedObservable<K, T> {

        /* JADX INFO: renamed from: c */
        final State f173607c;

        protected GroupedUnicast(Object obj, State state) {
            super(obj);
            this.f173607c = state;
        }

        /* JADX INFO: renamed from: F */
        public static GroupedUnicast m150077F(Object obj, int i3, GroupByObserver groupByObserver, boolean z2) {
            return new GroupedUnicast(obj, new State(i3, groupByObserver, obj, z2));
        }

        public void onComplete() {
            this.f173607c.m150080e();
        }

        public void onError(Throwable th) {
            this.f173607c.m150081f(th);
        }

        public void onNext(Object obj) {
            this.f173607c.m150082g(obj);
        }

        @Override // io.reactivex.Observable
        /* JADX INFO: renamed from: z */
        protected void mo149426z(Observer observer) {
            this.f173607c.mo149407b(observer);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class State<T, K> extends AtomicInteger implements Disposable, ObservableSource<T> {

        /* JADX INFO: renamed from: b */
        final Object f173608b;

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f173609c;

        /* JADX INFO: renamed from: d */
        final GroupByObserver f173610d;

        /* JADX INFO: renamed from: f */
        final boolean f173611f;

        /* JADX INFO: renamed from: g */
        volatile boolean f173612g;

        /* JADX INFO: renamed from: h */
        Throwable f173613h;

        /* JADX INFO: renamed from: i */
        final AtomicBoolean f173614i = new AtomicBoolean();

        /* JADX INFO: renamed from: j */
        final AtomicBoolean f173615j = new AtomicBoolean();

        /* JADX INFO: renamed from: k */
        final AtomicReference f173616k = new AtomicReference();

        State(int i3, GroupByObserver groupByObserver, Object obj, boolean z2) {
            this.f173609c = new SpscLinkedArrayQueue(i3);
            this.f173610d = groupByObserver;
            this.f173608b = obj;
            this.f173611f = z2;
        }

        /* JADX INFO: renamed from: a */
        boolean m150078a(boolean z2, boolean z3, Observer observer, boolean z4) {
            if (this.f173614i.get()) {
                this.f173609c.clear();
                this.f173610d.m150076b(this.f173608b);
                this.f173616k.lazySet(null);
                return true;
            }
            if (!z2) {
                return false;
            }
            if (z4) {
                if (!z3) {
                    return false;
                }
                Throwable th = this.f173613h;
                this.f173616k.lazySet(null);
                if (th != null) {
                    observer.onError(th);
                } else {
                    observer.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f173613h;
            if (th2 != null) {
                this.f173609c.clear();
                this.f173616k.lazySet(null);
                observer.onError(th2);
                return true;
            }
            if (!z3) {
                return false;
            }
            this.f173616k.lazySet(null);
            observer.onComplete();
            return true;
        }

        @Override // io.reactivex.ObservableSource
        /* JADX INFO: renamed from: b */
        public void mo149407b(Observer observer) {
            if (!this.f173615j.compareAndSet(false, true)) {
                EmptyDisposable.m149500n(new IllegalStateException("Only one Observer allowed!"), observer);
                return;
            }
            observer.mo104236a(this);
            this.f173616k.lazySet(observer);
            if (this.f173614i.get()) {
                this.f173616k.lazySet(null);
            } else {
                m150079c();
            }
        }

        /* JADX INFO: renamed from: c */
        void m150079c() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f173609c;
            boolean z2 = this.f173611f;
            Observer observer = (Observer) this.f173616k.get();
            int iAddAndGet = 1;
            while (true) {
                if (observer != null) {
                    while (true) {
                        boolean z3 = this.f173612g;
                        Object objPoll = spscLinkedArrayQueue.poll();
                        boolean z4 = objPoll == null;
                        if (m150078a(z3, z4, observer, z2)) {
                            return;
                        }
                        if (z4) {
                            break;
                        } else {
                            observer.onNext(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (observer == null) {
                    observer = (Observer) this.f173616k.get();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173614i.get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173614i.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.f173616k.lazySet(null);
                this.f173610d.m150076b(this.f173608b);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m150080e() {
            this.f173612g = true;
            m150079c();
        }

        /* JADX INFO: renamed from: f */
        public void m150081f(Throwable th) {
            this.f173613h = th;
            this.f173612g = true;
            m150079c();
        }

        /* JADX INFO: renamed from: g */
        public void m150082g(Object obj) {
            this.f173609c.offer(obj);
            m150079c();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new GroupByObserver(observer, this.f173594c, this.f173595d, this.f173596f, this.f173597g));
    }
}
