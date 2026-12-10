package io.reactivex.internal.schedulers;

import com.json.C14170v8;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes11.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: b */
    final String f174906b;

    /* JADX INFO: renamed from: c */
    final int f174907c;

    /* JADX INFO: renamed from: d */
    final boolean f174908d;

    /* JADX INFO: loaded from: classes8.dex */
    static final class RxCustomThread extends Thread implements NonBlockingThread {
        RxCustomThread(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public RxThreadFactory(String str) {
        this(str, 5, false);
    }

    public RxThreadFactory(String str, int i3) {
        this(str, i3, false);
    }

    public RxThreadFactory(String str, int i3, boolean z2) {
        this.f174906b = str;
        this.f174907c = i3;
        this.f174908d = z2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f174906b + '-' + incrementAndGet();
        Thread rxCustomThread = this.f174908d ? new RxCustomThread(runnable, str) : new Thread(runnable, str);
        rxCustomThread.setPriority(this.f174907c);
        rxCustomThread.setDaemon(true);
        return rxCustomThread;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f174906b + C14170v8.i.f104248e;
    }
}
