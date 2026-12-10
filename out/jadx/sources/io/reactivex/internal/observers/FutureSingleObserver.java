package io.reactivex.internal.observers;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class FutureSingleObserver<T> extends CountDownLatch implements SingleObserver<T>, Future<T>, Disposable {

    /* JADX INFO: renamed from: b */
    Object f170795b;

    /* JADX INFO: renamed from: c */
    Throwable f170796c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f170797d;

    @Override // io.reactivex.SingleObserver
    /* JADX INFO: renamed from: a */
    public void mo149442a(Disposable disposable) {
        DisposableHelper.m149492i(this.f170797d, disposable);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z2) {
        Disposable disposable;
        DisposableHelper disposableHelper;
        do {
            disposable = (Disposable) this.f170797d.get();
            if (disposable == this || disposable == (disposableHelper = DisposableHelper.DISPOSED)) {
                return false;
            }
        } while (!AbstractC0565k.m3758a(this.f170797d, disposable, disposableHelper));
        if (disposable != null) {
            disposable.dispose();
        }
        countDown();
        return true;
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return isDone();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            BlockingHelper.m150444a();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.f170796c;
        if (th == null) {
            return this.f170795b;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j3, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.m150444a();
            if (!await(j3, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.m150458d(j3, timeUnit));
            }
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.f170796c;
        if (th == null) {
            return this.f170795b;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.m149488b((Disposable) this.f170797d.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // io.reactivex.SingleObserver
    public void onError(Throwable th) {
        Disposable disposable;
        do {
            disposable = (Disposable) this.f170797d.get();
            if (disposable == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f170796c = th;
        } while (!AbstractC0565k.m3758a(this.f170797d, disposable, this));
        countDown();
    }

    @Override // io.reactivex.SingleObserver
    public void onSuccess(Object obj) {
        Disposable disposable = (Disposable) this.f170797d.get();
        if (disposable == DisposableHelper.DISPOSED) {
            return;
        }
        this.f170795b = obj;
        AbstractC0565k.m3758a(this.f170797d, disposable, this);
        countDown();
    }
}
