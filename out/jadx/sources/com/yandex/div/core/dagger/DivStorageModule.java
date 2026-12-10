package com.yandex.div.core.dagger;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.histogram.DivParsingHistogramReporter;
import com.yandex.div.histogram.reporter.HistogramReporterDelegate;
import com.yandex.div.storage.DivStorageComponent;
import com.yandex.yatagan.Module;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u00020\u00052\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/dagger/DivStorageModule;", "", "<init>", "()V", "Lcom/yandex/div/core/dagger/ExternalOptional;", "Lcom/yandex/div/storage/DivStorageComponent;", "externalDivStorageComponent", "Landroid/content/Context;", "context", "Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "histogramReporterDelegate", "Lcom/yandex/div/histogram/DivParsingHistogramReporter;", "parsingHistogramReporter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/core/dagger/ExternalOptional;Landroid/content/Context;Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;Lcom/yandex/div/histogram/DivParsingHistogramReporter;)Lcom/yandex/div/storage/DivStorageComponent;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Module
public final class DivStorageModule {

    /* JADX INFO: renamed from: a */
    public static final DivStorageModule f131879a = new DivStorageModule();

    private DivStorageModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final DivParsingHistogramReporter m120240c(DivParsingHistogramReporter parsingHistogramReporter) {
        Intrinsics.m151744j(parsingHistogramReporter, "$parsingHistogramReporter");
        return parsingHistogramReporter;
    }

    /* JADX INFO: renamed from: b */
    public final DivStorageComponent m120241b(ExternalOptional externalDivStorageComponent, Context context, HistogramReporterDelegate histogramReporterDelegate, final DivParsingHistogramReporter parsingHistogramReporter) {
        Intrinsics.m151744j(externalDivStorageComponent, "externalDivStorageComponent");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(histogramReporterDelegate, "histogramReporterDelegate");
        Intrinsics.m151744j(parsingHistogramReporter, "parsingHistogramReporter");
        return externalDivStorageComponent.getOptional().m143678c() ? (DivStorageComponent) externalDivStorageComponent.getOptional().m143677b() : DivStorageComponent.Companion.m124271c(DivStorageComponent.INSTANCE, context, histogramReporterDelegate, null, null, null, new Provider() { // from class: com.yandex.div.core.dagger.d
            @Override // javax.inject.Provider
            public final Object get() {
                return DivStorageModule.m120240c(parsingHistogramReporter);
            }
        }, null, 92, null);
    }
}
