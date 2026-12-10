package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableOperator;
import io.reactivex.CompletableSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableLift extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170909b;

    /* JADX INFO: renamed from: c */
    final CompletableOperator f170910c;

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        try {
            this.f170909b.mo149356b(this.f170910c.m149360a(completableObserver));
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
        }
    }
}
