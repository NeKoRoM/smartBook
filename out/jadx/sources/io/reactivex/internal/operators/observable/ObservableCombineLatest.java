package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableCombineLatest<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final ObservableSource[] f173282b;

    /* JADX INFO: renamed from: c */
    final Iterable f173283c;

    /* JADX INFO: renamed from: d */
    final Function f173284d;

    /* JADX INFO: renamed from: f */
    final int f173285f;

    /* JADX INFO: renamed from: g */
    final boolean f173286g;

    /* JADX INFO: loaded from: classes.dex */
    static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final LatestCoordinator f173287b;

        /* JADX INFO: renamed from: c */
        final int f173288c;

        CombinerObserver(LatestCoordinator latestCoordinator, int i3) {
            this.f173287b = latestCoordinator;
            this.f173288c = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m150021b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173287b.m150025e(this.f173288c);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173287b.m150026f(this.f173288c, th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173287b.m150027g(this.f173288c, obj);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173289b;

        /* JADX INFO: renamed from: c */
        final Function f173290c;

        /* JADX INFO: renamed from: d */
        final CombinerObserver[] f173291d;

        /* JADX INFO: renamed from: f */
        Object[] f173292f;

        /* JADX INFO: renamed from: g */
        final SpscLinkedArrayQueue f173293g;

        /* JADX INFO: renamed from: h */
        final boolean f173294h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173295i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173296j;

        /* JADX INFO: renamed from: k */
        final AtomicThrowable f173297k = new AtomicThrowable();

        /* JADX INFO: renamed from: l */
        int f173298l;

        /* JADX INFO: renamed from: m */
        int f173299m;

        LatestCoordinator(Observer observer, Function function, int i3, int i4, boolean z2) {
            this.f173289b = observer;
            this.f173290c = function;
            this.f173294h = z2;
            this.f173292f = new Object[i3];
            CombinerObserver[] combinerObserverArr = new CombinerObserver[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                combinerObserverArr[i5] = new CombinerObserver(this, i5);
            }
            this.f173291d = combinerObserverArr;
            this.f173293g = new SpscLinkedArrayQueue(i4);
        }

        /* JADX INFO: renamed from: a */
        void m150022a() {
            for (CombinerObserver combinerObserver : this.f173291d) {
                combinerObserver.m150021b();
            }
        }

        /* JADX INFO: renamed from: b */
        void m150023b(SpscLinkedArrayQueue spscLinkedArrayQueue) {
            synchronized (this) {
                this.f173292f = null;
            }
            spscLinkedArrayQueue.clear();
        }

        /* JADX INFO: renamed from: c */
        void m150024c() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f173293g;
            Observer observer = this.f173289b;
            boolean z2 = this.f173294h;
            int iAddAndGet = 1;
            while (!this.f173295i) {
                if (!z2 && this.f173297k.get() != null) {
                    m150022a();
                    m150023b(spscLinkedArrayQueue);
                    observer.onError(this.f173297k.m150437b());
                    return;
                }
                boolean z3 = this.f173296j;
                Object[] objArr = (Object[]) spscLinkedArrayQueue.poll();
                boolean z4 = objArr == null;
                if (z3 && z4) {
                    m150023b(spscLinkedArrayQueue);
                    Throwable thM150437b = this.f173297k.m150437b();
                    if (thM150437b == null) {
                        observer.onComplete();
                        return;
                    } else {
                        observer.onError(thM150437b);
                        return;
                    }
                }
                if (z4) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        observer.onNext(ObjectHelper.m149532d(this.f173290c.apply(objArr), "The combiner returned a null value"));
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f173297k.m150436a(th);
                        m150022a();
                        m150023b(spscLinkedArrayQueue);
                        observer.onError(this.f173297k.m150437b());
                        return;
                    }
                }
            }
            m150023b(spscLinkedArrayQueue);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173295i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173295i) {
                return;
            }
            this.f173295i = true;
            m150022a();
            if (getAndIncrement() == 0) {
                m150023b(this.f173293g);
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        /* JADX INFO: renamed from: e */
        void m150025e(int i3) {
            synchronized (this) {
                try {
                    Object[] objArr = this.f173292f;
                    if (objArr == null) {
                        return;
                    }
                    boolean z2 = objArr[i3] == null;
                    if (z2) {
                        this.f173296j = true;
                    } else {
                        int i4 = this.f173299m + 1;
                        this.f173299m = i4;
                        if (i4 == objArr.length) {
                            this.f173296j = true;
                        }
                    }
                    if (z2) {
                        m150022a();
                    }
                    m150024c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:30:0x000e }] */
        /* JADX INFO: renamed from: f */
        void m150026f(int i3, Throwable th) {
            if (!this.f173297k.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            boolean z2 = true;
            if (this.f173294h) {
                synchronized (this) {
                    try {
                        Object[] objArr = this.f173292f;
                        if (objArr == null) {
                            return;
                        }
                        boolean z3 = objArr[i3] == null;
                        if (z3) {
                            this.f173296j = true;
                        } else {
                            int i4 = this.f173299m + 1;
                            this.f173299m = i4;
                            if (i4 == objArr.length) {
                                this.f173296j = true;
                            }
                        }
                        z2 = z3;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z2) {
                m150022a();
            }
            m150024c();
        }

        /* JADX INFO: renamed from: g */
        void m150027g(int i3, Object obj) {
            boolean z2;
            synchronized (this) {
                try {
                    Object[] objArr = this.f173292f;
                    if (objArr == null) {
                        return;
                    }
                    Object obj2 = objArr[i3];
                    int i4 = this.f173298l;
                    if (obj2 == null) {
                        i4++;
                        this.f173298l = i4;
                    }
                    objArr[i3] = obj;
                    if (i4 == objArr.length) {
                        this.f173293g.offer(objArr.clone());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        m150024c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public void m150028i(ObservableSource[] observableSourceArr) {
            CombinerObserver[] combinerObserverArr = this.f173291d;
            int length = combinerObserverArr.length;
            this.f173289b.mo104236a(this);
            for (int i3 = 0; i3 < length && !this.f173296j && !this.f173295i; i3++) {
                observableSourceArr[i3].mo149407b(combinerObserverArr[i3]);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        int length;
        ObservableSource[] observableSourceArr = this.f173282b;
        if (observableSourceArr == null) {
            observableSourceArr = new ObservableSource[8];
            length = 0;
            for (ObservableSource observableSource : this.f173283c) {
                if (length == observableSourceArr.length) {
                    ObservableSource[] observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                    System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, length);
                    observableSourceArr = observableSourceArr2;
                }
                observableSourceArr[length] = observableSource;
                length++;
            }
        } else {
            length = observableSourceArr.length;
        }
        int i3 = length;
        if (i3 == 0) {
            EmptyDisposable.m149497c(observer);
        } else {
            new LatestCoordinator(observer, this.f173284d, i3, this.f173285f, this.f173286g).m150028i(observableSourceArr);
        }
    }
}
