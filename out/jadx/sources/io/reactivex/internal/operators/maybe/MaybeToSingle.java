package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public final class MaybeToSingle<T> extends Single<T> implements HasUpstreamMaybeSource<T> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172855b;

    /* JADX INFO: renamed from: c */
    final Object f172856c;

    /* JADX INFO: loaded from: classes4.dex */
    static final class ToSingleMaybeSubscriber<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f172857b;

        /* JADX INFO: renamed from: c */
        final Object f172858c;

        /* JADX INFO: renamed from: d */
        Disposable f172859d;

        ToSingleMaybeSubscriber(SingleObserver singleObserver, Object obj) {
            this.f172857b = singleObserver;
            this.f172858c = obj;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172859d, disposable)) {
                this.f172859d = disposable;
                this.f172857b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172859d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172859d.dispose();
            this.f172859d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172859d = DisposableHelper.DISPOSED;
            Object obj = this.f172858c;
            if (obj != null) {
                this.f172857b.onSuccess(obj);
            } else {
                this.f172857b.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172859d = DisposableHelper.DISPOSED;
            this.f172857b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172859d = DisposableHelper.DISPOSED;
            this.f172857b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f172855b.mo149385b(new ToSingleMaybeSubscriber(singleObserver, this.f172856c));
    }
}
