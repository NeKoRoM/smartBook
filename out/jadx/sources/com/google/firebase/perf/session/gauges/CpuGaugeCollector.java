package com.google.firebase.perf.session.gauges;

import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.CpuMetricReading;
import com.google.firebase.perf.util.Timer;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes9.dex */
public class CpuGaugeCollector {

    /* JADX INFO: renamed from: g */
    private static final AndroidLogger f91590g = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: h */
    private static final long f91591h = TimeUnit.SECONDS.toMicros(1);

    /* JADX INFO: renamed from: e */
    private ScheduledFuture f91596e = null;

    /* JADX INFO: renamed from: f */
    private long f91597f = -1;

    /* JADX INFO: renamed from: a */
    public final ConcurrentLinkedQueue f91592a = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b */
    private final ScheduledExecutorService f91593b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: c */
    private final String f91594c = "/proc/" + Integer.toString(Process.myPid()) + "/stat";

    /* JADX INFO: renamed from: d */
    private final long f91595d = m85978e();

    CpuGaugeCollector() {
    }

    /* JADX INFO: renamed from: d */
    private long m85977d(long j3) {
        return Math.round((j3 / this.f91595d) * f91591h);
    }

    /* JADX INFO: renamed from: e */
    private long m85978e() {
        return Os.sysconf(OsConstants._SC_CLK_TCK);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m85979f(long j3) {
        return j3 <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m85980g(Timer timer) {
        CpuMetricReading cpuMetricReadingM85984m = m85984m(timer);
        if (cpuMetricReadingM85984m != null) {
            this.f91592a.add(cpuMetricReadingM85984m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m85981h(Timer timer) {
        CpuMetricReading cpuMetricReadingM85984m = m85984m(timer);
        if (cpuMetricReadingM85984m != null) {
            this.f91592a.add(cpuMetricReadingM85984m);
        }
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m85982i(final Timer timer) {
        try {
            this.f91593b.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91612b.m85980g(timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e3) {
            f91590g.m85779j("Unable to collect Cpu Metric: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: j */
    private synchronized void m85983j(long j3, final Timer timer) {
        this.f91597f = j3;
        try {
            this.f91596e = this.f91593b.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91610b.m85981h(timer);
                }
            }, 0L, j3, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e3) {
            f91590g.m85779j("Unable to start collecting Cpu Metrics: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: m */
    private CpuMetricReading m85984m(Timer timer) {
        if (timer == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f91594c));
            try {
                long jM86086d = timer.m86086d();
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                CpuMetricReading cpuMetricReadingBuild = CpuMetricReading.m86155k().m86159h(jM86086d).m86160i(m85977d(Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[16]))).m86161l(m85977d(Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[15]))).build();
                bufferedReader.close();
                return cpuMetricReadingBuild;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e3) {
            f91590g.m85779j("Unable to read 'proc/[pid]/stat' file: " + e3.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e4) {
            e = e4;
            f91590g.m85779j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e5) {
            e = e5;
            f91590g.m85779j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e6) {
            e = e6;
            f91590g.m85779j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m85985c(Timer timer) {
        m85982i(timer);
    }

    /* JADX INFO: renamed from: k */
    public void m85986k(long j3, Timer timer) {
        long j4 = this.f91595d;
        if (j4 == -1 || j4 == 0 || m85979f(j3)) {
            return;
        }
        if (this.f91596e == null) {
            m85983j(j3, timer);
        } else if (this.f91597f != j3) {
            m85987l();
            m85983j(j3, timer);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m85987l() {
        ScheduledFuture scheduledFuture = this.f91596e;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f91596e = null;
        this.f91597f = -1L;
    }
}
