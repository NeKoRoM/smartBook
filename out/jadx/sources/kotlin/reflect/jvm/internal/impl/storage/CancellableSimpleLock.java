package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class CancellableSimpleLock extends DefaultSimpleLock {

    /* JADX INFO: renamed from: c */
    private final Runnable f179692c;

    /* JADX INFO: renamed from: d */
    private final Function1 f179693d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CancellableSimpleLock(Runnable checkCancelled, Function1 interruptedExceptionHandler) {
        this(new ReentrantLock(), checkCancelled, interruptedExceptionHandler);
        Intrinsics.m151744j(checkCancelled, "checkCancelled");
        Intrinsics.m151744j(interruptedExceptionHandler, "interruptedExceptionHandler");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancellableSimpleLock(Lock lock, Runnable checkCancelled, Function1 interruptedExceptionHandler) {
        super(lock);
        Intrinsics.m151744j(lock, "lock");
        Intrinsics.m151744j(checkCancelled, "checkCancelled");
        Intrinsics.m151744j(interruptedExceptionHandler, "interruptedExceptionHandler");
        this.f179692c = checkCancelled;
        this.f179693d = interruptedExceptionHandler;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.DefaultSimpleLock, kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void lock() {
        while (!m157048a().tryLock(50L, TimeUnit.MILLISECONDS)) {
            try {
                this.f179692c.run();
            } catch (InterruptedException e3) {
                this.f179693d.invoke(e3);
                return;
            }
        }
    }
}
