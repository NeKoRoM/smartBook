package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.ObservableQueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;

/* JADX INFO: loaded from: classes9.dex */
public abstract class QueueDrainObserver<T, U, V> extends QueueDrainSubscriberPad2 implements Observer<T>, ObservableQueueDrain<U, V> {

    /* JADX INFO: renamed from: c */
    protected final Observer f170807c;

    /* JADX INFO: renamed from: d */
    protected final SimplePlainQueue f170808d;

    /* JADX INFO: renamed from: f */
    protected volatile boolean f170809f;

    /* JADX INFO: renamed from: g */
    protected volatile boolean f170810g;

    /* JADX INFO: renamed from: h */
    protected Throwable f170811h;

    public QueueDrainObserver(Observer observer, SimplePlainQueue simplePlainQueue) {
        this.f170807c = observer;
        this.f170808d = simplePlainQueue;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* JADX INFO: renamed from: A */
    public final Throwable mo149551A() {
        return this.f170811h;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* JADX INFO: renamed from: b */
    public final int mo149552b(int i3) {
        return this.f170812b.addAndGet(i3);
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* JADX INFO: renamed from: c */
    public final boolean mo149553c() {
        return this.f170810g;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m149554e() {
        return this.f170812b.getAndIncrement() == 0;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* JADX INFO: renamed from: f */
    public final boolean mo149555f() {
        return this.f170809f;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* JADX INFO: renamed from: g */
    public void mo149556g(Observer observer, Object obj) {
    }

    /* JADX INFO: renamed from: h */
    public final boolean m149557h() {
        return this.f170812b.get() == 0 && this.f170812b.compareAndSet(0, 1);
    }

    /* JADX INFO: renamed from: i */
    protected final void m149558i(Object obj, boolean z2, Disposable disposable) {
        Observer observer = this.f170807c;
        SimplePlainQueue simplePlainQueue = this.f170808d;
        if (this.f170812b.get() == 0 && this.f170812b.compareAndSet(0, 1)) {
            mo149556g(observer, obj);
            if (mo149552b(-1) == 0) {
                return;
            }
        } else {
            simplePlainQueue.offer(obj);
            if (!m149554e()) {
                return;
            }
        }
        QueueDrainHelper.m150494d(simplePlainQueue, observer, z2, disposable, this);
    }

    /* JADX INFO: renamed from: j */
    protected final void m149559j(Object obj, boolean z2, Disposable disposable) {
        Observer observer = this.f170807c;
        SimplePlainQueue simplePlainQueue = this.f170808d;
        if (this.f170812b.get() != 0 || !this.f170812b.compareAndSet(0, 1)) {
            simplePlainQueue.offer(obj);
            if (!m149554e()) {
                return;
            }
        } else if (simplePlainQueue.isEmpty()) {
            mo149556g(observer, obj);
            if (mo149552b(-1) == 0) {
                return;
            }
        } else {
            simplePlainQueue.offer(obj);
        }
        QueueDrainHelper.m150494d(simplePlainQueue, observer, z2, disposable, this);
    }
}
