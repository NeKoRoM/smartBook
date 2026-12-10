package io.reactivex.observers;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements Observer<T>, Disposable, MaybeObserver<T>, SingleObserver<T>, CompletableObserver {

    /* JADX INFO: renamed from: k */
    private final Observer f175108k;

    /* JADX INFO: renamed from: l */
    private final AtomicReference f175109l;

    /* JADX INFO: renamed from: m */
    private QueueDisposable f175110m;

    /* JADX INFO: loaded from: classes10.dex */
    enum EmptyObserver implements Observer<Object> {
        INSTANCE;

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
        }
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        this.f175075g = Thread.currentThread();
        if (disposable == null) {
            this.f175073d.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!AbstractC0565k.m3758a(this.f175109l, null, disposable)) {
            disposable.dispose();
            if (this.f175109l.get() != DisposableHelper.DISPOSED) {
                this.f175073d.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + disposable));
                return;
            }
            return;
        }
        int i3 = this.f175077i;
        if (i3 != 0 && (disposable instanceof QueueDisposable)) {
            QueueDisposable queueDisposable = (QueueDisposable) disposable;
            this.f175110m = queueDisposable;
            int iMo149502j = queueDisposable.mo149502j(i3);
            this.f175078j = iMo149502j;
            if (iMo149502j == 1) {
                this.f175076h = true;
                this.f175075g = Thread.currentThread();
                while (true) {
                    try {
                        Object objPoll = this.f175110m.poll();
                        if (objPoll == null) {
                            this.f175074f++;
                            this.f175109l.lazySet(DisposableHelper.DISPOSED);
                            return;
                        }
                        this.f175072c.add(objPoll);
                    } catch (Throwable th) {
                        this.f175073d.add(th);
                        return;
                    }
                }
            }
        }
        this.f175108k.mo104236a(disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return DisposableHelper.m149488b((Disposable) this.f175109l.get());
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.m149487a(this.f175109l);
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (!this.f175076h) {
            this.f175076h = true;
            if (this.f175109l.get() == null) {
                this.f175073d.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f175075g = Thread.currentThread();
            this.f175074f++;
            this.f175108k.onComplete();
        } finally {
            this.f175071b.countDown();
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (!this.f175076h) {
            this.f175076h = true;
            if (this.f175109l.get() == null) {
                this.f175073d.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f175075g = Thread.currentThread();
            if (th == null) {
                this.f175073d.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f175073d.add(th);
            }
            this.f175108k.onError(th);
        } finally {
            this.f175071b.countDown();
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (!this.f175076h) {
            this.f175076h = true;
            if (this.f175109l.get() == null) {
                this.f175073d.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f175075g = Thread.currentThread();
        if (this.f175078j != 2) {
            this.f175072c.add(obj);
            if (obj == null) {
                this.f175073d.add(new NullPointerException("onNext received a null value"));
            }
            this.f175108k.onNext(obj);
            return;
        }
        while (true) {
            try {
                Object objPoll = this.f175110m.poll();
                if (objPoll == null) {
                    return;
                } else {
                    this.f175072c.add(objPoll);
                }
            } catch (Throwable th) {
                this.f175073d.add(th);
                this.f175110m.dispose();
                return;
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    public void onSuccess(Object obj) {
        onNext(obj);
        onComplete();
    }
}
