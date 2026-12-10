package com.yandex.div.internal.util;

import com.yandex.div.core.annotations.InternalApi;

/* JADX INFO: loaded from: classes5.dex */
@InternalApi
public abstract class NamedRunnable implements Runnable {

    /* JADX INFO: renamed from: b */
    private final String f135701b;

    public NamedRunnable(String str) {
        this.f135701b = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo123543a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(name + "-" + this.f135701b);
        try {
            mo123543a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
