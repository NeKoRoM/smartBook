package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class UncheckedTimeoutException extends RuntimeException {
    public UncheckedTimeoutException() {
    }

    public UncheckedTimeoutException(Throwable th) {
        super(th);
    }
}
