package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeFlatten<T, R> extends AbstractMaybeWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f172725c;

    /* JADX INFO: loaded from: classes7.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172726b;

        /* JADX INFO: renamed from: c */
        final Function f172727c;

        /* JADX INFO: renamed from: d */
        Disposable f172728d;

        /* JADX INFO: loaded from: classes10.dex */
        final class InnerObserver implements MaybeObserver<R> {
            InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(FlatMapMaybeObserver.this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapMaybeObserver.this.f172726b.onComplete();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.f172726b.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                FlatMapMaybeObserver.this.f172726b.onSuccess(obj);
            }
        }

        FlatMapMaybeObserver(MaybeObserver maybeObserver, Function function) {
            this.f172726b = maybeObserver;
            this.f172727c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172728d, disposable)) {
                this.f172728d = disposable;
                this.f172726b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
            this.f172728d.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172726b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172726b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f172727c.apply(obj), "The mapper returned a null MaybeSource");
                if (mo149435d()) {
                    return;
                }
                maybeSource.mo149385b(new InnerObserver());
            } catch (Exception e3) {
                Exceptions.m149474b(e3);
                this.f172726b.onError(e3);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new FlatMapMaybeObserver(maybeObserver, this.f172725c));
    }
}
