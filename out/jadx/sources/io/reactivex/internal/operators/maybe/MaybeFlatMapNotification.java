package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeFlatMapNotification<T, R> extends AbstractMaybeWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f172704c;

    /* JADX INFO: renamed from: d */
    final Function f172705d;

    /* JADX INFO: renamed from: f */
    final Callable f172706f;

    /* JADX INFO: loaded from: classes.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172707b;

        /* JADX INFO: renamed from: c */
        final Function f172708c;

        /* JADX INFO: renamed from: d */
        final Function f172709d;

        /* JADX INFO: renamed from: f */
        final Callable f172710f;

        /* JADX INFO: renamed from: g */
        Disposable f172711g;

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
                FlatMapMaybeObserver.this.f172707b.onComplete();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.f172707b.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                FlatMapMaybeObserver.this.f172707b.onSuccess(obj);
            }
        }

        FlatMapMaybeObserver(MaybeObserver maybeObserver, Function function, Function function2, Callable callable) {
            this.f172707b = maybeObserver;
            this.f172708c = function;
            this.f172709d = function2;
            this.f172710f = callable;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172711g, disposable)) {
                this.f172711g = disposable;
                this.f172707b.mo149387a(this);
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
            this.f172711g.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            try {
                ((MaybeSource) ObjectHelper.m149532d(this.f172710f.call(), "The onCompleteSupplier returned a null MaybeSource")).mo149385b(new InnerObserver());
            } catch (Exception e3) {
                Exceptions.m149474b(e3);
                this.f172707b.onError(e3);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            try {
                ((MaybeSource) ObjectHelper.m149532d(this.f172709d.apply(th), "The onErrorMapper returned a null MaybeSource")).mo149385b(new InnerObserver());
            } catch (Exception e3) {
                Exceptions.m149474b(e3);
                this.f172707b.onError(new CompositeException(th, e3));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                ((MaybeSource) ObjectHelper.m149532d(this.f172708c.apply(obj), "The onSuccessMapper returned a null MaybeSource")).mo149385b(new InnerObserver());
            } catch (Exception e3) {
                Exceptions.m149474b(e3);
                this.f172707b.onError(e3);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new FlatMapMaybeObserver(maybeObserver, this.f172704c, this.f172705d, this.f172706f));
    }
}
