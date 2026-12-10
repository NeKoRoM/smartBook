package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes14.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class SettableFuture<V> extends AbstractFuture.TrustedFuture<V> {
    private SettableFuture() {
    }

    /* JADX INFO: renamed from: F */
    public static SettableFuture m82212F() {
        return new SettableFuture();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: B */
    public boolean mo81938B(Object obj) {
        return super.mo81938B(obj);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: C */
    public boolean mo81939C(Throwable th) {
        return super.mo81939C(th);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* JADX INFO: renamed from: D */
    public boolean mo81940D(ListenableFuture listenableFuture) {
        return super.mo81940D(listenableFuture);
    }
}
