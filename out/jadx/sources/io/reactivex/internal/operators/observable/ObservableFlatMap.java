package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableFlatMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final Function f173487c;

    /* JADX INFO: renamed from: d */
    final boolean f173488d;

    /* JADX INFO: renamed from: f */
    final int f173489f;

    /* JADX INFO: renamed from: g */
    final int f173490g;

    /* JADX INFO: loaded from: classes2.dex */
    static final class InnerObserver<T, U> extends AtomicReference<Disposable> implements Observer<U> {

        /* JADX INFO: renamed from: b */
        final long f173491b;

        /* JADX INFO: renamed from: c */
        final MergeObserver f173492c;

        /* JADX INFO: renamed from: d */
        volatile boolean f173493d;

        /* JADX INFO: renamed from: f */
        volatile SimpleQueue f173494f;

        /* JADX INFO: renamed from: g */
        int f173495g;

        InnerObserver(MergeObserver mergeObserver, long j3) {
            this.f173491b = j3;
            this.f173492c = mergeObserver;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable) && (disposable instanceof QueueDisposable)) {
                QueueDisposable queueDisposable = (QueueDisposable) disposable;
                int iMo149502j = queueDisposable.mo149502j(7);
                if (iMo149502j == 1) {
                    this.f173495g = iMo149502j;
                    this.f173494f = queueDisposable;
                    this.f173493d = true;
                    this.f173492c.m150047f();
                    return;
                }
                if (iMo149502j == 2) {
                    this.f173495g = iMo149502j;
                    this.f173494f = queueDisposable;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m150043b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173493d = true;
            this.f173492c.m150047f();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173492c.f173505j.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            MergeObserver mergeObserver = this.f173492c;
            if (!mergeObserver.f173500d) {
                mergeObserver.m150046e();
            }
            this.f173493d = true;
            this.f173492c.m150047f();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173495g == 0) {
                this.f173492c.m150052m(obj, this);
            } else {
                this.f173492c.m150047f();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class MergeObserver<T, U> extends AtomicInteger implements Disposable, Observer<T> {

        /* JADX INFO: renamed from: s */
        static final InnerObserver[] f173496s = new InnerObserver[0];

        /* JADX INFO: renamed from: t */
        static final InnerObserver[] f173497t = new InnerObserver[0];

        /* JADX INFO: renamed from: b */
        final Observer f173498b;

        /* JADX INFO: renamed from: c */
        final Function f173499c;

        /* JADX INFO: renamed from: d */
        final boolean f173500d;

        /* JADX INFO: renamed from: f */
        final int f173501f;

        /* JADX INFO: renamed from: g */
        final int f173502g;

        /* JADX INFO: renamed from: h */
        volatile SimplePlainQueue f173503h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173504i;

        /* JADX INFO: renamed from: j */
        final AtomicThrowable f173505j = new AtomicThrowable();

        /* JADX INFO: renamed from: k */
        volatile boolean f173506k;

        /* JADX INFO: renamed from: l */
        final AtomicReference f173507l;

        /* JADX INFO: renamed from: m */
        Disposable f173508m;

        /* JADX INFO: renamed from: n */
        long f173509n;

        /* JADX INFO: renamed from: o */
        long f173510o;

        /* JADX INFO: renamed from: p */
        int f173511p;

        /* JADX INFO: renamed from: q */
        Queue f173512q;

        /* JADX INFO: renamed from: r */
        int f173513r;

        MergeObserver(Observer observer, Function function, boolean z2, int i3, int i4) {
            this.f173498b = observer;
            this.f173499c = function;
            this.f173500d = z2;
            this.f173501f = i3;
            this.f173502g = i4;
            if (i3 != Integer.MAX_VALUE) {
                this.f173512q = new ArrayDeque(i3);
            }
            this.f173507l = new AtomicReference(f173496s);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173508m, disposable)) {
                this.f173508m = disposable;
                this.f173498b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m150044b(InnerObserver innerObserver) {
            InnerObserver[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = (InnerObserver[]) this.f173507l.get();
                if (innerObserverArr == f173497t) {
                    innerObserver.m150043b();
                    return false;
                }
                int length = innerObserverArr.length;
                innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
            } while (!AbstractC0565k.m3758a(this.f173507l, innerObserverArr, innerObserverArr2));
            return true;
        }

        /* JADX INFO: renamed from: c */
        boolean m150045c() {
            if (this.f173506k) {
                return true;
            }
            Throwable th = this.f173505j.get();
            if (this.f173500d || th == null) {
                return false;
            }
            m150046e();
            Throwable thM150437b = this.f173505j.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f173498b.onError(thM150437b);
            }
            return true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173506k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Throwable thM150437b;
            if (this.f173506k) {
                return;
            }
            this.f173506k = true;
            if (!m150046e() || (thM150437b = this.f173505j.m150437b()) == null || thM150437b == ExceptionHelper.f175049a) {
                return;
            }
            RxJavaPlugins.m150538s(thM150437b);
        }

        /* JADX INFO: renamed from: e */
        boolean m150046e() {
            InnerObserver[] innerObserverArr;
            this.f173508m.dispose();
            InnerObserver[] innerObserverArr2 = (InnerObserver[]) this.f173507l.get();
            InnerObserver[] innerObserverArr3 = f173497t;
            if (innerObserverArr2 == innerObserverArr3 || (innerObserverArr = (InnerObserver[]) this.f173507l.getAndSet(innerObserverArr3)) == innerObserverArr3) {
                return false;
            }
            for (InnerObserver innerObserver : innerObserverArr) {
                innerObserver.m150043b();
            }
            return true;
        }

        /* JADX INFO: renamed from: f */
        void m150047f() {
            if (getAndIncrement() == 0) {
                m150048g();
            }
        }

        /* JADX WARN: Code duplicated, block: B:113:0x00f5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x00fd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:90:0x00fc A[PHI: r4
          0x00fc: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:77:0x00db, B:89:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: g */
        void m150048g() {
            int size;
            boolean z2;
            Observer observer = this.f173498b;
            int iAddAndGet = 1;
            while (!m150045c()) {
                SimplePlainQueue simplePlainQueue = this.f173503h;
                int i3 = 0;
                if (simplePlainQueue != null) {
                    while (!m150045c()) {
                        Object objPoll = simplePlainQueue.poll();
                        if (objPoll != null) {
                            observer.onNext(objPoll);
                            i3++;
                        }
                    }
                    return;
                }
                if (i3 == 0) {
                    boolean z3 = this.f173504i;
                    SimplePlainQueue simplePlainQueue2 = this.f173503h;
                    InnerObserver[] innerObserverArr = (InnerObserver[]) this.f173507l.get();
                    int length = innerObserverArr.length;
                    if (this.f173501f != Integer.MAX_VALUE) {
                        synchronized (this) {
                            size = this.f173512q.size();
                        }
                    } else {
                        size = 0;
                    }
                    if (z3 && ((simplePlainQueue2 == null || simplePlainQueue2.isEmpty()) && length == 0 && size == 0)) {
                        Throwable thM150437b = this.f173505j.m150437b();
                        if (thM150437b != ExceptionHelper.f175049a) {
                            if (thM150437b == null) {
                                observer.onComplete();
                                return;
                            } else {
                                observer.onError(thM150437b);
                                return;
                            }
                        }
                        return;
                    }
                    if (length != 0) {
                        long j3 = this.f173510o;
                        int i4 = this.f173511p;
                        if (length <= i4 || innerObserverArr[i4].f173491b != j3) {
                            if (length <= i4) {
                                i4 = 0;
                            }
                            for (int i5 = 0; i5 < length && innerObserverArr[i4].f173491b != j3; i5++) {
                                i4++;
                                if (i4 == length) {
                                    i4 = 0;
                                }
                            }
                            this.f173511p = i4;
                            this.f173510o = innerObserverArr[i4].f173491b;
                        }
                        for (int i6 = 0; i6 < length; i6++) {
                            if (m150045c()) {
                                return;
                            }
                            InnerObserver innerObserver = innerObserverArr[i4];
                            SimpleQueue simpleQueue = innerObserver.f173494f;
                            if (simpleQueue != null) {
                                do {
                                    try {
                                        Object objPoll2 = simpleQueue.poll();
                                        if (objPoll2 == null) {
                                            z2 = innerObserver.f173493d;
                                            SimpleQueue simpleQueue2 = innerObserver.f173494f;
                                            if (z2 && (simpleQueue2 == null || simpleQueue2.isEmpty())) {
                                                m150049i(innerObserver);
                                                if (m150045c()) {
                                                    return;
                                                } else {
                                                    i3++;
                                                }
                                            }
                                            i4++;
                                            if (i4 == length) {
                                                i4 = 0;
                                            }
                                        } else {
                                            observer.onNext(objPoll2);
                                        }
                                    } catch (Throwable th) {
                                        Exceptions.m149474b(th);
                                        innerObserver.m150043b();
                                        this.f173505j.m150436a(th);
                                        if (m150045c()) {
                                            return;
                                        }
                                        m150049i(innerObserver);
                                        i3++;
                                        i4++;
                                        if (i4 == length) {
                                        }
                                    }
                                } while (!m150045c());
                                return;
                            }
                            z2 = innerObserver.f173493d;
                            SimpleQueue simpleQueue3 = innerObserver.f173494f;
                            if (z2) {
                                m150049i(innerObserver);
                                if (m150045c()) {
                                    return;
                                } else {
                                    i3++;
                                }
                            }
                            i4++;
                            if (i4 == length) {
                                i4 = 0;
                            }
                        }
                        this.f173511p = i4;
                        this.f173510o = innerObserverArr[i4].f173491b;
                    }
                    if (i3 == 0) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (this.f173501f != Integer.MAX_VALUE) {
                        m150051k(i3);
                    }
                } else if (this.f173501f != Integer.MAX_VALUE) {
                    m150051k(i3);
                }
            }
        }

        /* JADX INFO: renamed from: i */
        void m150049i(InnerObserver innerObserver) {
            InnerObserver[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = (InnerObserver[]) this.f173507l.get();
                int length = innerObserverArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerObserverArr[i3] == innerObserver) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    innerObserverArr2 = f173496s;
                } else {
                    InnerObserver[] innerObserverArr3 = new InnerObserver[length - 1];
                    System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i3);
                    System.arraycopy(innerObserverArr, i3 + 1, innerObserverArr3, i3, (length - i3) - 1);
                    innerObserverArr2 = innerObserverArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f173507l, innerObserverArr, innerObserverArr2));
        }

        /* JADX INFO: renamed from: j */
        void m150050j(ObservableSource observableSource) {
            boolean z2;
            while (observableSource instanceof Callable) {
                if (!m150053n((Callable) observableSource) || this.f173501f == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        observableSource = (ObservableSource) this.f173512q.poll();
                        if (observableSource == null) {
                            z2 = true;
                            this.f173513r--;
                        } else {
                            z2 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z2) {
                    m150047f();
                    return;
                }
            }
            long j3 = this.f173509n;
            this.f173509n = 1 + j3;
            InnerObserver innerObserver = new InnerObserver(this, j3);
            if (m150044b(innerObserver)) {
                observableSource.mo149407b(innerObserver);
            }
        }

        /* JADX INFO: renamed from: k */
        void m150051k(int i3) {
            while (true) {
                int i4 = i3 - 1;
                if (i3 == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        ObservableSource observableSource = (ObservableSource) this.f173512q.poll();
                        if (observableSource == null) {
                            this.f173513r--;
                        } else {
                            m150050j(observableSource);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                i3 = i4;
            }
        }

        /* JADX INFO: renamed from: m */
        void m150052m(Object obj, InnerObserver innerObserver) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f173498b.onNext(obj);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SimpleQueue spscLinkedArrayQueue = innerObserver.f173494f;
                if (spscLinkedArrayQueue == null) {
                    spscLinkedArrayQueue = new SpscLinkedArrayQueue(this.f173502g);
                    innerObserver.f173494f = spscLinkedArrayQueue;
                }
                spscLinkedArrayQueue.offer(obj);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m150048g();
        }

        /* JADX INFO: renamed from: n */
        boolean m150053n(Callable callable) {
            try {
                Object objCall = callable.call();
                if (objCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.f173498b.onNext(objCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    SimplePlainQueue spscLinkedArrayQueue = this.f173503h;
                    if (spscLinkedArrayQueue == null) {
                        spscLinkedArrayQueue = this.f173501f == Integer.MAX_VALUE ? new SpscLinkedArrayQueue(this.f173502g) : new SpscArrayQueue(this.f173501f);
                        this.f173503h = spscLinkedArrayQueue;
                    }
                    if (!spscLinkedArrayQueue.offer(objCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                m150048g();
                return true;
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173505j.m150436a(th);
                m150047f();
                return true;
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173504i) {
                return;
            }
            this.f173504i = true;
            m150047f();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173504i) {
                RxJavaPlugins.m150538s(th);
            } else if (!this.f173505j.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173504i = true;
                m150047f();
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173504i) {
                return;
            }
            try {
                ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173499c.apply(obj), "The mapper returned a null ObservableSource");
                if (this.f173501f != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i3 = this.f173513r;
                            if (i3 == this.f173501f) {
                                this.f173512q.offer(observableSource);
                                return;
                            }
                            this.f173513r = i3 + 1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                m150050j(observableSource);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f173508m.dispose();
                onError(th2);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        if (ObservableScalarXMap.m150187a(this.f173099b, observer, this.f173487c)) {
            return;
        }
        this.f173099b.mo149407b(new MergeObserver(observer, this.f173487c, this.f173488d, this.f173489f, this.f173490g));
    }
}
