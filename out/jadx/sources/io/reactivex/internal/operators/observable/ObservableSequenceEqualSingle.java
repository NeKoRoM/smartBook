package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173998b;

    /* JADX INFO: renamed from: c */
    final ObservableSource f173999c;

    /* JADX INFO: renamed from: d */
    final BiPredicate f174000d;

    /* JADX INFO: renamed from: f */
    final int f174001f;

    /* JADX INFO: loaded from: classes2.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174002b;

        /* JADX INFO: renamed from: c */
        final BiPredicate f174003c;

        /* JADX INFO: renamed from: d */
        final ArrayCompositeDisposable f174004d = new ArrayCompositeDisposable(2);

        /* JADX INFO: renamed from: f */
        final ObservableSource f174005f;

        /* JADX INFO: renamed from: g */
        final ObservableSource f174006g;

        /* JADX INFO: renamed from: h */
        final EqualObserver[] f174007h;

        /* JADX INFO: renamed from: i */
        volatile boolean f174008i;

        /* JADX INFO: renamed from: j */
        Object f174009j;

        /* JADX INFO: renamed from: k */
        Object f174010k;

        EqualCoordinator(SingleObserver singleObserver, int i3, ObservableSource observableSource, ObservableSource observableSource2, BiPredicate biPredicate) {
            this.f174002b = singleObserver;
            this.f174005f = observableSource;
            this.f174006g = observableSource2;
            this.f174003c = biPredicate;
            this.f174007h = new EqualObserver[]{new EqualObserver(this, 0, i3), new EqualObserver(this, 1, i3)};
        }

        /* JADX INFO: renamed from: a */
        void m150192a(SpscLinkedArrayQueue spscLinkedArrayQueue, SpscLinkedArrayQueue spscLinkedArrayQueue2) {
            this.f174008i = true;
            spscLinkedArrayQueue.clear();
            spscLinkedArrayQueue2.clear();
        }

        /* JADX INFO: renamed from: b */
        void m150193b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            EqualObserver[] equalObserverArr = this.f174007h;
            EqualObserver equalObserver = equalObserverArr[0];
            SpscLinkedArrayQueue spscLinkedArrayQueue = equalObserver.f174012c;
            EqualObserver equalObserver2 = equalObserverArr[1];
            SpscLinkedArrayQueue spscLinkedArrayQueue2 = equalObserver2.f174012c;
            int iAddAndGet = 1;
            while (!this.f174008i) {
                boolean z2 = equalObserver.f174014f;
                if (z2 && (th2 = equalObserver.f174015g) != null) {
                    m150192a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                    this.f174002b.onError(th2);
                    return;
                }
                boolean z3 = equalObserver2.f174014f;
                if (z3 && (th = equalObserver2.f174015g) != null) {
                    m150192a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                    this.f174002b.onError(th);
                    return;
                }
                if (this.f174009j == null) {
                    this.f174009j = spscLinkedArrayQueue.poll();
                }
                boolean z4 = this.f174009j == null;
                if (this.f174010k == null) {
                    this.f174010k = spscLinkedArrayQueue2.poll();
                }
                Object obj = this.f174010k;
                boolean z5 = obj == null;
                if (z2 && z3 && z4 && z5) {
                    this.f174002b.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z2 && z3 && z4 != z5) {
                    m150192a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                    this.f174002b.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z4 && !z5) {
                    try {
                        if (!this.f174003c.mo149476a(this.f174009j, obj)) {
                            m150192a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                            this.f174002b.onSuccess(Boolean.FALSE);
                            return;
                        } else {
                            this.f174009j = null;
                            this.f174010k = null;
                        }
                    } catch (Throwable th3) {
                        Exceptions.m149474b(th3);
                        m150192a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                        this.f174002b.onError(th3);
                        return;
                    }
                }
                if (z4 || z5) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            spscLinkedArrayQueue.clear();
            spscLinkedArrayQueue2.clear();
        }

        /* JADX INFO: renamed from: c */
        boolean m150194c(Disposable disposable, int i3) {
            return this.f174004d.m149486a(i3, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174008i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174008i) {
                return;
            }
            this.f174008i = true;
            this.f174004d.dispose();
            if (getAndIncrement() == 0) {
                EqualObserver[] equalObserverArr = this.f174007h;
                equalObserverArr[0].f174012c.clear();
                equalObserverArr[1].f174012c.clear();
            }
        }

        /* JADX INFO: renamed from: e */
        void m150195e() {
            EqualObserver[] equalObserverArr = this.f174007h;
            this.f174005f.mo149407b(equalObserverArr[0]);
            this.f174006g.mo149407b(equalObserverArr[1]);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class EqualObserver<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final EqualCoordinator f174011b;

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f174012c;

        /* JADX INFO: renamed from: d */
        final int f174013d;

        /* JADX INFO: renamed from: f */
        volatile boolean f174014f;

        /* JADX INFO: renamed from: g */
        Throwable f174015g;

        EqualObserver(EqualCoordinator equalCoordinator, int i3, int i4) {
            this.f174011b = equalCoordinator;
            this.f174013d = i3;
            this.f174012c = new SpscLinkedArrayQueue(i4);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f174011b.m150194c(disposable, this.f174013d);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174014f = true;
            this.f174011b.m150193b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174015g = th;
            this.f174014f = true;
            this.f174011b.m150193b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174012c.offer(obj);
            this.f174011b.m150193b();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    public void mo149441c(SingleObserver singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.f174001f, this.f173998b, this.f173999c, this.f174000d);
        singleObserver.mo149442a(equalCoordinator);
        equalCoordinator.m150195e();
    }
}
