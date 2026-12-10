package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeDoFinally<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Action f172643c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class DoFinallyObserver<T> extends AtomicInteger implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172644b;

        /* JADX INFO: renamed from: c */
        final Action f172645c;

        /* JADX INFO: renamed from: d */
        Disposable f172646d;

        DoFinallyObserver(MaybeObserver maybeObserver, Action action) {
            this.f172644b = maybeObserver;
            this.f172645c = action;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172646d, disposable)) {
                this.f172646d = disposable;
                this.f172644b.mo149387a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149903b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f172645c.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172646d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172646d.dispose();
            m149903b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172644b.onComplete();
            m149903b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172644b.onError(th);
            m149903b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172644b.onSuccess(obj);
            m149903b();
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new DoFinallyObserver(maybeObserver, this.f172643c));
    }
}
