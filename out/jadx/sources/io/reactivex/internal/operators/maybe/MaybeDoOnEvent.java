package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeDoOnEvent<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final BiConsumer f172647c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class DoOnEventMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172648b;

        /* JADX INFO: renamed from: c */
        final BiConsumer f172649c;

        /* JADX INFO: renamed from: d */
        Disposable f172650d;

        DoOnEventMaybeObserver(MaybeObserver maybeObserver, BiConsumer biConsumer) {
            this.f172648b = maybeObserver;
            this.f172649c = biConsumer;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172650d, disposable)) {
                this.f172650d = disposable;
                this.f172648b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172650d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172650d.dispose();
            this.f172650d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172650d = DisposableHelper.DISPOSED;
            try {
                this.f172649c.accept(null, null);
                this.f172648b.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172648b.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172650d = DisposableHelper.DISPOSED;
            try {
                this.f172649c.accept(null, th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f172648b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172650d = DisposableHelper.DISPOSED;
            try {
                this.f172649c.accept(obj, null);
                this.f172648b.onSuccess(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172648b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new DoOnEventMaybeObserver(maybeObserver, this.f172647c));
    }
}
