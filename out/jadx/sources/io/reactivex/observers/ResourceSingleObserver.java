package io.reactivex.observers;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
public abstract class ResourceSingleObserver<T> implements SingleObserver<T>, Disposable {

    /* JADX INFO: renamed from: b */
    private final AtomicReference f175097b;

    /* JADX INFO: renamed from: c */
    private final ListCompositeDisposable f175098c;

    @Override // io.reactivex.SingleObserver
    /* JADX INFO: renamed from: a */
    public final void mo149442a(Disposable disposable) {
        if (EndConsumerHelper.m150451c(this.f175097b, disposable, getClass())) {
            m150512b();
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m150512b() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return DisposableHelper.m149488b((Disposable) this.f175097b.get());
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (DisposableHelper.m149487a(this.f175097b)) {
            this.f175098c.dispose();
        }
    }
}
