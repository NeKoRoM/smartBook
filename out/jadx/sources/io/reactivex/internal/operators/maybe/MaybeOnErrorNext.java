package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeOnErrorNext<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f172785c;

    /* JADX INFO: renamed from: d */
    final boolean f172786d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class OnErrorNextMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172787b;

        /* JADX INFO: renamed from: c */
        final Function f172788c;

        /* JADX INFO: renamed from: d */
        final boolean f172789d;

        /* JADX INFO: loaded from: classes14.dex */
        static final class NextMaybeObserver<T> implements MaybeObserver<T> {

            /* JADX INFO: renamed from: b */
            final MaybeObserver f172790b;

            /* JADX INFO: renamed from: c */
            final AtomicReference f172791c;

            NextMaybeObserver(MaybeObserver maybeObserver, AtomicReference atomicReference) {
                this.f172790b = maybeObserver;
                this.f172791c = atomicReference;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this.f172791c, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f172790b.onComplete();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f172790b.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f172790b.onSuccess(obj);
            }
        }

        OnErrorNextMaybeObserver(MaybeObserver maybeObserver, Function function, boolean z2) {
            this.f172787b = maybeObserver;
            this.f172788c = function;
            this.f172789d = z2;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f172787b.mo149387a(this);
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
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172787b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            if (!this.f172789d && !(th instanceof Exception)) {
                this.f172787b.onError(th);
                return;
            }
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f172788c.apply(th), "The resumeFunction returned a null MaybeSource");
                DisposableHelper.m149489c(this, null);
                maybeSource.mo149385b(new NextMaybeObserver(this.f172787b, this));
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f172787b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172787b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new OnErrorNextMaybeObserver(maybeObserver, this.f172785c, this.f172786d));
    }
}
