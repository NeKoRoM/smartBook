package com.yandex.div.core.dagger;

import com.yandex.div.histogram.DivParsingHistogramReporter;
import com.yandex.div.histogram.DivParsingHistogramReporterImpl;
import com.yandex.div.histogram.HistogramConfiguration;
import com.yandex.div.histogram.reporter.HistogramReporter;
import com.yandex.div.histogram.reporter.HistogramReporterDelegate;
import com.yandex.div.internal.util.DoubleCheckProvider;
import com.yandex.yatagan.Module;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/core/dagger/DivKitHistogramsModule;", "", "<init>", "()V", "Lcom/yandex/div/histogram/HistogramConfiguration;", "histogramConfiguration", "Ljavax/inject/Provider;", "Ljava/util/concurrent/ExecutorService;", "executorService", "Ljava/util/concurrent/Executor;", "c", "(Lcom/yandex/div/histogram/HistogramConfiguration;Ljavax/inject/Provider;)Ljavax/inject/Provider;", "Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "histogramReporterDelegate", "Lcom/yandex/div/histogram/reporter/HistogramReporter;", "g", "(Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;)Ljavax/inject/Provider;", "Lcom/yandex/div/histogram/DivParsingHistogramReporter;", "f", "(Lcom/yandex/div/histogram/HistogramConfiguration;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/yandex/div/histogram/DivParsingHistogramReporter;", "Lcom/yandex/div/histogram/HistogramRecorder;", "histogramRecorderProvider", "Lcom/yandex/div/histogram/HistogramColdTypeChecker;", "histogramColdTypeCheckerProvider", "h", "(Lcom/yandex/div/histogram/HistogramConfiguration;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/yandex/div/histogram/reporter/HistogramReporterDelegate;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Module
public final class DivKitHistogramsModule {

    /* JADX INFO: renamed from: a */
    public static final DivKitHistogramsModule f131876a = new DivKitHistogramsModule();

    private DivKitHistogramsModule() {
    }

    /* JADX INFO: renamed from: c */
    private final Provider m120228c(HistogramConfiguration histogramConfiguration, Provider executorService) {
        if (!histogramConfiguration.getIsSizeRecordingEnabled()) {
            return new Provider() { // from class: com.yandex.div.core.dagger.b
                @Override // javax.inject.Provider
                public final Object get() {
                    return DivKitHistogramsModule.m120229d();
                }
            };
        }
        Intrinsics.m151742h(executorService, "null cannot be cast to non-null type javax.inject.Provider<java.util.concurrent.Executor>");
        return executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Executor m120229d() {
        return new Executor() { // from class: com.yandex.div.core.dagger.c
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DivKitHistogramsModule.m120230e(runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m120230e(Runnable runnable) {
    }

    /* JADX INFO: renamed from: g */
    private final Provider m120231g(final HistogramReporterDelegate histogramReporterDelegate) {
        return new DoubleCheckProvider(new Function0<HistogramReporter>() { // from class: com.yandex.div.core.dagger.DivKitHistogramsModule$provideHistogramReporter$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HistogramReporter invoke() {
                return DivHistogramsModuleKt.m120219a(histogramReporterDelegate);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final DivParsingHistogramReporter m120232f(HistogramConfiguration histogramConfiguration, Provider histogramReporterDelegate, Provider executorService) {
        Intrinsics.m151744j(histogramConfiguration, "histogramConfiguration");
        Intrinsics.m151744j(histogramReporterDelegate, "histogramReporterDelegate");
        Intrinsics.m151744j(executorService, "executorService");
        if (!histogramConfiguration.getIsReportingEnabled()) {
            return DivParsingHistogramReporter.INSTANCE.m123161a();
        }
        Provider providerM120228c = m120228c(histogramConfiguration, executorService);
        Object obj = histogramReporterDelegate.get();
        Intrinsics.m151743i(obj, "histogramReporterDelegate.get()");
        return new DivParsingHistogramReporterImpl(new DivKitHistogramsModule$provideDivParsingHistogramReporter$1(m120231g((HistogramReporterDelegate) obj)), new DivKitHistogramsModule$provideDivParsingHistogramReporter$2(providerM120228c));
    }

    /* JADX INFO: renamed from: h */
    public final HistogramReporterDelegate m120233h(HistogramConfiguration histogramConfiguration, Provider histogramRecorderProvider, Provider histogramColdTypeCheckerProvider) {
        Intrinsics.m151744j(histogramConfiguration, "histogramConfiguration");
        Intrinsics.m151744j(histogramRecorderProvider, "histogramRecorderProvider");
        Intrinsics.m151744j(histogramColdTypeCheckerProvider, "histogramColdTypeCheckerProvider");
        return histogramConfiguration.getIsReportingEnabled() ? DivHistogramsModuleKt.m120220b(histogramConfiguration, histogramRecorderProvider, histogramColdTypeCheckerProvider) : HistogramReporterDelegate.NoOp.f135447a;
    }
}
