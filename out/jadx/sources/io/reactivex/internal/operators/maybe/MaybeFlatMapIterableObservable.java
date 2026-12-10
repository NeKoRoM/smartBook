package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeFlatMapIterableObservable<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172696b;

    /* JADX INFO: renamed from: c */
    final Function f172697c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicQueueDisposable<R> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final Observer f172698b;

        /* JADX INFO: renamed from: c */
        final Function f172699c;

        /* JADX INFO: renamed from: d */
        Disposable f172700d;

        /* JADX INFO: renamed from: f */
        volatile Iterator f172701f;

        /* JADX INFO: renamed from: g */
        volatile boolean f172702g;

        /* JADX INFO: renamed from: h */
        boolean f172703h;

        FlatMapIterableObserver(Observer observer, Function function) {
            this.f172698b = observer;
            this.f172699c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172700d, disposable)) {
                this.f172700d = disposable;
                this.f172698b.mo104236a(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f172701f = null;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172702g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172702g = true;
            this.f172700d.dispose();
            this.f172700d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f172701f == null;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f172703h = true;
            return 2;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172698b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172700d = DisposableHelper.DISPOSED;
            this.f172698b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            Observer observer = this.f172698b;
            try {
                Iterator<T> it = ((Iterable) this.f172699c.apply(obj)).iterator();
                if (!it.hasNext()) {
                    observer.onComplete();
                    return;
                }
                this.f172701f = it;
                if (this.f172703h) {
                    observer.onNext(null);
                    observer.onComplete();
                    return;
                }
                while (!this.f172702g) {
                    try {
                        observer.onNext(it.next());
                        if (this.f172702g) {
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
                observer.onError(th3);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Iterator it = this.f172701f;
            if (it == null) {
                return null;
            }
            Object objM149532d = ObjectHelper.m149532d(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f172701f = null;
            }
            return objM149532d;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f172696b.mo149385b(new FlatMapIterableObserver(observer, this.f172697c));
    }
}
