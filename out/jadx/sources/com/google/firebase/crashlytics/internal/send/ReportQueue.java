package com.google.firebase.crashlytics.internal.send;

import android.os.SystemClock;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.ForcedSender;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.common.OnDemandCounter;
import com.google.firebase.crashlytics.internal.common.Utils;
import com.google.firebase.crashlytics.internal.settings.Settings;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class ReportQueue {

    /* JADX INFO: renamed from: a */
    private final double f89854a;

    /* JADX INFO: renamed from: b */
    private final double f89855b;

    /* JADX INFO: renamed from: c */
    private final long f89856c;

    /* JADX INFO: renamed from: d */
    private final long f89857d;

    /* JADX INFO: renamed from: e */
    private final int f89858e;

    /* JADX INFO: renamed from: f */
    private final BlockingQueue f89859f;

    /* JADX INFO: renamed from: g */
    private final ThreadPoolExecutor f89860g;

    /* JADX INFO: renamed from: h */
    private final Transport f89861h;

    /* JADX INFO: renamed from: i */
    private final OnDemandCounter f89862i;

    /* JADX INFO: renamed from: j */
    private int f89863j;

    /* JADX INFO: renamed from: k */
    private long f89864k;

    /* JADX INFO: loaded from: classes7.dex */
    private final class ReportRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final CrashlyticsReportWithSessionId f89865b;

        /* JADX INFO: renamed from: c */
        private final TaskCompletionSource f89866c;

        private ReportRunnable(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, TaskCompletionSource taskCompletionSource) {
            this.f89865b = crashlyticsReportWithSessionId;
            this.f89866c = taskCompletionSource;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReportQueue.this.m83622p(this.f89865b, this.f89866c);
            ReportQueue.this.f89862i.m82959c();
            double dM83615g = ReportQueue.this.m83615g();
            Logger.m82701f().m82702b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dM83615g / 1000.0d)) + " s for report: " + this.f89865b.mo82728d());
            ReportQueue.m83623q(dM83615g);
        }
    }

    ReportQueue(double d3, double d4, long j3, Transport transport, OnDemandCounter onDemandCounter) {
        this.f89854a = d3;
        this.f89855b = d4;
        this.f89856c = j3;
        this.f89861h = transport;
        this.f89862i = onDemandCounter;
        this.f89857d = SystemClock.elapsedRealtime();
        int i3 = (int) d3;
        this.f89858e = i3;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i3);
        this.f89859f = arrayBlockingQueue;
        this.f89860g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f89863j = 0;
        this.f89864k = 0L;
    }

    ReportQueue(Transport transport, Settings settings, OnDemandCounter onDemandCounter) {
        this(settings.f89883f, settings.f89884g, ((long) settings.f89885h) * 1000, transport, onDemandCounter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public double m83615g() {
        return Math.min(3600000.0d, (60000.0d / this.f89854a) * Math.pow(this.f89855b, m83616h()));
    }

    /* JADX INFO: renamed from: h */
    private int m83616h() {
        if (this.f89864k == 0) {
            this.f89864k = m83621o();
        }
        int iM83621o = (int) ((m83621o() - this.f89864k) / this.f89856c);
        int iMin = m83618l() ? Math.min(100, this.f89863j + iM83621o) : Math.max(0, this.f89863j - iM83621o);
        if (this.f89863j != iMin) {
            this.f89863j = iMin;
            this.f89864k = m83621o();
        }
        return iMin;
    }

    /* JADX INFO: renamed from: k */
    private boolean m83617k() {
        return this.f89859f.size() < this.f89858e;
    }

    /* JADX INFO: renamed from: l */
    private boolean m83618l() {
        return this.f89859f.size() == this.f89858e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void m83619m(CountDownLatch countDownLatch) {
        try {
            ForcedSender.m66806a(this.f89861h, Priority.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m83620n(TaskCompletionSource taskCompletionSource, boolean z2, CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, Exception exc) {
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (z2) {
            m83625j();
        }
        taskCompletionSource.trySetResult(crashlyticsReportWithSessionId);
    }

    /* JADX INFO: renamed from: o */
    private long m83621o() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m83622p(final CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, final TaskCompletionSource taskCompletionSource) {
        Logger.m82701f().m82702b("Sending report through Google DataTransport: " + crashlyticsReportWithSessionId.mo82728d());
        final boolean z2 = SystemClock.elapsedRealtime() - this.f89857d < 2000;
        this.f89861h.mo66592a(Event.m66590i(crashlyticsReportWithSessionId.mo82726b()), new TransportScheduleCallback() { // from class: com.google.firebase.crashlytics.internal.send.b
            @Override // com.google.android.datatransport.TransportScheduleCallback
            /* JADX INFO: renamed from: a */
            public final void mo66595a(Exception exc) {
                this.f89868a.m83620n(taskCompletionSource, z2, crashlyticsReportWithSessionId, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static void m83623q(double d3) {
        try {
            Thread.sleep((long) d3);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    TaskCompletionSource m83624i(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, boolean z2) {
        synchronized (this.f89859f) {
            try {
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                if (!z2) {
                    m83622p(crashlyticsReportWithSessionId, taskCompletionSource);
                    return taskCompletionSource;
                }
                this.f89862i.m82958b();
                if (!m83617k()) {
                    m83616h();
                    Logger.m82701f().m82702b("Dropping report due to queue being full: " + crashlyticsReportWithSessionId.mo82728d());
                    this.f89862i.m82957a();
                    taskCompletionSource.trySetResult(crashlyticsReportWithSessionId);
                    return taskCompletionSource;
                }
                Logger.m82701f().m82702b("Enqueueing report: " + crashlyticsReportWithSessionId.mo82728d());
                Logger.m82701f().m82702b("Queue size: " + this.f89859f.size());
                this.f89860g.execute(new ReportRunnable(crashlyticsReportWithSessionId, taskCompletionSource));
                Logger.m82701f().m82702b("Closing task for report: " + crashlyticsReportWithSessionId.mo82728d());
                taskCompletionSource.trySetResult(crashlyticsReportWithSessionId);
                return taskCompletionSource;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m83625j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: com.google.firebase.crashlytics.internal.send.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f89872b.m83619m(countDownLatch);
            }
        }).start();
        Utils.m82989c(countDownLatch, 2L, TimeUnit.SECONDS);
    }
}
