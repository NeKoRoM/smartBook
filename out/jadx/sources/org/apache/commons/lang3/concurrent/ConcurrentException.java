package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes11.dex */
public class ConcurrentException extends Exception {
    protected ConcurrentException() {
    }

    public ConcurrentException(String str, Throwable th) {
        super(str, ConcurrentUtils.m163308a(th));
    }

    public ConcurrentException(Throwable th) {
        super(ConcurrentUtils.m163308a(th));
    }
}
