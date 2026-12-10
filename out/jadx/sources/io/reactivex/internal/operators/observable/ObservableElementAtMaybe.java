package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableElementAtMaybe<T> extends Maybe<T> implements FuseToObservable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173467b;

    /* JADX INFO: renamed from: c */
    final long f173468c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class ElementAtObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f173469b;

        /* JADX INFO: renamed from: c */
        final long f173470c;

        /* JADX INFO: renamed from: d */
        Disposable f173471d;

        /* JADX INFO: renamed from: f */
        long f173472f;

        /* JADX INFO: renamed from: g */
        boolean f173473g;

        ElementAtObserver(MaybeObserver maybeObserver, long j3) {
            this.f173469b = maybeObserver;
            this.f173470c = j3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173471d, disposable)) {
                this.f173471d = disposable;
                this.f173469b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173471d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173471d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173473g) {
                return;
            }
            this.f173473g = true;
            this.f173469b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173473g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173473g = true;
                this.f173469b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173473g) {
                return;
            }
            long j3 = this.f173472f;
            if (j3 != this.f173470c) {
                this.f173472f = j3 + 1;
                return;
            }
            this.f173473g = true;
            this.f173471d.dispose();
            this.f173469b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    public void mo149386c(MaybeObserver maybeObserver) {
        this.f173467b.mo149407b(new ElementAtObserver(maybeObserver, this.f173468c));
    }
}
