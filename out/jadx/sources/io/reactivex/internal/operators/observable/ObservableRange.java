package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableRange extends Observable<Integer> {

    /* JADX INFO: renamed from: b */
    private final int f173820b;

    /* JADX INFO: renamed from: c */
    private final long f173821c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class RangeDisposable extends BasicIntQueueDisposable<Integer> {

        /* JADX INFO: renamed from: b */
        final Observer f173822b;

        /* JADX INFO: renamed from: c */
        final long f173823c;

        /* JADX INFO: renamed from: d */
        long f173824d;

        /* JADX INFO: renamed from: f */
        boolean f173825f;

        RangeDisposable(Observer observer, long j3, long j4) {
            this.f173822b = observer;
            this.f173824d = j3;
            this.f173823c = j4;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer poll() {
            long j3 = this.f173824d;
            if (j3 != this.f173823c) {
                this.f173824d = 1 + j3;
                return Integer.valueOf((int) j3);
            }
            lazySet(1);
            return null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f173824d = this.f173823c;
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
            return this.f173824d == this.f173823c;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 1) == 0) {
                return 0;
            }
            this.f173825f = true;
            return 1;
        }

        void run() {
            if (this.f173825f) {
                return;
            }
            Observer observer = this.f173822b;
            long j3 = this.f173823c;
            for (long j4 = this.f173824d; j4 != j3 && get() == 0; j4++) {
                observer.onNext(Integer.valueOf((int) j4));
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
        RangeDisposable rangeDisposable = new RangeDisposable(observer, this.f173820b, this.f173821c);
        observer.mo104236a(rangeDisposable);
        rangeDisposable.run();
    }
}
