package io.reactivex.observers;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ResourceMaybeObserver<T> implements MaybeObserver<T>, Disposable {

    /* JADX INFO: renamed from: b */
    private final AtomicReference f175093b;

    /* JADX INFO: renamed from: c */
    private final ListCompositeDisposable f175094c;

    @Override // io.reactivex.MaybeObserver
    /* JADX INFO: renamed from: a */
    public final void mo149387a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175093b, disposable, getClass())) {
            m150510b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150510b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return DisposableHelper.m149488b((Disposable) this.f175093b.get());
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (DisposableHelper.m149487a(this.f175093b)) {
            this.f175094c.dispose();
        }
    }
}
