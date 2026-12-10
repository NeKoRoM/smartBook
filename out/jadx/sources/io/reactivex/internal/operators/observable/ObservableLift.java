package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableOperator;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes10.dex */
public final class ObservableLift<R, T> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final ObservableOperator f173725c;

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            this.f173099b.mo149407b((Observer) ObjectHelper.m149532d(this.f173725c.m149428a(observer), "Operator " + this.f173725c + " returned a null Observer"));
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
