package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ObservableCreate<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableOnSubscribe f173366b;

    /* JADX INFO: loaded from: classes.dex */
    static final class CreateEmitter<T> extends AtomicReference<Disposable> implements ObservableEmitter<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173367b;

        CreateEmitter(Observer observer) {
            this.f173367b = observer;
        }

        /* JADX INFO: renamed from: a */
        public void m150036a(Throwable th) {
            if (m150037b(th)) {
                return;
            }
            RxJavaPlugins.m150538s(th);
        }

        /* JADX INFO: renamed from: b */
        public boolean m150037b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (mo149435d()) {
                return false;
            }
            try {
                this.f173367b.onError(th);
                return true;
            } finally {
                dispose();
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
            return String.format("%s{%s}", CreateEmitter.class.getSimpleName(), super.toString());
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class SerializedEmitter<T> extends AtomicInteger implements ObservableEmitter<T> {

        /* JADX INFO: renamed from: b */
        final ObservableEmitter f173368b;

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.f173368b.toString();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        CreateEmitter createEmitter = new CreateEmitter(observer);
        observer.mo104236a(createEmitter);
        try {
            this.f173366b.m149427a(createEmitter);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            createEmitter.m150036a(th);
        }
    }
}
