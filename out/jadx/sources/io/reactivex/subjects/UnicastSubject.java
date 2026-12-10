package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
public final class UnicastSubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: b */
    final SpscLinkedArrayQueue f175341b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f175342c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f175343d;

    /* JADX INFO: renamed from: f */
    final boolean f175344f;

    /* JADX INFO: renamed from: g */
    volatile boolean f175345g;

    /* JADX INFO: renamed from: h */
    volatile boolean f175346h;

    /* JADX INFO: renamed from: i */
    Throwable f175347i;

    /* JADX INFO: renamed from: j */
    final AtomicBoolean f175348j;

    /* JADX INFO: renamed from: k */
    final BasicIntQueueDisposable f175349k;

    /* JADX INFO: renamed from: l */
    boolean f175350l;

    /* JADX INFO: loaded from: classes6.dex */
    final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        UnicastQueueDisposable() {
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            UnicastSubject.this.f175341b.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return UnicastSubject.this.f175345g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (UnicastSubject.this.f175345g) {
                return;
            }
            UnicastSubject.this.f175345g = true;
            UnicastSubject.this.m150634J();
            UnicastSubject.this.f175342c.lazySet(null);
            if (UnicastSubject.this.f175349k.getAndIncrement() == 0) {
                UnicastSubject.this.f175342c.lazySet(null);
                UnicastSubject unicastSubject = UnicastSubject.this;
                if (unicastSubject.f175350l) {
                    return;
                }
                unicastSubject.f175341b.clear();
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return UnicastSubject.this.f175341b.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            UnicastSubject.this.f175350l = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            return UnicastSubject.this.f175341b.poll();
        }
    }

    UnicastSubject(int i3, Runnable runnable, boolean z2) {
        this.f175341b = new SpscLinkedArrayQueue(ObjectHelper.m149533e(i3, "capacityHint"));
        this.f175343d = new AtomicReference(ObjectHelper.m149532d(runnable, "onTerminate"));
        this.f175344f = z2;
        this.f175342c = new AtomicReference();
        this.f175348j = new AtomicBoolean();
        this.f175349k = new UnicastQueueDisposable();
    }

    UnicastSubject(int i3, boolean z2) {
        this.f175341b = new SpscLinkedArrayQueue(ObjectHelper.m149533e(i3, "capacityHint"));
        this.f175343d = new AtomicReference();
        this.f175344f = z2;
        this.f175342c = new AtomicReference();
        this.f175348j = new AtomicBoolean();
        this.f175349k = new UnicastQueueDisposable();
    }

    /* JADX INFO: renamed from: G */
    public static UnicastSubject m150631G() {
        return new UnicastSubject(Observable.m149400g(), true);
    }

    /* JADX INFO: renamed from: H */
    public static UnicastSubject m150632H(int i3) {
        return new UnicastSubject(i3, true);
    }

    /* JADX INFO: renamed from: I */
    public static UnicastSubject m150633I(int i3, Runnable runnable) {
        return new UnicastSubject(i3, runnable, true);
    }

    /* JADX INFO: renamed from: J */
    void m150634J() {
        Runnable runnable = (Runnable) this.f175343d.get();
        if (runnable == null || !AbstractC0565k.m3758a(this.f175343d, runnable, null)) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: renamed from: K */
    void m150635K() {
        if (this.f175349k.getAndIncrement() != 0) {
            return;
        }
        Observer observer = (Observer) this.f175342c.get();
        int iAddAndGet = 1;
        while (observer == null) {
            iAddAndGet = this.f175349k.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                observer = (Observer) this.f175342c.get();
            }
        }
        if (this.f175350l) {
            m150636L(observer);
        } else {
            m150637M(observer);
        }
    }

    /* JADX INFO: renamed from: L */
    void m150636L(Observer observer) {
        SpscLinkedArrayQueue spscLinkedArrayQueue = this.f175341b;
        boolean z2 = this.f175344f;
        int iAddAndGet = 1;
        while (!this.f175345g) {
            boolean z3 = this.f175346h;
            if (!z2 && z3 && m150639O(spscLinkedArrayQueue, observer)) {
                return;
            }
            observer.onNext(null);
            if (z3) {
                m150638N(observer);
                return;
            } else {
                iAddAndGet = this.f175349k.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        this.f175342c.lazySet(null);
    }

    /* JADX INFO: renamed from: M */
    void m150637M(Observer observer) {
        SpscLinkedArrayQueue spscLinkedArrayQueue = this.f175341b;
        boolean z2 = this.f175344f;
        boolean z3 = true;
        int iAddAndGet = 1;
        while (!this.f175345g) {
            boolean z4 = this.f175346h;
            Object objPoll = this.f175341b.poll();
            boolean z5 = objPoll == null;
            if (z4) {
                if (!z2 && z3) {
                    if (m150639O(spscLinkedArrayQueue, observer)) {
                        return;
                    } else {
                        z3 = false;
                    }
                }
                if (z5) {
                    m150638N(observer);
                    return;
                }
            }
            if (z5) {
                iAddAndGet = this.f175349k.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                observer.onNext(objPoll);
            }
        }
        this.f175342c.lazySet(null);
        spscLinkedArrayQueue.clear();
    }

    /* JADX INFO: renamed from: N */
    void m150638N(Observer observer) {
        this.f175342c.lazySet(null);
        Throwable th = this.f175347i;
        if (th != null) {
            observer.onError(th);
        } else {
            observer.onComplete();
        }
    }

    /* JADX INFO: renamed from: O */
    boolean m150639O(SimpleQueue simpleQueue, Observer observer) {
        Throwable th = this.f175347i;
        if (th == null) {
            return false;
        }
        this.f175342c.lazySet(null);
        simpleQueue.clear();
        observer.onError(th);
        return true;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (this.f175346h || this.f175345g) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.f175346h || this.f175345g) {
            return;
        }
        this.f175346h = true;
        m150634J();
        m150635K();
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175346h || this.f175345g) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175347i = th;
        this.f175346h = true;
        m150634J();
        m150635K();
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175346h || this.f175345g) {
            return;
        }
        this.f175341b.offer(obj);
        m150635K();
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (this.f175348j.get() || !this.f175348j.compareAndSet(false, true)) {
            EmptyDisposable.m149500n(new IllegalStateException("Only a single observer allowed."), observer);
            return;
        }
        observer.mo104236a(this.f175349k);
        this.f175342c.lazySet(observer);
        if (this.f175345g) {
            this.f175342c.lazySet(null);
        } else {
            m150635K();
        }
    }
}
