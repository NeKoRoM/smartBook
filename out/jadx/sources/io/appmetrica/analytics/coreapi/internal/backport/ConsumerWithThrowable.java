package io.appmetrica.analytics.coreapi.internal.backport;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ConsumerWithThrowable<T> {
    void consume(@NonNull T t2) throws Throwable;
}
