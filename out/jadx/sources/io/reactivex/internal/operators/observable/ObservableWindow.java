package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableWindow<T> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* JADX INFO: renamed from: c */
    final long f174238c;

    /* JADX INFO: renamed from: d */
    final long f174239d;

    /* JADX INFO: renamed from: f */
    final int f174240f;

    /* JADX INFO: loaded from: classes8.dex */
    static final class WindowExactObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f174241b;

        /* JADX INFO: renamed from: c */
        final long f174242c;

        /* JADX INFO: renamed from: d */
        final int f174243d;

        /* JADX INFO: renamed from: f */
        long f174244f;

        /* JADX INFO: renamed from: g */
        Disposable f174245g;

        /* JADX INFO: renamed from: h */
        UnicastSubject f174246h;

        /* JADX INFO: renamed from: i */
        volatile boolean f174247i;

        WindowExactObserver(Observer observer, long j3, int i3) {
            this.f174241b = observer;
            this.f174242c = j3;
            this.f174243d = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174245g, disposable)) {
                this.f174245g = disposable;
                this.f174241b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174247i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174247i = true;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            UnicastSubject unicastSubject = this.f174246h;
            if (unicastSubject != null) {
                this.f174246h = null;
                unicastSubject.onComplete();
            }
            this.f174241b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            UnicastSubject unicastSubject = this.f174246h;
            if (unicastSubject != null) {
                this.f174246h = null;
                unicastSubject.onError(th);
            }
            this.f174241b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            UnicastSubject unicastSubjectM150633I = this.f174246h;
            if (unicastSubjectM150633I == null && !this.f174247i) {
                unicastSubjectM150633I = UnicastSubject.m150633I(this.f174243d, this);
                this.f174246h = unicastSubjectM150633I;
                this.f174241b.onNext(unicastSubjectM150633I);
            }
            if (unicastSubjectM150633I != null) {
                unicastSubjectM150633I.onNext(obj);
                long j3 = this.f174244f + 1;
                this.f174244f = j3;
                if (j3 >= this.f174242c) {
                    this.f174244f = 0L;
                    this.f174246h = null;
                    unicastSubjectM150633I.onComplete();
                    if (this.f174247i) {
                        this.f174245g.dispose();
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f174247i) {
                this.f174245g.dispose();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class WindowSkipObserver<T> extends AtomicBoolean implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f174248b;

        /* JADX INFO: renamed from: c */
        final long f174249c;

        /* JADX INFO: renamed from: d */
        final long f174250d;

        /* JADX INFO: renamed from: f */
        final int f174251f;

        /* JADX INFO: renamed from: h */
        long f174253h;

        /* JADX INFO: renamed from: i */
        volatile boolean f174254i;

        /* JADX INFO: renamed from: j */
        long f174255j;

        /* JADX INFO: renamed from: k */
        Disposable f174256k;

        /* JADX INFO: renamed from: l */
        final AtomicInteger f174257l = new AtomicInteger();

        /* JADX INFO: renamed from: g */
        final ArrayDeque f174252g = new ArrayDeque();

        WindowSkipObserver(Observer observer, long j3, long j4, int i3) {
            this.f174248b = observer;
            this.f174249c = j3;
            this.f174250d = j4;
            this.f174251f = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174256k, disposable)) {
                this.f174256k = disposable;
                this.f174248b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174254i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174254i = true;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            ArrayDeque arrayDeque = this.f174252g;
            while (!arrayDeque.isEmpty()) {
                ((UnicastSubject) arrayDeque.poll()).onComplete();
            }
            this.f174248b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            ArrayDeque arrayDeque = this.f174252g;
            while (!arrayDeque.isEmpty()) {
                ((UnicastSubject) arrayDeque.poll()).onError(th);
            }
            this.f174248b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            ArrayDeque arrayDeque = this.f174252g;
            long j3 = this.f174253h;
            long j4 = this.f174250d;
            if (j3 % j4 == 0 && !this.f174254i) {
                this.f174257l.getAndIncrement();
                UnicastSubject unicastSubjectM150633I = UnicastSubject.m150633I(this.f174251f, this);
                arrayDeque.offer(unicastSubjectM150633I);
                this.f174248b.onNext(unicastSubjectM150633I);
            }
            long j5 = this.f174255j + 1;
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((UnicastSubject) it.next()).onNext(obj);
            }
            if (j5 >= this.f174249c) {
                ((UnicastSubject) arrayDeque.poll()).onComplete();
                if (arrayDeque.isEmpty() && this.f174254i) {
                    this.f174256k.dispose();
                    return;
                }
                this.f174255j = j5 - j4;
            } else {
                this.f174255j = j5;
            }
            this.f174253h = j3 + 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f174257l.decrementAndGet() == 0 && this.f174254i) {
                this.f174256k.dispose();
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        if (this.f174238c == this.f174239d) {
            this.f173099b.mo149407b(new WindowExactObserver(observer, this.f174238c, this.f174240f));
        } else {
            this.f173099b.mo149407b(new WindowSkipObserver(observer, this.f174238c, this.f174239d, this.f174240f));
        }
    }
}
