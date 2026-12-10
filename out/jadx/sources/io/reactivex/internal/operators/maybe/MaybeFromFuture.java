package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public final class MaybeFromFuture<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final Future f172735b;

    /* JADX INFO: renamed from: c */
    final long f172736c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f172737d;

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        Disposable disposableM149463b = Disposables.m149463b();
        maybeObserver.mo149387a(disposableM149463b);
        if (disposableM149463b.mo149435d()) {
            return;
        }
        try {
            long j3 = this.f172736c;
            Object obj = j3 <= 0 ? this.f172735b.get() : this.f172735b.get(j3, this.f172737d);
            if (disposableM149463b.mo149435d()) {
                return;
            }
            if (obj == null) {
                maybeObserver.onComplete();
            } else {
                maybeObserver.onSuccess(obj);
            }
        } catch (Throwable th) {
            th = th;
            if (th instanceof ExecutionException) {
                th = th.getCause();
            }
            Exceptions.m149474b(th);
            if (disposableM149463b.mo149435d()) {
                return;
            }
            maybeObserver.onError(th);
        }
    }
}
