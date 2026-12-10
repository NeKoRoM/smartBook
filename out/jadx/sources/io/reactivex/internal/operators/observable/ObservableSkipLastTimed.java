package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class ObservableSkipLastTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f174036c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174037d;

    /* JADX INFO: renamed from: f */
    final Scheduler f174038f;

    /* JADX INFO: renamed from: g */
    final int f174039g;

    /* JADX INFO: renamed from: h */
    final boolean f174040h;

    /* JADX INFO: loaded from: classes8.dex */
    static final class SkipLastTimedObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174041b;

        /* JADX INFO: renamed from: c */
        final long f174042c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f174043d;

        /* JADX INFO: renamed from: f */
        final Scheduler f174044f;

        /* JADX INFO: renamed from: g */
        final SpscLinkedArrayQueue f174045g;

        /* JADX INFO: renamed from: h */
        final boolean f174046h;

        /* JADX INFO: renamed from: i */
        Disposable f174047i;

        /* JADX INFO: renamed from: j */
        volatile boolean f174048j;

        /* JADX INFO: renamed from: k */
        volatile boolean f174049k;

        /* JADX INFO: renamed from: l */
        Throwable f174050l;

        SkipLastTimedObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3, boolean z2) {
            this.f174041b = observer;
            this.f174042c = j3;
            this.f174043d = timeUnit;
            this.f174044f = scheduler;
            this.f174045g = new SpscLinkedArrayQueue(i3);
            this.f174046h = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174047i, disposable)) {
                this.f174047i = disposable;
                this.f174041b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150196b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f174041b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f174045g;
            boolean z2 = this.f174046h;
            TimeUnit timeUnit = this.f174043d;
            Scheduler scheduler = this.f174044f;
            long j3 = this.f174042c;
            int iAddAndGet = 1;
            while (!this.f174048j) {
                boolean z3 = this.f174049k;
                Long l2 = (Long) spscLinkedArrayQueue.peek();
                boolean z4 = l2 == null;
                long jMo149431e = scheduler.mo149431e(timeUnit);
                if (!z4 && l2.longValue() > jMo149431e - j3) {
                    z4 = true;
                }
                if (z3) {
                    if (!z2) {
                        Throwable th = this.f174050l;
                        if (th != null) {
                            this.f174045g.clear();
                            observer.onError(th);
                            return;
                        } else if (z4) {
                            observer.onComplete();
                            return;
                        }
                    } else if (z4) {
                        Throwable th2 = this.f174050l;
                        if (th2 != null) {
                            observer.onError(th2);
                            return;
                        } else {
                            observer.onComplete();
                            return;
                        }
                    }
                }
                if (z4) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    spscLinkedArrayQueue.poll();
                    observer.onNext(spscLinkedArrayQueue.poll());
                }
            }
            this.f174045g.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174048j;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174048j) {
                return;
            }
            this.f174048j = true;
            this.f174047i.dispose();
            if (getAndIncrement() == 0) {
                this.f174045g.clear();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174049k = true;
            m150196b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174050l = th;
            this.f174049k = true;
            m150196b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174045g.m150343p(Long.valueOf(this.f174044f.mo149431e(this.f174043d)), obj);
            m150196b();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new SkipLastTimedObserver(observer, this.f174036c, this.f174037d, this.f174038f, this.f174039g, this.f174040h));
    }
}
