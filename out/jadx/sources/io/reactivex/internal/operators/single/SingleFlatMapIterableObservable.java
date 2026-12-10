package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class SingleFlatMapIterableObservable<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174697b;

    /* JADX INFO: renamed from: c */
    final Function f174698c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final Observer f174699b;

        /* JADX INFO: renamed from: c */
        final Function f174700c;

        /* JADX INFO: renamed from: d */
        Disposable f174701d;

        /* JADX INFO: renamed from: f */
        volatile Iterator f174702f;

        /* JADX INFO: renamed from: g */
        volatile boolean f174703g;

        /* JADX INFO: renamed from: h */
        boolean f174704h;

        FlatMapIterableObserver(Observer observer, Function function) {
            this.f174699b = observer;
            this.f174700c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174701d, disposable)) {
                this.f174701d = disposable;
                this.f174699b.mo104236a(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f174702f = null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174703g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174703g = true;
            this.f174701d.dispose();
            this.f174701d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f174702f == null;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f174704h = true;
            return 2;
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174701d = DisposableHelper.DISPOSED;
            this.f174699b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            Observer observer = this.f174699b;
            try {
                Iterator<T> it = ((Iterable) this.f174700c.apply(obj)).iterator();
                if (!it.hasNext()) {
                    observer.onComplete();
                    return;
                }
                if (this.f174704h) {
                    this.f174702f = it;
                    observer.onNext(null);
                    observer.onComplete();
                    return;
                }
                while (!this.f174703g) {
                    try {
                        observer.onNext(it.next());
                        if (this.f174703g) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                observer.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            observer.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        observer.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                this.f174699b.onError(th3);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Iterator it = this.f174702f;
            if (it == null) {
                return null;
            }
            Object objM149532d = ObjectHelper.m149532d(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f174702f = null;
            }
            return objM149532d;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f174697b.mo149440b(new FlatMapIterableObserver(observer, this.f174698c));
    }
}
