package androidx.work.impl.utils.futures;

import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public final class SettableFuture<V> extends AbstractFuture<V> {
    private SettableFuture() {
    }

    /* JADX INFO: renamed from: s */
    public static SettableFuture m42539s() {
        return new SettableFuture();
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    /* JADX INFO: renamed from: o */
    public boolean mo42528o(Object obj) {
        return super.mo42528o(obj);
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    /* JADX INFO: renamed from: p */
    public boolean mo42529p(Throwable th) {
        return super.mo42529p(th);
    }

    @Override // androidx.work.impl.utils.futures.AbstractFuture
    /* JADX INFO: renamed from: q */
    public boolean mo42530q(ListenableFuture listenableFuture) {
        return super.mo42530q(listenableFuture);
    }
}
