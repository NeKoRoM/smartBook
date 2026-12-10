package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.AndroidMemoryReading;
import com.google.firebase.perf.util.StorageUnit;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.Utils;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class MemoryGaugeCollector {

    /* JADX INFO: renamed from: f */
    private static final AndroidLogger f91604f = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: a */
    private final ScheduledExecutorService f91605a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentLinkedQueue f91606b;

    /* JADX INFO: renamed from: c */
    private final Runtime f91607c;

    /* JADX INFO: renamed from: d */
    private ScheduledFuture f91608d;

    /* JADX INFO: renamed from: e */
    private long f91609e;

    MemoryGaugeCollector() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    MemoryGaugeCollector(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.f91608d = null;
        this.f91609e = -1L;
        this.f91605a = scheduledExecutorService;
        this.f91606b = new ConcurrentLinkedQueue();
        this.f91607c = runtime;
    }

    /* JADX INFO: renamed from: d */
    private int m85997d() {
        return Utils.m86097c(StorageUnit.BYTES.m86082b(this.f91607c.totalMemory() - this.f91607c.freeMemory()));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m85998e(long j3) {
        return j3 <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m85999f(Timer timer) {
        AndroidMemoryReading androidMemoryReadingM86003l = m86003l(timer);
        if (androidMemoryReadingM86003l != null) {
            this.f91606b.add(androidMemoryReadingM86003l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m86000g(Timer timer) {
        AndroidMemoryReading androidMemoryReadingM86003l = m86003l(timer);
        if (androidMemoryReadingM86003l != null) {
            this.f91606b.add(androidMemoryReadingM86003l);
        }
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m86001h(final Timer timer) {
        try {
            this.f91605a.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91622b.m85999f(timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e3) {
            f91604f.m85779j("Unable to collect Memory Metric: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m86002i(long j3, final Timer timer) {
        this.f91609e = j3;
        try {
            this.f91608d = this.f91605a.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91620b.m86000g(timer);
                }
            }, 0L, j3, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e3) {
            f91604f.m85779j("Unable to start collecting Memory Metrics: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: l */
    private AndroidMemoryReading m86003l(Timer timer) {
        if (timer == null) {
            return null;
        }
        return AndroidMemoryReading.m86117j().m86120h(timer.m86086d()).m86121i(m85997d()).build();
    }

    /* JADX INFO: renamed from: c */
    public void m86004c(Timer timer) {
        m86001h(timer);
    }

    /* JADX INFO: renamed from: j */
    public void m86005j(long j3, Timer timer) {
        if (m85998e(j3)) {
            return;
        }
        if (this.f91608d == null) {
            m86002i(j3, timer);
        } else if (this.f91609e != j3) {
            m86006k();
            m86002i(j3, timer);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m86006k() {
        ScheduledFuture scheduledFuture = this.f91608d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f91608d = null;
        this.f91609e = -1L;
    }
}
