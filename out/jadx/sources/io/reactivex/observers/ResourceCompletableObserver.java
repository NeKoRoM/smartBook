package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResourceCompletableObserver implements CompletableObserver, Disposable {

    /* JADX INFO: renamed from: b */
    private final AtomicReference f175091b;

    /* JADX INFO: renamed from: c */
    private final ListCompositeDisposable f175092c;

    @Override // io.reactivex.CompletableObserver
    /* JADX INFO: renamed from: a */
    public final void mo149358a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175091b, disposable, getClass())) {
            m150509b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150509b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return DisposableHelper.m149488b((Disposable) this.f175091b.get());
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (DisposableHelper.m149487a(this.f175091b)) {
            this.f175092c.dispose();
        }
    }
}
