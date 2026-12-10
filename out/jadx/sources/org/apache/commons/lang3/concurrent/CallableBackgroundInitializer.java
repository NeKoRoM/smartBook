package org.apache.commons.lang3.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public class CallableBackgroundInitializer<T> extends BackgroundInitializer<T> {

    /* JADX INFO: renamed from: d */
    private final Callable f185625d;

    @Override // org.apache.commons.lang3.concurrent.BackgroundInitializer
    /* JADX INFO: renamed from: h */
    protected Object mo163298h() {
        return this.f185625d.call();
    }
}
