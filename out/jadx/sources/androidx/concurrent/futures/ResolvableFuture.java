package androidx.concurrent.futures;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public final class ResolvableFuture<V> extends AbstractResolvableFuture<V> {
    private ResolvableFuture() {
    }

    /* JADX INFO: renamed from: u */
    public static ResolvableFuture m23945u() {
        return new ResolvableFuture();
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    /* JADX INFO: renamed from: q */
    public boolean mo23925q(Object obj) {
        return super.mo23925q(obj);
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    /* JADX INFO: renamed from: r */
    public boolean mo23926r(Throwable th) {
        return super.mo23926r(th);
    }
}
