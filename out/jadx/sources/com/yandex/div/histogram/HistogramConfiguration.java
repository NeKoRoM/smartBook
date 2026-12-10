package com.yandex.div.histogram;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.annotations.PublicApi;
import com.yandex.div.internal.util.DoubleCheckProvider;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
@PublicApi
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u000b2\u00020\u0001:\u0002\u0011\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramConfiguration;", "Lcom/yandex/div/histogram/HistogramRecordConfiguration;", "Ljavax/inject/Provider;", "Lcom/yandex/div/histogram/HistogramBridge;", "g", "()Ljavax/inject/Provider;", "histogramBridge", "Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "cpuUsageHistogramReporter", "", "a", "()Z", "isReportingEnabled", "Lcom/yandex/div/histogram/TaskExecutor;", "h", "taskExecutorProvider", "Companion", "DefaultHistogramConfiguration", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface HistogramConfiguration extends HistogramRecordConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f135417a;

    /* JADX INFO: renamed from: b */
    public static final HistogramConfiguration f135416b = new DefaultHistogramConfiguration();

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramConfiguration$Companion;", "", "()V", "DEFAULT", "Lcom/yandex/div/histogram/HistogramConfiguration;", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f135417a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0006\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001b\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\f\u0010\u0013R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u0018\u0010\tR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0007\u001a\u0004\b\u0015\u0010\t¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/histogram/HistogramConfiguration$DefaultHistogramConfiguration;", "Lcom/yandex/div/histogram/HistogramConfiguration;", "<init>", "()V", "Ljavax/inject/Provider;", "Lcom/yandex/div/histogram/HistogramBridge;", "c", "Ljavax/inject/Provider;", "g", "()Ljavax/inject/Provider;", "histogramBridge", "Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "cpuUsageHistogramReporter", "", "e", "Z", "a", "()Z", "isReportingEnabled", "f", "isColdRecordingEnabled", "isCoolRecordingEnabled", "h", "i", "isWarmRecordingEnabled", "isSizeRecordingEnabled", "Lcom/yandex/div/histogram/TaskExecutor;", "j", "taskExecutorProvider", "Lcom/yandex/div/histogram/RenderConfiguration;", CampaignEx.JSON_KEY_AD_K, "renderConfiguration", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class DefaultHistogramConfiguration implements HistogramConfiguration {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final boolean isReportingEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final boolean isColdRecordingEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean isCoolRecordingEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final boolean isWarmRecordingEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final boolean isSizeRecordingEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Provider histogramBridge = new DoubleCheckProvider(C19018xff39cbd7.f135428b);

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Provider cpuUsageHistogramReporter = new DoubleCheckProvider(new Function0<CpuUsageHistogramReporter>() { // from class: com.yandex.div.histogram.HistogramConfiguration$DefaultHistogramConfiguration$cpuUsageHistogramReporter$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CpuUsageHistogramReporter invoke() {
                return new CpuUsageHistogramReporter.NoOp();
            }
        });

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final Provider taskExecutorProvider = new DoubleCheckProvider(C19020xf4af9b79.f135430b);

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private final Provider renderConfiguration = new DoubleCheckProvider(C19019xd0fa058a.f135429b);

        @Override // com.yandex.div.histogram.HistogramConfiguration
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getIsReportingEnabled() {
            return this.isReportingEnabled;
        }

        @Override // com.yandex.div.histogram.HistogramConfiguration
        /* JADX INFO: renamed from: b, reason: from getter */
        public Provider getCpuUsageHistogramReporter() {
            return this.cpuUsageHistogramReporter;
        }

        @Override // com.yandex.div.histogram.HistogramRecordConfiguration
        /* JADX INFO: renamed from: c, reason: from getter */
        public boolean getIsCoolRecordingEnabled() {
            return this.isCoolRecordingEnabled;
        }

        @Override // com.yandex.div.histogram.HistogramRecordConfiguration
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsSizeRecordingEnabled() {
            return this.isSizeRecordingEnabled;
        }

        @Override // com.yandex.div.histogram.HistogramRecordConfiguration
        /* JADX INFO: renamed from: e, reason: from getter */
        public boolean getIsColdRecordingEnabled() {
            return this.isColdRecordingEnabled;
        }

        @Override // com.yandex.div.histogram.HistogramRecordConfiguration
        /* JADX INFO: renamed from: f, reason: from getter */
        public Provider getRenderConfiguration() {
            return this.renderConfiguration;
        }

        @Override // com.yandex.div.histogram.HistogramConfiguration
        /* JADX INFO: renamed from: g, reason: from getter */
        public Provider getHistogramBridge() {
            return this.histogramBridge;
        }

        @Override // com.yandex.div.histogram.HistogramConfiguration
        /* JADX INFO: renamed from: h, reason: from getter */
        public Provider getTaskExecutorProvider() {
            return this.taskExecutorProvider;
        }

        @Override // com.yandex.div.histogram.HistogramRecordConfiguration
        /* JADX INFO: renamed from: i, reason: from getter */
        public boolean getIsWarmRecordingEnabled() {
            return this.isWarmRecordingEnabled;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean getIsReportingEnabled();

    /* JADX INFO: renamed from: b */
    Provider getCpuUsageHistogramReporter();

    /* JADX INFO: renamed from: g */
    Provider getHistogramBridge();

    /* JADX INFO: renamed from: h */
    Provider getTaskExecutorProvider();
}
