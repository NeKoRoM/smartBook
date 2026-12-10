package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Jm */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractCallableC20091Jm<T> implements Callable<T> {
    /* JADX INFO: renamed from: a */
    public abstract T mo130622a() throws Exception;

    @Override // java.util.concurrent.Callable
    @Nullable
    public T call() {
        try {
            return mo130622a();
        } catch (Throwable unused) {
            return null;
        }
    }
}
