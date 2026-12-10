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
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableZip<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final ObservableSource[] f174373b;

    /* JADX INFO: renamed from: c */
    final Iterable f174374c;

    /* JADX INFO: renamed from: d */
    final Function f174375d;

    /* JADX INFO: renamed from: f */
    final int f174376f;

    /* JADX INFO: renamed from: g */
    final boolean f174377g;

    /* JADX INFO: loaded from: classes8.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174378b;

        /* JADX INFO: renamed from: c */
        final Function f174379c;

        /* JADX INFO: renamed from: d */
        final ZipObserver[] f174380d;

        /* JADX INFO: renamed from: f */
        final Object[] f174381f;

        /* JADX INFO: renamed from: g */
        final boolean f174382g;

        /* JADX INFO: renamed from: h */
        volatile boolean f174383h;

        ZipCoordinator(Observer observer, Function function, int i3, boolean z2) {
            this.f174378b = observer;
            this.f174379c = function;
            this.f174380d = new ZipObserver[i3];
            this.f174381f = new Object[i3];
            this.f174382g = z2;
        }

        /* JADX INFO: renamed from: a */
        void m150244a() {
            m150247e();
            m150245b();
        }

        /* JADX INFO: renamed from: b */
        void m150245b() {
            for (ZipObserver zipObserver : this.f174380d) {
                zipObserver.m150250b();
            }
        }

        /* JADX INFO: renamed from: c */
        boolean m150246c(boolean z2, boolean z3, Observer observer, boolean z4, ZipObserver zipObserver) {
            if (this.f174383h) {
                m150244a();
                return true;
            }
            if (!z2) {
                return false;
            }
            if (z4) {
                if (!z3) {
                    return false;
                }
                Throwable th = zipObserver.f174387f;
                this.f174383h = true;
                m150244a();
                if (th != null) {
                    observer.onError(th);
                } else {
                    observer.onComplete();
                }
                return true;
            }
            Throwable th2 = zipObserver.f174387f;
            if (th2 != null) {
                this.f174383h = true;
                m150244a();
                observer.onError(th2);
                return true;
            }
            if (!z3) {
                return false;
            }
            this.f174383h = true;
            m150244a();
            observer.onComplete();
            return true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174383h;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174383h) {
                return;
            }
            this.f174383h = true;
            m150245b();
            if (getAndIncrement() == 0) {
                m150247e();
            }
        }

        /* JADX INFO: renamed from: e */
        void m150247e() {
            for (ZipObserver zipObserver : this.f174380d) {
                zipObserver.f174385c.clear();
            }
        }

        /* JADX INFO: renamed from: f */
        public void m150248f() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            ZipObserver[] zipObserverArr = this.f174380d;
            Observer observer = this.f174378b;
            Object[] objArr = this.f174381f;
            boolean z2 = this.f174382g;
            int iAddAndGet = 1;
            while (true) {
                int i3 = 0;
                int i4 = 0;
                for (ZipObserver zipObserver : zipObserverArr) {
                    if (objArr[i4] == null) {
                        boolean z3 = zipObserver.f174386d;
                        Object objPoll = zipObserver.f174385c.poll();
                        boolean z4 = objPoll == null;
                        if (m150246c(z3, z4, observer, z2, zipObserver)) {
                            return;
                        }
                        if (z4) {
                            i3++;
                        } else {
                            objArr[i4] = objPoll;
                        }
                    } else if (zipObserver.f174386d && !z2 && (th = zipObserver.f174387f) != null) {
                        this.f174383h = true;
                        m150244a();
                        observer.onError(th);
                        return;
                    }
                    i4++;
                }
                if (i3 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        observer.onNext(ObjectHelper.m149532d(this.f174379c.apply(objArr.clone()), "The zipper returned a null value"));
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        m150244a();
                        observer.onError(th2);
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public void m150249g(ObservableSource[] observableSourceArr, int i3) {
            ZipObserver[] zipObserverArr = this.f174380d;
            int length = zipObserverArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                zipObserverArr[i4] = new ZipObserver(this, i3);
            }
            lazySet(0);
            this.f174378b.mo104236a(this);
            for (int i5 = 0; i5 < length && !this.f174383h; i5++) {
                observableSourceArr[i5].mo149407b(zipObserverArr[i5]);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ZipObserver<T, R> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final ZipCoordinator f174384b;

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f174385c;

        /* JADX INFO: renamed from: d */
        volatile boolean f174386d;

        /* JADX INFO: renamed from: f */
        Throwable f174387f;

        /* JADX INFO: renamed from: g */
        final AtomicReference f174388g = new AtomicReference();

        ZipObserver(ZipCoordinator zipCoordinator, int i3) {
            this.f174384b = zipCoordinator;
            this.f174385c = new SpscLinkedArrayQueue(i3);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174388g, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m150250b() {
            DisposableHelper.m149487a(this.f174388g);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174386d = true;
            this.f174384b.m150248f();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174387f = th;
            this.f174386d = true;
            this.f174384b.m150248f();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174385c.offer(obj);
            this.f174384b.m150248f();
        }
    }

    public ObservableZip(ObservableSource[] observableSourceArr, Iterable iterable, Function function, int i3, boolean z2) {
        this.f174373b = observableSourceArr;
        this.f174374c = iterable;
        this.f174375d = function;
        this.f174376f = i3;
        this.f174377g = z2;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        int length;
        ObservableSource[] observableSourceArr = this.f174373b;
        if (observableSourceArr == null) {
            observableSourceArr = new ObservableSource[8];
            length = 0;
            for (ObservableSource observableSource : this.f174374c) {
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
        if (length == 0) {
            EmptyDisposable.m149497c(observer);
        } else {
            new ZipCoordinator(observer, this.f174375d, length, this.f174377g).m150249g(observableSourceArr, this.f174376f);
        }
    }
}
