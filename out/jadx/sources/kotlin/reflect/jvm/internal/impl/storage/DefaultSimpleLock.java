package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultSimpleLock implements SimpleLock {

    /* JADX INFO: renamed from: b */
    private final Lock f179694b;

    public DefaultSimpleLock(Lock lock) {
        Intrinsics.m151744j(lock, "lock");
        this.f179694b = lock;
    }

    public /* synthetic */ DefaultSimpleLock(Lock lock, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new ReentrantLock() : lock);
    }

    /* JADX INFO: renamed from: a */
    protected final Lock m157048a() {
        return this.f179694b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void lock() {
        this.f179694b.lock();
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void unlock() {
        this.f179694b.unlock();
    }
}
