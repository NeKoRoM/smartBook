package io.reactivex.disposables;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
public final class SerialDisposable implements Disposable {

    /* JADX INFO: renamed from: b */
    final AtomicReference f170701b;

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return DisposableHelper.m149488b((Disposable) this.f170701b.get());
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.m149487a(this.f170701b);
    }
}
