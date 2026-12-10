package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeCreate<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final MaybeOnSubscribe f172607b;

    /* JADX INFO: loaded from: classes10.dex */
    static final class Emitter<T> extends AtomicReference<Disposable> implements MaybeEmitter<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172608b;

        Emitter(MaybeObserver maybeObserver) {
            this.f172608b = maybeObserver;
        }

        /* JADX INFO: renamed from: a */
        public void m149898a(Throwable th) {
            if (m149899b(th)) {
                return;
            }
            RxJavaPlugins.m150538s(th);
        }

        /* JADX INFO: renamed from: b */
        public boolean m149899b(Throwable th) {
            Disposable andSet;
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
                return false;
            }
            try {
                this.f172608b.onError(th);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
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

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", Emitter.class.getSimpleName(), super.toString());
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        Emitter emitter = new Emitter(maybeObserver);
        maybeObserver.mo149387a(emitter);
        try {
            this.f172607b.m149388a(emitter);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            emitter.m149898a(th);
        }
    }
}
