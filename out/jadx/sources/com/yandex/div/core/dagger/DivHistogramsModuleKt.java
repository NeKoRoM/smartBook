package com.yandex.div.core.dagger;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.histogram.HistogramCallTypeProvider;
import com.yandex.div.histogram.HistogramConfiguration;
import com.yandex.div.histogram.reporter.HistogramReporter;
import com.yandex.div.histogram.reporter.HistogramReporterDelegate;
import com.yandex.div.histogram.reporter.HistogramReporterDelegateImpl;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\f\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "histogramReporterDelegate", "Lcom/yandex/div/histogram/reporter/HistogramReporter;", "a", "(Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;)Lcom/yandex/div/histogram/reporter/HistogramReporter;", "Lcom/yandex/div/histogram/HistogramConfiguration;", "histogramConfiguration", "Ljavax/inject/Provider;", "Lcom/yandex/div/histogram/HistogramRecorder;", "histogramRecorderProvider", "Lcom/yandex/div/histogram/HistogramColdTypeChecker;", "histogramColdTypeChecker", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/histogram/HistogramConfiguration;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DivHistogramsModuleKt {
    /* JADX INFO: renamed from: a */
    public static final HistogramReporter m120219a(HistogramReporterDelegate histogramReporterDelegate) {
        Intrinsics.m151744j(histogramReporterDelegate, "histogramReporterDelegate");
        return new HistogramReporter(histogramReporterDelegate);
    }

    /* JADX INFO: renamed from: b */
    public static final HistogramReporterDelegate m120220b(HistogramConfiguration histogramConfiguration, Provider histogramRecorderProvider, Provider histogramColdTypeChecker) {
        Intrinsics.m151744j(histogramConfiguration, "histogramConfiguration");
        Intrinsics.m151744j(histogramRecorderProvider, "histogramRecorderProvider");
        Intrinsics.m151744j(histogramColdTypeChecker, "histogramColdTypeChecker");
        return !histogramConfiguration.getIsReportingEnabled() ? HistogramReporterDelegate.NoOp.f135447a : new HistogramReporterDelegateImpl(histogramRecorderProvider, new HistogramCallTypeProvider(new C18865x32dae935(histogramColdTypeChecker)), histogramConfiguration, histogramConfiguration.getTaskExecutorProvider());
    }
}
