package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableSequenceEqual<T> extends Observable<Boolean> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173980b;

    /* JADX INFO: renamed from: c */
    final ObservableSource f173981c;

    /* JADX INFO: renamed from: d */
    final BiPredicate f173982d;

    /* JADX INFO: renamed from: f */
    final int f173983f;

    /* JADX INFO: loaded from: classes9.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173984b;

        /* JADX INFO: renamed from: c */
        final BiPredicate f173985c;

        /* JADX INFO: renamed from: d */
        final ArrayCompositeDisposable f173986d = new ArrayCompositeDisposable(2);

        /* JADX INFO: renamed from: f */
        final ObservableSource f173987f;

        /* JADX INFO: renamed from: g */
        final ObservableSource f173988g;

        /* JADX INFO: renamed from: h */
        final EqualObserver[] f173989h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173990i;

        /* JADX INFO: renamed from: j */
        Object f173991j;

        /* JADX INFO: renamed from: k */
        Object f173992k;

        EqualCoordinator(Observer observer, int i3, ObservableSource observableSource, ObservableSource observableSource2, BiPredicate biPredicate) {
            this.f173984b = observer;
            this.f173987f = observableSource;
            this.f173988g = observableSource2;
            this.f173985c = biPredicate;
            this.f173989h = new EqualObserver[]{new EqualObserver(this, 0, i3), new EqualObserver(this, 1, i3)};
        }

        /* JADX INFO: renamed from: a */
        void m150188a(SpscLinkedArrayQueue spscLinkedArrayQueue, SpscLinkedArrayQueue spscLinkedArrayQueue2) {
            this.f173990i = true;
            spscLinkedArrayQueue.clear();
            spscLinkedArrayQueue2.clear();
        }

        /* JADX INFO: renamed from: b */
        void m150189b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            EqualObserver[] equalObserverArr = this.f173989h;
            EqualObserver equalObserver = equalObserverArr[0];
            SpscLinkedArrayQueue spscLinkedArrayQueue = equalObserver.f173994c;
            EqualObserver equalObserver2 = equalObserverArr[1];
            SpscLinkedArrayQueue spscLinkedArrayQueue2 = equalObserver2.f173994c;
            int iAddAndGet = 1;
            while (!this.f173990i) {
                boolean z2 = equalObserver.f173996f;
                if (z2 && (th2 = equalObserver.f173997g) != null) {
                    m150188a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                    this.f173984b.onError(th2);
                    return;
                }
                boolean z3 = equalObserver2.f173996f;
                if (z3 && (th = equalObserver2.f173997g) != null) {
                    m150188a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                    this.f173984b.onError(th);
                    return;
                }
                if (this.f173991j == null) {
                    this.f173991j = spscLinkedArrayQueue.poll();
                }
                boolean z4 = this.f173991j == null;
                if (this.f173992k == null) {
                    this.f173992k = spscLinkedArrayQueue2.poll();
                }
                Object obj = this.f173992k;
                boolean z5 = obj == null;
                if (z2 && z3 && z4 && z5) {
                    this.f173984b.onNext(Boolean.TRUE);
                    this.f173984b.onComplete();
                    return;
                }
                if (z2 && z3 && z4 != z5) {
                    m150188a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                    this.f173984b.onNext(Boolean.FALSE);
                    this.f173984b.onComplete();
                    return;
                }
                if (!z4 && !z5) {
                    try {
                        if (!this.f173985c.mo149476a(this.f173991j, obj)) {
                            m150188a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                            this.f173984b.onNext(Boolean.FALSE);
                            this.f173984b.onComplete();
                            return;
                        }
                        this.f173991j = null;
                        this.f173992k = null;
                    } catch (Throwable th3) {
                        Exceptions.m149474b(th3);
                        m150188a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                        this.f173984b.onError(th3);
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
        boolean m150190c(Disposable disposable, int i3) {
            return this.f173986d.m149486a(i3, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173990i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173990i) {
                return;
            }
            this.f173990i = true;
            this.f173986d.dispose();
            if (getAndIncrement() == 0) {
                EqualObserver[] equalObserverArr = this.f173989h;
                equalObserverArr[0].f173994c.clear();
                equalObserverArr[1].f173994c.clear();
            }
        }

        /* JADX INFO: renamed from: e */
        void m150191e() {
            EqualObserver[] equalObserverArr = this.f173989h;
            this.f173987f.mo149407b(equalObserverArr[0]);
            this.f173988g.mo149407b(equalObserverArr[1]);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class EqualObserver<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final EqualCoordinator f173993b;

        /* JADX INFO: renamed from: c */
        final SpscLinkedArrayQueue f173994c;

        /* JADX INFO: renamed from: d */
        final int f173995d;

        /* JADX INFO: renamed from: f */
        volatile boolean f173996f;

        /* JADX INFO: renamed from: g */
        Throwable f173997g;

        EqualObserver(EqualCoordinator equalCoordinator, int i3, int i4) {
            this.f173993b = equalCoordinator;
            this.f173995d = i3;
            this.f173994c = new SpscLinkedArrayQueue(i4);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            this.f173993b.m150190c(disposable, this.f173995d);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173996f = true;
            this.f173993b.m150189b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173997g = th;
            this.f173996f = true;
            this.f173993b.m150189b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173994c.offer(obj);
            this.f173993b.m150189b();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(observer, this.f173983f, this.f173980b, this.f173981c, this.f173982d);
        observer.mo104236a(equalCoordinator);
        equalCoordinator.m150191e();
    }
}
