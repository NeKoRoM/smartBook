package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ResourceObserver<T> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    private final AtomicReference f175095b;

    /* JADX INFO: renamed from: c */
    private final ListCompositeDisposable f175096c;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public final void mo104236a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175095b, disposable, getClass())) {
            m150511b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150511b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return DisposableHelper.m149488b((Disposable) this.f175095b.get());
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (DisposableHelper.m149487a(this.f175095b)) {
            this.f175096c.dispose();
        }
    }
}
