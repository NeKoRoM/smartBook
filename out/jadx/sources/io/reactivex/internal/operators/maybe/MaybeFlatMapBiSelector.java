package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeFlatMapBiSelector<T, U, R> extends AbstractMaybeWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f172676c;

    /* JADX INFO: renamed from: d */
    final BiFunction f172677d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class FlatMapBiMainObserver<T, U, R> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Function f172678b;

        /* JADX INFO: renamed from: c */
        final InnerObserver f172679c;

        /* JADX INFO: loaded from: classes9.dex */
        static final class InnerObserver<T, U, R> extends AtomicReference<Disposable> implements MaybeObserver<U> {

            /* JADX INFO: renamed from: b */
            final MaybeObserver f172680b;

            /* JADX INFO: renamed from: c */
            final BiFunction f172681c;

            /* JADX INFO: renamed from: d */
            Object f172682d;

            InnerObserver(MaybeObserver maybeObserver, BiFunction biFunction) {
                this.f172680b = maybeObserver;
                this.f172681c = biFunction;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f172680b.onComplete();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f172680b.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                Object obj2 = this.f172682d;
                this.f172682d = null;
                try {
                    this.f172680b.onSuccess(ObjectHelper.m149532d(this.f172681c.apply(obj2, obj), "The resultSelector returned a null value"));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f172680b.onError(th);
                }
            }
        }

        FlatMapBiMainObserver(MaybeObserver maybeObserver, Function function, BiFunction biFunction) {
            this.f172679c = new InnerObserver(maybeObserver, biFunction);
            this.f172678b = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149492i(this.f172679c, disposable)) {
                this.f172679c.f172680b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(this.f172679c.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f172679c);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172679c.f172680b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172679c.f172680b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f172678b.apply(obj), "The mapper returned a null MaybeSource");
                if (DisposableHelper.m149489c(this.f172679c, null)) {
                    InnerObserver innerObserver = this.f172679c;
                    innerObserver.f172682d = obj;
                    maybeSource.mo149385b(innerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172679c.f172680b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new FlatMapBiMainObserver(maybeObserver, this.f172676c, this.f172677d));
    }
}
