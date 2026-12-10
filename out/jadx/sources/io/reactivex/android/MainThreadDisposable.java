package io.reactivex.android;

import android.os.Looper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MainThreadDisposable implements Disposable {

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f170677b;

    /* JADX INFO: renamed from: a */
    protected abstract void m149445a();

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f170677b.get();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.f170677b.compareAndSet(false, true)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                m149445a();
            } else {
                AndroidSchedulers.m149451a().mo149432f(new Runnable() { // from class: io.reactivex.android.MainThreadDisposable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MainThreadDisposable.this.m149445a();
                    }
                });
            }
        }
    }
}
