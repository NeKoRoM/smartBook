package com.yandex.div.histogram.reporter;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.histogram.HistogramCallTypeProvider;
import com.yandex.div.histogram.HistogramRecordConfiguration;
import com.yandex.div.histogram.HistogramRecorder;
import com.yandex.div.histogram.TaskExecutor;
import com.yandex.div.histogram.util.HistogramUtils;
import java.util.concurrent.TimeUnit;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div/histogram/reporter/HistogramReporterDelegateImpl;", "Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "Ljavax/inject/Provider;", "Lcom/yandex/div/histogram/HistogramRecorder;", "histogramRecorder", "Lcom/yandex/div/histogram/HistogramCallTypeProvider;", "histogramCallTypeProvider", "Lcom/yandex/div/histogram/HistogramRecordConfiguration;", "histogramRecordConfig", "Lcom/yandex/div/histogram/TaskExecutor;", "taskExecutor", "<init>", "(Ljavax/inject/Provider;Lcom/yandex/div/histogram/HistogramCallTypeProvider;Lcom/yandex/div/histogram/HistogramRecordConfiguration;Ljavax/inject/Provider;)V", "", "histogramName", "", IronSourceConstants.EVENTS_DURATION, "forceCallType", "", "a", "(Ljava/lang/String;JLjava/lang/String;)V", "Ljavax/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/histogram/HistogramCallTypeProvider;", "c", "Lcom/yandex/div/histogram/HistogramRecordConfiguration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class HistogramReporterDelegateImpl implements HistogramReporterDelegate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Provider histogramRecorder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HistogramCallTypeProvider histogramCallTypeProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final HistogramRecordConfiguration histogramRecordConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider taskExecutor;

    public HistogramReporterDelegateImpl(Provider histogramRecorder, HistogramCallTypeProvider histogramCallTypeProvider, HistogramRecordConfiguration histogramRecordConfig, Provider taskExecutor) {
        Intrinsics.m151744j(histogramRecorder, "histogramRecorder");
        Intrinsics.m151744j(histogramCallTypeProvider, "histogramCallTypeProvider");
        Intrinsics.m151744j(histogramRecordConfig, "histogramRecordConfig");
        Intrinsics.m151744j(taskExecutor, "taskExecutor");
        this.histogramRecorder = histogramRecorder;
        this.histogramCallTypeProvider = histogramCallTypeProvider;
        this.histogramRecordConfig = histogramRecordConfig;
        this.taskExecutor = taskExecutor;
    }

    @Override // com.yandex.div.histogram.reporter.HistogramReporterDelegate
    /* JADX INFO: renamed from: a */
    public void mo123209a(final String histogramName, final long duration, String forceCallType) {
        Intrinsics.m151744j(histogramName, "histogramName");
        final String strM123169c = forceCallType == null ? this.histogramCallTypeProvider.m123169c(histogramName) : forceCallType;
        if (HistogramUtils.f135459a.m123211a(strM123169c, this.histogramRecordConfig)) {
            ((TaskExecutor) this.taskExecutor.get()).mo123137a(new Function0<Unit>() { // from class: com.yandex.div.histogram.reporter.HistogramReporterDelegateImpl$reportDuration$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168507invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168507invoke() {
                    ((HistogramRecorder) this.f135452g.histogramRecorder.get()).m123191b(histogramName + '.' + strM123169c, RangesKt.m151904e(duration, 1L), TimeUnit.MILLISECONDS);
                }
            });
        }
    }
}
