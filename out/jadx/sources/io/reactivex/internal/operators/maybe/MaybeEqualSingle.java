package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeEqualSingle<T> extends Single<Boolean> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172656b;

    /* JADX INFO: renamed from: c */
    final MaybeSource f172657c;

    /* JADX INFO: renamed from: d */
    final BiPredicate f172658d;

    /* JADX INFO: loaded from: classes13.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f172659b;

        /* JADX INFO: renamed from: c */
        final EqualObserver f172660c;

        /* JADX INFO: renamed from: d */
        final EqualObserver f172661d;

        /* JADX INFO: renamed from: f */
        final BiPredicate f172662f;

        EqualCoordinator(SingleObserver singleObserver, BiPredicate biPredicate) {
            super(2);
            this.f172659b = singleObserver;
            this.f172662f = biPredicate;
            this.f172660c = new EqualObserver(this);
            this.f172661d = new EqualObserver(this);
        }

        /* JADX INFO: renamed from: a */
        void m149904a() {
            if (decrementAndGet() == 0) {
                Object obj = this.f172660c.f172664c;
                Object obj2 = this.f172661d.f172664c;
                if (obj == null || obj2 == null) {
                    this.f172659b.onSuccess(Boolean.valueOf(obj == null && obj2 == null));
                    return;
                }
                try {
                    this.f172659b.onSuccess(Boolean.valueOf(this.f172662f.mo149476a(obj, obj2)));
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f172659b.onError(th);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m149905b(EqualObserver equalObserver, Throwable th) {
            if (getAndSet(0) <= 0) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            EqualObserver equalObserver2 = this.f172660c;
            if (equalObserver == equalObserver2) {
                this.f172661d.m149907b();
            } else {
                equalObserver2.m149907b();
            }
            this.f172659b.onError(th);
        }

        /* JADX INFO: renamed from: c */
        void m149906c(MaybeSource maybeSource, MaybeSource maybeSource2) {
            maybeSource.mo149385b(this.f172660c);
            maybeSource2.mo149385b(this.f172661d);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(this.f172660c.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172660c.m149907b();
            this.f172661d.m149907b();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class EqualObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final EqualCoordinator f172663b;

        /* JADX INFO: renamed from: c */
        Object f172664c;

        EqualObserver(EqualCoordinator equalCoordinator) {
            this.f172663b = equalCoordinator;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m149907b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172663b.m149904a();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172663b.m149905b(this, th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172664c = obj;
            this.f172663b.m149904a();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.f172658d);
        singleObserver.mo149442a(equalCoordinator);
        equalCoordinator.m149906c(this.f172656b, this.f172657c);
    }
}
