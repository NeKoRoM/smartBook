package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class ObservableTakeLastTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f174109c;

    /* JADX INFO: renamed from: d */
    final long f174110d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f174111f;

    /* JADX INFO: renamed from: g */
    final Scheduler f174112g;

    /* JADX INFO: renamed from: h */
    final int f174113h;

    /* JADX INFO: renamed from: i */
    final boolean f174114i;

    /* JADX INFO: loaded from: classes8.dex */
    static final class TakeLastTimedObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174115b;

        /* JADX INFO: renamed from: c */
        final long f174116c;

        /* JADX INFO: renamed from: d */
        final long f174117d;

        /* JADX INFO: renamed from: f */
        final TimeUnit f174118f;

        /* JADX INFO: renamed from: g */
        final Scheduler f174119g;

        /* JADX INFO: renamed from: h */
        final SpscLinkedArrayQueue f174120h;

        /* JADX INFO: renamed from: i */
        final boolean f174121i;

        /* JADX INFO: renamed from: j */
        Disposable f174122j;

        /* JADX INFO: renamed from: k */
        volatile boolean f174123k;

        /* JADX INFO: renamed from: l */
        Throwable f174124l;

        TakeLastTimedObserver(Observer observer, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler, int i3, boolean z2) {
            this.f174115b = observer;
            this.f174116c = j3;
            this.f174117d = j4;
            this.f174118f = timeUnit;
            this.f174119g = scheduler;
            this.f174120h = new SpscLinkedArrayQueue(i3);
            this.f174121i = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174122j, disposable)) {
                this.f174122j = disposable;
                this.f174115b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150203b() {
            Throwable th;
            if (compareAndSet(false, true)) {
                Observer observer = this.f174115b;
                SpscLinkedArrayQueue spscLinkedArrayQueue = this.f174120h;
                boolean z2 = this.f174121i;
                long jMo149431e = this.f174119g.mo149431e(this.f174118f) - this.f174117d;
                while (!this.f174123k) {
                    if (!z2 && (th = this.f174124l) != null) {
                        spscLinkedArrayQueue.clear();
                        observer.onError(th);
                        return;
                    }
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.f174124l;
                        if (th2 != null) {
                            observer.onError(th2);
                            return;
                        } else {
                            observer.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = spscLinkedArrayQueue.poll();
                    if (((Long) objPoll).longValue() >= jMo149431e) {
                        observer.onNext(objPoll2);
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174123k;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174123k) {
                return;
            }
            this.f174123k = true;
            this.f174122j.dispose();
            if (compareAndSet(false, true)) {
                this.f174120h.clear();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            m150203b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174124l = th;
            m150203b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f174120h;
            long jMo149431e = this.f174119g.mo149431e(this.f174118f);
            long j3 = this.f174117d;
            long j4 = this.f174116c;
            boolean z2 = j4 == Long.MAX_VALUE;
            spscLinkedArrayQueue.m150343p(Long.valueOf(jMo149431e), obj);
            while (!spscLinkedArrayQueue.isEmpty()) {
                if (((Long) spscLinkedArrayQueue.peek()).longValue() > jMo149431e - j3 && (z2 || (spscLinkedArrayQueue.m150344r() >> 1) <= j4)) {
                    return;
                }
                spscLinkedArrayQueue.poll();
                spscLinkedArrayQueue.poll();
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new TakeLastTimedObserver(observer, this.f174109c, this.f174110d, this.f174111f, this.f174112g, this.f174113h, this.f174114i));
    }
}
