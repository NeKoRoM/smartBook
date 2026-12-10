package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

/* JADX INFO: loaded from: classes3.dex */
public final class MaybeContains<T> extends Single<Boolean> implements HasUpstreamMaybeSource<T> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172599b;

    /* JADX INFO: renamed from: c */
    final Object f172600c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class ContainsMaybeObserver implements MaybeObserver<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f172601b;

        /* JADX INFO: renamed from: c */
        final Object f172602c;

        /* JADX INFO: renamed from: d */
        Disposable f172603d;

        ContainsMaybeObserver(SingleObserver singleObserver, Object obj) {
            this.f172601b = singleObserver;
            this.f172602c = obj;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172603d, disposable)) {
                this.f172603d = disposable;
                this.f172601b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172603d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172603d.dispose();
            this.f172603d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172603d = DisposableHelper.DISPOSED;
            this.f172601b.onSuccess(Boolean.FALSE);
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172603d = DisposableHelper.DISPOSED;
            this.f172601b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172603d = DisposableHelper.DISPOSED;
            this.f172601b.onSuccess(Boolean.valueOf(ObjectHelper.m149531c(obj, this.f172602c)));
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f172599b.mo149385b(new ContainsMaybeObserver(singleObserver, this.f172600c));
    }
}
