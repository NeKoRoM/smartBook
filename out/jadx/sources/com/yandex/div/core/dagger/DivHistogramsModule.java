package com.yandex.div.core.dagger;

import com.yandex.div.histogram.reporter.HistogramReporter;
import com.yandex.div.histogram.reporter.HistogramReporterDelegate;
import com.yandex.yatagan.Module;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/yandex/div/core/dagger/DivHistogramsModule;", "", "<init>", "()V", "Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "histogramReporterDelegate", "Lcom/yandex/div/histogram/reporter/HistogramReporter;", "a", "(Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;)Lcom/yandex/div/histogram/reporter/HistogramReporter;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Module
public final class DivHistogramsModule {

    /* JADX INFO: renamed from: a */
    public static final DivHistogramsModule f131875a = new DivHistogramsModule();

    private DivHistogramsModule() {
    }

    /* JADX INFO: renamed from: a */
    public final HistogramReporter m120218a(HistogramReporterDelegate histogramReporterDelegate) {
        Intrinsics.m151744j(histogramReporterDelegate, "histogramReporterDelegate");
        return DivHistogramsModuleKt.m120219a(histogramReporterDelegate);
    }
}
