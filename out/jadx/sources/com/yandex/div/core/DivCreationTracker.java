package com.yandex.div.core;

import android.os.SystemClock;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.histogram.reporter.HistogramReporter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u0012\u0004\b\u001a\u0010\fR\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u001e¨\u0006!"}, m150671d2 = {"Lcom/yandex/div/core/DivCreationTracker;", "", "", "contextCreationStarted", "<init>", "(J)V", "Lcom/yandex/div/histogram/reporter/HistogramReporter;", "histogramReporter", "", "c", "(Lcom/yandex/div/histogram/reporter/HistogramReporter;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "viewCreationStart", "viewCreationFinish", "", "viewCreateCallType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JJLcom/yandex/div/histogram/reporter/HistogramReporter;Ljava/lang/String;)V", "a", "J", "contextCreatedTime", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "contextCreationReported", "Ljava/lang/String;", "getContextCreateCallType$annotations", "contextCreateCallType", "e", "isFirstViewCreate", "()Ljava/lang/String;", "f", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivCreationTracker {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static final AtomicBoolean f131766g = new AtomicBoolean(true);

    /* JADX INFO: renamed from: h */
    private static final AtomicBoolean f131767h = new AtomicBoolean(true);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long contextCreationStarted;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long contextCreatedTime = -1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicBoolean contextCreationReported = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String contextCreateCallType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AtomicBoolean isFirstViewCreate;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/core/DivCreationTracker$Companion;", "", "<init>", "()V", "", "a", "()J", "currentUptimeMillis", "INVALID_TIME", "J", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isColdContextCreate", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isColdViewCreate", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m120014a() {
            return SystemClock.uptimeMillis();
        }
    }

    public DivCreationTracker(long j3) {
        this.contextCreationStarted = j3;
        this.contextCreateCallType = f131766g.compareAndSet(true, false) ? "Cold" : "Cool";
        this.isFirstViewCreate = new AtomicBoolean(true);
    }

    /* JADX INFO: renamed from: c */
    private final void m120010c(HistogramReporter histogramReporter) {
        long j3 = this.contextCreatedTime;
        if (j3 < 0) {
            return;
        }
        HistogramReporter.m123207b(histogramReporter, "Div.Context.Create", j3 - this.contextCreationStarted, null, this.contextCreateCallType, null, 20, null);
        this.contextCreatedTime = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final String m120011a() {
        if (this.isFirstViewCreate.compareAndSet(true, false)) {
            return f131767h.compareAndSet(true, false) ? "Cold" : "Cool";
        }
        return "Warm";
    }

    /* JADX INFO: renamed from: b */
    public final void m120012b() {
        if (this.contextCreatedTime >= 0) {
            return;
        }
        this.contextCreatedTime = INSTANCE.m120014a();
    }

    /* JADX INFO: renamed from: d */
    public final void m120013d(long viewCreationStart, long viewCreationFinish, HistogramReporter histogramReporter, String viewCreateCallType) {
        Intrinsics.m151744j(histogramReporter, "histogramReporter");
        Intrinsics.m151744j(viewCreateCallType, "viewCreateCallType");
        if (viewCreationFinish < 0) {
            return;
        }
        HistogramReporter.m123207b(histogramReporter, "Div.View.Create", viewCreationFinish - viewCreationStart, null, viewCreateCallType, null, 20, null);
        if (this.contextCreationReported.compareAndSet(false, true)) {
            m120010c(histogramReporter);
        }
    }
}
