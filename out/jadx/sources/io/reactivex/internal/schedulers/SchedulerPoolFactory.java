package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.AbstractC0565k;
import com.json.mediationsdk.metadata.C13781a;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class SchedulerPoolFactory {

    /* JADX INFO: renamed from: a */
    public static final boolean f174914a;

    /* JADX INFO: renamed from: b */
    public static final int f174915b;

    /* JADX INFO: renamed from: c */
    static final AtomicReference f174916c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    static final Map f174917d = new ConcurrentHashMap();

    /* JADX INFO: loaded from: classes12.dex */
    static final class ScheduledTask implements Runnable {
        ScheduledTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (ScheduledThreadPoolExecutor scheduledThreadPoolExecutor : new ArrayList(SchedulerPoolFactory.f174917d.keySet())) {
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    SchedulerPoolFactory.f174917d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class SystemPropertyAccessor implements Function<String, String> {
        SystemPropertyAccessor() {
        }

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    static {
        SystemPropertyAccessor systemPropertyAccessor = new SystemPropertyAccessor();
        boolean zM150370b = m150370b(true, "rx2.purge-enabled", true, true, systemPropertyAccessor);
        f174914a = zM150370b;
        f174915b = m150371c(zM150370b, "rx2.purge-period-seconds", 1, 1, systemPropertyAccessor);
        m150372d();
    }

    /* JADX INFO: renamed from: a */
    public static ScheduledExecutorService m150369a(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m150373e(f174914a, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    /* JADX INFO: renamed from: b */
    static boolean m150370b(boolean z2, String str, boolean z3, boolean z4, Function function) {
        if (!z2) {
            return z4;
        }
        try {
            String str2 = (String) function.apply(str);
            return str2 == null ? z3 : C13781a.f101796g.equals(str2);
        } catch (Throwable unused) {
            return z3;
        }
    }

    /* JADX INFO: renamed from: c */
    static int m150371c(boolean z2, String str, int i3, int i4, Function function) {
        if (!z2) {
            return i4;
        }
        try {
            String str2 = (String) function.apply(str);
            return str2 == null ? i3 : Integer.parseInt(str2);
        } catch (Throwable unused) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m150372d() {
        m150374f(f174914a);
    }

    /* JADX INFO: renamed from: e */
    static void m150373e(boolean z2, ScheduledExecutorService scheduledExecutorService) {
        if (z2 && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f174917d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    /* JADX INFO: renamed from: f */
    static void m150374f(boolean z2) {
        if (!z2) {
            return;
        }
        while (true) {
            AtomicReference atomicReference = f174916c;
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
            if (AbstractC0565k.m3758a(atomicReference, scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                ScheduledTask scheduledTask = new ScheduledTask();
                int i3 = f174915b;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(scheduledTask, i3, i3, TimeUnit.SECONDS);
                return;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }
}
