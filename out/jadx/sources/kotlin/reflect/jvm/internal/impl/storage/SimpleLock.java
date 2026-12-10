package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes14.dex */
public interface SimpleLock {

    /* JADX INFO: renamed from: a */
    public static final Companion f179722a = Companion.f179723a;

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f179723a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final DefaultSimpleLock m157093a(Runnable runnable, Function1 function1) {
            return (runnable == null || function1 == null) ? new DefaultSimpleLock(null, 1, null) : new CancellableSimpleLock(runnable, function1);
        }
    }

    void lock();

    void unlock();
}
