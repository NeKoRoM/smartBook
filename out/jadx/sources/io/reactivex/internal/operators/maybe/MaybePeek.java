package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybePeek<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Consumer f172796c;

    /* JADX INFO: renamed from: d */
    final Consumer f172797d;

    /* JADX INFO: renamed from: f */
    final Consumer f172798f;

    /* JADX INFO: renamed from: g */
    final Action f172799g;

    /* JADX INFO: renamed from: h */
    final Action f172800h;

    /* JADX INFO: renamed from: i */
    final Action f172801i;

    /* JADX INFO: loaded from: classes2.dex */
    static final class MaybePeekObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172802b;

        /* JADX INFO: renamed from: c */
        final MaybePeek f172803c;

        /* JADX INFO: renamed from: d */
        Disposable f172804d;

        MaybePeekObserver(MaybeObserver maybeObserver, MaybePeek maybePeek) {
            this.f172802b = maybeObserver;
            this.f172803c = maybePeek;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172804d, disposable)) {
                try {
                    this.f172803c.f172796c.accept(disposable);
                    this.f172804d = disposable;
                    this.f172802b.mo149387a(this);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    disposable.dispose();
                    this.f172804d = DisposableHelper.DISPOSED;
                    EmptyDisposable.m149499i(th, this.f172802b);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m149917b() {
            try {
                this.f172803c.f172800h.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
        }

        /* JADX INFO: renamed from: c */
        void m149918c(Throwable th) {
            try {
                this.f172803c.f172798f.accept(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f172804d = DisposableHelper.DISPOSED;
            this.f172802b.onError(th);
            m149917b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172804d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            try {
                this.f172803c.f172801i.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
            this.f172804d.dispose();
            this.f172804d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            Disposable disposable = this.f172804d;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper) {
                return;
            }
            try {
                this.f172803c.f172799g.run();
                this.f172804d = disposableHelper;
                this.f172802b.onComplete();
                m149917b();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                m149918c(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            if (this.f172804d == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m150538s(th);
            } else {
                m149918c(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            Disposable disposable = this.f172804d;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper) {
                return;
            }
            try {
                this.f172803c.f172797d.accept(obj);
                this.f172804d = disposableHelper;
                this.f172802b.onSuccess(obj);
                m149917b();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                m149918c(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new MaybePeekObserver(maybeObserver, this));
    }
}
