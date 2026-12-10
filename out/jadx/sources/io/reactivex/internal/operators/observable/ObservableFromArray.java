package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableFromArray<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final Object[] f173563b;

    /* JADX INFO: loaded from: classes11.dex */
    static final class FromArrayDisposable<T> extends BasicQueueDisposable<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173564b;

        /* JADX INFO: renamed from: c */
        final Object[] f173565c;

        /* JADX INFO: renamed from: d */
        int f173566d;

        /* JADX INFO: renamed from: f */
        boolean f173567f;

        /* JADX INFO: renamed from: g */
        volatile boolean f173568g;

        FromArrayDisposable(Observer observer, Object[] objArr) {
            this.f173564b = observer;
            this.f173565c = objArr;
        }

        /* JADX INFO: renamed from: b */
        void m150071b() {
            Object[] objArr = this.f173565c;
            int length = objArr.length;
            for (int i3 = 0; i3 < length && !mo149435d(); i3++) {
                Object obj = objArr[i3];
                if (obj == null) {
                    this.f173564b.onError(new NullPointerException("The element at index " + i3 + " is null"));
                    return;
                }
                this.f173564b.onNext(obj);
            }
            if (mo149435d()) {
                return;
            }
            this.f173564b.onComplete();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f173566d = this.f173565c.length;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173568g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173568g = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f173566d == this.f173565c.length;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 1) == 0) {
                return 0;
            }
            this.f173567f = true;
            return 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            int i3 = this.f173566d;
            Object[] objArr = this.f173565c;
            if (i3 == objArr.length) {
                return null;
            }
            this.f173566d = i3 + 1;
            return ObjectHelper.m149532d(objArr[i3], "The array element is null");
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        FromArrayDisposable fromArrayDisposable = new FromArrayDisposable(observer, this.f173563b);
        observer.mo104236a(fromArrayDisposable);
        if (fromArrayDisposable.f173567f) {
            return;
        }
        fromArrayDisposable.m150071b();
    }
}
