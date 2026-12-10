package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes12.dex */
public final class SequentialDisposable extends AtomicReference<Disposable> implements Disposable {
    public SequentialDisposable() {
    }

    public SequentialDisposable(Disposable disposable) {
        lazySet(disposable);
    }

    /* JADX INFO: renamed from: a */
    public boolean m149505a(Disposable disposable) {
        return DisposableHelper.m149489c(this, disposable);
    }

    /* JADX INFO: renamed from: b */
    public boolean m149506b(Disposable disposable) {
        return DisposableHelper.m149491g(this, disposable);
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
}
