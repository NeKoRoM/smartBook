package com.yandex.div.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.android.beacon.SendBeaconConfiguration;
import com.yandex.div.core.dagger.ExternalOptional;
import com.yandex.div.histogram.CpuUsageHistogramReporter;
import com.yandex.div.histogram.HistogramBridge;
import com.yandex.div.histogram.HistogramConfiguration;
import com.yandex.div.histogram.HistogramRecordConfiguration;
import com.yandex.div.histogram.HistogramRecorder;
import com.yandex.div.storage.DivStorageComponent;
import com.yandex.yatagan.Module;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001!B?\b\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/core/DivKitConfiguration;", "", "Ljavax/inject/Provider;", "Lcom/yandex/android/beacon/SendBeaconConfiguration;", "sendBeaconConfiguration", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lcom/yandex/div/histogram/HistogramConfiguration;", "histogramConfiguration", "Lcom/yandex/div/storage/DivStorageComponent;", "divStorageComponent", "<init>", "(Ljavax/inject/Provider;Ljava/util/concurrent/ExecutorService;Ljavax/inject/Provider;Ljavax/inject/Provider;)V", "g", "()Lcom/yandex/android/beacon/SendBeaconConfiguration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/concurrent/ExecutorService;", "Lcom/yandex/div/histogram/HistogramRecordConfiguration;", "e", "()Lcom/yandex/div/histogram/HistogramRecordConfiguration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/yandex/div/histogram/HistogramConfiguration;", "Lcom/yandex/div/histogram/HistogramRecorder;", "f", "()Lcom/yandex/div/histogram/HistogramRecorder;", "Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", "a", "()Lcom/yandex/div/histogram/CpuUsageHistogramReporter;", "Lcom/yandex/div/core/dagger/ExternalOptional;", "c", "()Lcom/yandex/div/core/dagger/ExternalOptional;", "Ljavax/inject/Provider;", "Ljava/util/concurrent/ExecutorService;", "Builder", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@Module
public final class DivKitConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Provider sendBeaconConfiguration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ExecutorService executorService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider histogramConfiguration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider divStorageComponent;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\rR$\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/core/DivKitConfiguration$Builder;", "", "<init>", "()V", "Lcom/yandex/div/core/DivKitConfiguration;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/core/DivKitConfiguration;", "Ljavax/inject/Provider;", "Lcom/yandex/android/beacon/SendBeaconConfiguration;", "a", "Ljavax/inject/Provider;", "sendBeaconConfiguration", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lcom/yandex/div/histogram/HistogramConfiguration;", "kotlin.jvm.PlatformType", "c", "histogramConfiguration", "Lcom/yandex/div/storage/DivStorageComponent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "divStorageComponent", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Provider sendBeaconConfiguration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private ExecutorService executorService;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Provider histogramConfiguration = new Provider() { // from class: com.yandex.div.core.h
            @Override // javax.inject.Provider
            public final Object get() {
                return DivKitConfiguration.Builder.m120035c();
            }
        };

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private Provider divStorageComponent;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final HistogramConfiguration m120035c() {
            return HistogramConfiguration.f135416b;
        }

        /* JADX INFO: renamed from: b */
        public final DivKitConfiguration m120036b() {
            Provider provider = this.sendBeaconConfiguration;
            ExecutorService executorServiceNewSingleThreadExecutor = this.executorService;
            if (executorServiceNewSingleThreadExecutor == null) {
                executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            }
            ExecutorService executorService = executorServiceNewSingleThreadExecutor;
            Intrinsics.m151743i(executorService, "executorService ?: Execu…newSingleThreadExecutor()");
            return new DivKitConfiguration(provider, executorService, this.histogramConfiguration, this.divStorageComponent, null);
        }
    }

    private DivKitConfiguration(Provider provider, ExecutorService executorService, Provider provider2, Provider provider3) {
        this.sendBeaconConfiguration = provider;
        this.executorService = executorService;
        this.histogramConfiguration = provider2;
        this.divStorageComponent = provider3;
    }

    public /* synthetic */ DivKitConfiguration(Provider provider, ExecutorService executorService, Provider provider2, Provider provider3, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, executorService, provider2, provider3);
    }

    /* JADX INFO: renamed from: a */
    public final CpuUsageHistogramReporter m120027a() {
        Object obj = ((HistogramConfiguration) this.histogramConfiguration.get()).getCpuUsageHistogramReporter().get();
        Intrinsics.m151743i(obj, "histogramConfiguration.g…geHistogramReporter.get()");
        return (CpuUsageHistogramReporter) obj;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ExecutorService getExecutorService() {
        return this.executorService;
    }

    /* JADX INFO: renamed from: c */
    public final ExternalOptional m120029c() {
        ExternalOptional.Companion companion = ExternalOptional.INSTANCE;
        Provider provider = this.divStorageComponent;
        return companion.m120247c(provider != null ? (DivStorageComponent) provider.get() : null);
    }

    /* JADX INFO: renamed from: d */
    public final HistogramConfiguration m120030d() {
        Object obj = this.histogramConfiguration.get();
        Intrinsics.m151743i(obj, "histogramConfiguration.get()");
        return (HistogramConfiguration) obj;
    }

    /* JADX INFO: renamed from: e */
    public final HistogramRecordConfiguration m120031e() {
        Object obj = this.histogramConfiguration.get();
        Intrinsics.m151743i(obj, "histogramConfiguration.get()");
        return (HistogramRecordConfiguration) obj;
    }

    /* JADX INFO: renamed from: f */
    public final HistogramRecorder m120032f() {
        return new HistogramRecorder((HistogramBridge) ((HistogramConfiguration) this.histogramConfiguration.get()).getHistogramBridge().get());
    }

    /* JADX INFO: renamed from: g */
    public final SendBeaconConfiguration m120033g() {
        Provider provider = this.sendBeaconConfiguration;
        if (provider != null) {
            return (SendBeaconConfiguration) provider.get();
        }
        return null;
    }
}
