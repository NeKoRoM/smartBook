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
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableSwitchMap<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f174077c;

    /* JADX INFO: renamed from: d */
    final int f174078d;

    /* JADX INFO: renamed from: f */
    final boolean f174079f;

    /* JADX INFO: loaded from: classes5.dex */
    static final class SwitchMapInnerObserver<T, R> extends AtomicReference<Disposable> implements Observer<R> {

        /* JADX INFO: renamed from: b */
        final SwitchMapObserver f174080b;

        /* JADX INFO: renamed from: c */
        final long f174081c;

        /* JADX INFO: renamed from: d */
        final int f174082d;

        /* JADX INFO: renamed from: f */
        volatile SimpleQueue f174083f;

        /* JADX INFO: renamed from: g */
        volatile boolean f174084g;

        SwitchMapInnerObserver(SwitchMapObserver switchMapObserver, long j3, int i3) {
            this.f174080b = switchMapObserver;
            this.f174081c = j3;
            this.f174082d = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iMo149502j = queueDisposable.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f174083f = queueDisposable;
                        this.f174084g = true;
                        this.f174080b.m150200c();
                        return;
                    } else if (iMo149502j == 2) {
                        this.f174083f = queueDisposable;
                        return;
                    }
                }
                this.f174083f = new SpscLinkedArrayQueue(this.f174082d);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m150198b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174081c == this.f174080b.f174095l) {
                this.f174084g = true;
                this.f174080b.m150200c();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174080b.m150201e(this, th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174081c == this.f174080b.f174095l) {
                if (obj != null) {
                    this.f174083f.offer(obj);
                }
                this.f174080b.m150200c();
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class SwitchMapObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: m */
        static final SwitchMapInnerObserver f174085m;

        /* JADX INFO: renamed from: b */
        final Observer f174086b;

        /* JADX INFO: renamed from: c */
        final Function f174087c;

        /* JADX INFO: renamed from: d */
        final int f174088d;

        /* JADX INFO: renamed from: f */
        final boolean f174089f;

        /* JADX INFO: renamed from: h */
        volatile boolean f174091h;

        /* JADX INFO: renamed from: i */
        volatile boolean f174092i;

        /* JADX INFO: renamed from: j */
        Disposable f174093j;

        /* JADX INFO: renamed from: l */
        volatile long f174095l;

        /* JADX INFO: renamed from: k */
        final AtomicReference f174094k = new AtomicReference();

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f174090g = new AtomicThrowable();

        static {
            SwitchMapInnerObserver switchMapInnerObserver = new SwitchMapInnerObserver(null, -1L, 1);
            f174085m = switchMapInnerObserver;
            switchMapInnerObserver.m150198b();
        }

        SwitchMapObserver(Observer observer, Function function, int i3, boolean z2) {
            this.f174086b = observer;
            this.f174087c = function;
            this.f174088d = i3;
            this.f174089f = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174093j, disposable)) {
                this.f174093j = disposable;
                this.f174086b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150199b() {
            SwitchMapInnerObserver switchMapInnerObserver;
            SwitchMapInnerObserver switchMapInnerObserver2 = (SwitchMapInnerObserver) this.f174094k.get();
            SwitchMapInnerObserver switchMapInnerObserver3 = f174085m;
            if (switchMapInnerObserver2 == switchMapInnerObserver3 || (switchMapInnerObserver = (SwitchMapInnerObserver) this.f174094k.getAndSet(switchMapInnerObserver3)) == switchMapInnerObserver3 || switchMapInnerObserver == null) {
                return;
            }
            switchMapInnerObserver.m150198b();
        }

        /* JADX WARN: Code duplicated, block: B:101:0x000f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x00e9 A[SYNTHETIC] */
        /* JADX INFO: renamed from: c */
        void m150200c() {
            SimpleQueue simpleQueue;
            Object objPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f174086b;
            AtomicReference atomicReference = this.f174094k;
            boolean z2 = this.f174089f;
            int iAddAndGet = 1;
            while (!this.f174092i) {
                if (this.f174091h) {
                    boolean z3 = atomicReference.get() == null;
                    if (z2) {
                        if (z3) {
                            Throwable th = this.f174090g.get();
                            if (th != null) {
                                observer.onError(th);
                                return;
                            } else {
                                observer.onComplete();
                                return;
                            }
                        }
                    } else if (this.f174090g.get() != null) {
                        observer.onError(this.f174090g.m150437b());
                        return;
                    } else if (z3) {
                        observer.onComplete();
                        return;
                    }
                }
                SwitchMapInnerObserver switchMapInnerObserver = (SwitchMapInnerObserver) atomicReference.get();
                if (switchMapInnerObserver != null && (simpleQueue = switchMapInnerObserver.f174083f) != null) {
                    if (switchMapInnerObserver.f174084g) {
                        boolean zIsEmpty = simpleQueue.isEmpty();
                        if (z2) {
                            if (zIsEmpty) {
                                AbstractC0565k.m3758a(atomicReference, switchMapInnerObserver, null);
                            }
                        } else if (this.f174090g.get() != null) {
                            observer.onError(this.f174090g.m150437b());
                            return;
                        } else if (zIsEmpty) {
                            AbstractC0565k.m3758a(atomicReference, switchMapInnerObserver, null);
                        }
                    }
                    boolean z4 = false;
                    while (!this.f174092i) {
                        if (switchMapInnerObserver == atomicReference.get()) {
                            if (!z2 && this.f174090g.get() != null) {
                                observer.onError(this.f174090g.m150437b());
                                return;
                            }
                            boolean z5 = switchMapInnerObserver.f174084g;
                            try {
                                objPoll = simpleQueue.poll();
                            } catch (Throwable th2) {
                                Exceptions.m149474b(th2);
                                this.f174090g.m150436a(th2);
                                AbstractC0565k.m3758a(atomicReference, switchMapInnerObserver, null);
                                if (z2) {
                                    switchMapInnerObserver.m150198b();
                                } else {
                                    m150199b();
                                    this.f174093j.dispose();
                                    this.f174091h = true;
                                }
                                objPoll = null;
                                z4 = true;
                            }
                            boolean z6 = objPoll == null;
                            if (z5 && z6) {
                                AbstractC0565k.m3758a(atomicReference, switchMapInnerObserver, null);
                            } else if (!z6) {
                                observer.onNext(objPoll);
                            }
                            if (z4) {
                                continue;
                            }
                        }
                        z4 = true;
                        if (z4) {
                            continue;
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174092i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174092i) {
                return;
            }
            this.f174092i = true;
            this.f174093j.dispose();
            m150199b();
        }

        /* JADX INFO: renamed from: e */
        void m150201e(SwitchMapInnerObserver switchMapInnerObserver, Throwable th) {
            if (switchMapInnerObserver.f174081c != this.f174095l || !this.f174090g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f174089f) {
                this.f174093j.dispose();
                this.f174091h = true;
            }
            switchMapInnerObserver.f174084g = true;
            m150200c();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174091h) {
                return;
            }
            this.f174091h = true;
            m150200c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174091h || !this.f174090g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f174089f) {
                m150199b();
            }
            this.f174091h = true;
            m150200c();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            SwitchMapInnerObserver switchMapInnerObserver;
            long j3 = this.f174095l + 1;
            this.f174095l = j3;
            SwitchMapInnerObserver switchMapInnerObserver2 = (SwitchMapInnerObserver) this.f174094k.get();
            if (switchMapInnerObserver2 != null) {
                switchMapInnerObserver2.m150198b();
            }
            try {
                ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f174087c.apply(obj), "The ObservableSource returned is null");
                SwitchMapInnerObserver switchMapInnerObserver3 = new SwitchMapInnerObserver(this, j3, this.f174088d);
                do {
                    switchMapInnerObserver = (SwitchMapInnerObserver) this.f174094k.get();
                    if (switchMapInnerObserver == f174085m) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f174094k, switchMapInnerObserver, switchMapInnerObserver3));
                observableSource.mo149407b(switchMapInnerObserver3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174093j.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        if (ObservableScalarXMap.m150187a(this.f173099b, observer, this.f174077c)) {
            return;
        }
        this.f173099b.mo149407b(new SwitchMapObserver(observer, this.f174077c, this.f174078d, this.f174079f));
    }
}
