package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class CompletableCreate extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableOnSubscribe f170860b;

    /* JADX INFO: loaded from: classes10.dex */
    static final class Emitter extends AtomicReference<Disposable> implements CompletableEmitter, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170861b;

        Emitter(CompletableObserver completableObserver) {
            this.f170861b = completableObserver;
        }

        /* JADX INFO: renamed from: a */
        public void m149569a(Throwable th) {
            if (m149570b(th)) {
                return;
            }
            RxJavaPlugins.m150538s(th);
        }

        /* JADX INFO: renamed from: b */
        public boolean m149570b(Throwable th) {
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
                this.f170861b.onError(th);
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

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        Emitter emitter = new Emitter(completableObserver);
        completableObserver.mo149358a(emitter);
        try {
            this.f170860b.m149359a(emitter);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            emitter.m149569a(th);
        }
    }
}
