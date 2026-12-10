package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableRangeLong extends Observable<Long> {

    /* JADX INFO: renamed from: b */
    private final long f173826b;

    /* JADX INFO: renamed from: c */
    private final long f173827c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class RangeDisposable extends BasicIntQueueDisposable<Long> {

        /* JADX INFO: renamed from: b */
        final Observer f173828b;

        /* JADX INFO: renamed from: c */
        final long f173829c;

        /* JADX INFO: renamed from: d */
        long f173830d;

        /* JADX INFO: renamed from: f */
        boolean f173831f;

        RangeDisposable(Observer observer, long j3, long j4) {
            this.f173828b = observer;
            this.f173830d = j3;
            this.f173829c = j4;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long poll() {
            long j3 = this.f173830d;
            if (j3 != this.f173829c) {
                this.f173830d = 1 + j3;
                return Long.valueOf(j3);
            }
            lazySet(1);
            return null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f173830d = this.f173829c;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() != 0;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            set(1);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f173830d == this.f173829c;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 1) == 0) {
                return 0;
            }
            this.f173831f = true;
            return 1;
        }

        void run() {
            if (this.f173831f) {
                return;
            }
            Observer observer = this.f173828b;
            long j3 = this.f173829c;
            for (long j4 = this.f173830d; j4 != j3 && get() == 0; j4++) {
                observer.onNext(Long.valueOf(j4));
            }
            if (get() == 0) {
                lazySet(1);
                observer.onComplete();
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        long j3 = this.f173826b;
        RangeDisposable rangeDisposable = new RangeDisposable(observer, j3, j3 + this.f173827c);
        observer.mo104236a(rangeDisposable);
        rangeDisposable.run();
    }
}
