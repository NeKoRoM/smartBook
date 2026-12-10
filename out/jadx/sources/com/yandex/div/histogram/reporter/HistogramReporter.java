package com.yandex.div.histogram.reporter;

import androidx.annotation.AnyThread;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.yandex.div.histogram.HistogramFilter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@AnyThread
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div/histogram/reporter/HistogramReporter;", "", "Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "histogramReporterDelegate", "<init>", "(Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;)V", "", "histogramName", "", IronSourceConstants.EVENTS_DURATION, "componentName", "forceCallType", "Lcom/yandex/div/histogram/HistogramFilter;", "filter", "", "a", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/yandex/div/histogram/HistogramFilter;)V", "Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class HistogramReporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HistogramReporterDelegate histogramReporterDelegate;

    public HistogramReporter(HistogramReporterDelegate histogramReporterDelegate) {
        Intrinsics.m151744j(histogramReporterDelegate, "histogramReporterDelegate");
        this.histogramReporterDelegate = histogramReporterDelegate;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m123207b(HistogramReporter histogramReporter, String str, long j3, String str2, String str3, HistogramFilter histogramFilter, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportDuration");
        }
        histogramReporter.m123208a(str, j3, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? HistogramFilter.INSTANCE.m123189f() : histogramFilter);
    }

    /* JADX INFO: renamed from: a */
    public void m123208a(String histogramName, long duration, String componentName, String forceCallType, HistogramFilter filter) {
        Intrinsics.m151744j(histogramName, "histogramName");
        Intrinsics.m151744j(filter, "filter");
        if (filter.mo123183a(null)) {
            this.histogramReporterDelegate.mo123209a(histogramName, duration, forceCallType);
        }
        if (componentName != null) {
            String str = componentName + '.' + histogramName;
            if (filter.mo123183a(componentName)) {
                this.histogramReporterDelegate.mo123209a(str, duration, forceCallType);
            }
        }
    }
}
