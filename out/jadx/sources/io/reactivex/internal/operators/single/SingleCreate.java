package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class SingleCreate<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleOnSubscribe f174588b;

    /* JADX INFO: loaded from: classes12.dex */
    static final class Emitter<T> extends AtomicReference<Disposable> implements SingleEmitter<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174589b;

        Emitter(SingleObserver singleObserver) {
            this.f174589b = singleObserver;
        }

        /* JADX INFO: renamed from: a */
        public void m150291a(Throwable th) {
            if (m150292b(th)) {
                return;
            }
            RxJavaPlugins.m150538s(th);
        }

        /* JADX INFO: renamed from: b */
        public boolean m150292b(Throwable th) {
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
                this.f174589b.onError(th);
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

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        Emitter emitter = new Emitter(singleObserver);
        singleObserver.mo149442a(emitter);
        try {
            this.f174588b.m149443a(emitter);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            emitter.m150291a(th);
        }
    }
}
