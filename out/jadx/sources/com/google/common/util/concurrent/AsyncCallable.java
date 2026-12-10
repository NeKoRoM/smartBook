package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface AsyncCallable<V> {
    ListenableFuture call();
}
