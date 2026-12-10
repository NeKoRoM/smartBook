package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.EndConsumerHelper;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DefaultObserver<T> implements Observer<T> {

    /* JADX INFO: renamed from: b */
    private Disposable f175086b;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public final void mo104236a(Disposable disposable) {
        if (EndConsumerHelper.m150453e(this.f175086b, disposable, getClass())) {
            this.f175086b = disposable;
            m150504b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150504b() {
    }
}
