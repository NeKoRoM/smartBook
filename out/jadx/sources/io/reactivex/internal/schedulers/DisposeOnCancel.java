package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class DisposeOnCancel implements Future<Object> {

    /* JADX INFO: renamed from: b */
    final Disposable f174852b;

    DisposeOnCancel(Disposable disposable) {
        this.f174852b = disposable;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        this.f174852b.dispose();
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j3, TimeUnit timeUnit) {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }
}
