package com.google.firebase.perf.session.gauges;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import com.google.firebase.perf.config.ConfigResolver;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.p201v1.AndroidMemoryReading;
import com.google.firebase.perf.p201v1.ApplicationProcessState;
import com.google.firebase.perf.p201v1.CpuMetricReading;
import com.google.firebase.perf.p201v1.GaugeMetadata;
import com.google.firebase.perf.p201v1.GaugeMetric;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.transport.TransportManager;
import com.google.firebase.perf.util.Timer;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes14.dex */
@Keep
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private ApplicationProcessState applicationProcessState;
    private final ConfigResolver configResolver;
    private final Lazy<CpuGaugeCollector> cpuGaugeCollector;

    @Nullable
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final Lazy<ScheduledExecutorService> gaugeManagerExecutor;

    @Nullable
    private GaugeMetadataManager gaugeMetadataManager;
    private final Lazy<MemoryGaugeCollector> memoryGaugeCollector;

    @Nullable
    private String sessionId;
    private final TransportManager transportManager;
    private static final AndroidLogger logger = AndroidLogger.m85770e();
    private static final GaugeManager instance = new GaugeManager();

    /* JADX INFO: renamed from: com.google.firebase.perf.session.gauges.GaugeManager$1 */
    static /* synthetic */ class C121371 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f91598a;

        static {
            int[] iArr = new int[ApplicationProcessState.values().length];
            f91598a = iArr;
            try {
                iArr[ApplicationProcessState.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91598a[ApplicationProcessState.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    private GaugeManager() {
        this(new Lazy(new Provider() { // from class: com.google.firebase.perf.session.gauges.e
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return Executors.newSingleThreadScheduledExecutor();
            }
        }), TransportManager.m86041k(), ConfigResolver.m85639g(), null, new Lazy(new Provider() { // from class: com.google.firebase.perf.session.gauges.f
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return GaugeManager.lambda$new$0();
            }
        }), new Lazy(new Provider() { // from class: com.google.firebase.perf.session.gauges.g
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return GaugeManager.lambda$new$1();
            }
        }));
    }

    @VisibleForTesting
    GaugeManager(Lazy<ScheduledExecutorService> lazy, TransportManager transportManager, ConfigResolver configResolver, GaugeMetadataManager gaugeMetadataManager, Lazy<CpuGaugeCollector> lazy2, Lazy<MemoryGaugeCollector> lazy3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = lazy;
        this.transportManager = transportManager;
        this.configResolver = configResolver;
        this.gaugeMetadataManager = gaugeMetadataManager;
        this.cpuGaugeCollector = lazy2;
        this.memoryGaugeCollector = lazy3;
    }

    private static void collectGaugeMetricOnce(CpuGaugeCollector cpuGaugeCollector, MemoryGaugeCollector memoryGaugeCollector, Timer timer) {
        cpuGaugeCollector.m85985c(timer);
        memoryGaugeCollector.m86004c(timer);
    }

    private long getCpuGaugeCollectionFrequencyMs(ApplicationProcessState applicationProcessState) {
        long jM85669y;
        int i3 = C121371.f91598a[applicationProcessState.ordinal()];
        if (i3 != 1) {
            jM85669y = i3 != 2 ? -1L : this.configResolver.m85670z();
        } else {
            jM85669y = this.configResolver.m85669y();
        }
        if (CpuGaugeCollector.m85979f(jM85669y)) {
            return -1L;
        }
        return jM85669y;
    }

    private GaugeMetadata getGaugeMetadata() {
        return GaugeMetadata.m86167m().m86172h(this.gaugeMetadataManager.m85992a()).m86173i(this.gaugeMetadataManager.m85993b()).m86174l(this.gaugeMetadataManager.m85994c()).build();
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    private long getMemoryGaugeCollectionFrequencyMs(ApplicationProcessState applicationProcessState) {
        long jM85650B;
        int i3 = C121371.f91598a[applicationProcessState.ordinal()];
        if (i3 != 1) {
            jM85650B = i3 != 2 ? -1L : this.configResolver.m85651C();
        } else {
            jM85650B = this.configResolver.m85650B();
        }
        if (MemoryGaugeCollector.m85998e(jM85650B)) {
            return -1L;
        }
        return jM85650B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CpuGaugeCollector lambda$new$0() {
        return new CpuGaugeCollector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MemoryGaugeCollector lambda$new$1() {
        return new MemoryGaugeCollector();
    }

    private boolean startCollectingCpuMetrics(long j3, Timer timer) {
        if (j3 == -1) {
            logger.m85771a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        ((CpuGaugeCollector) this.cpuGaugeCollector.get()).m85986k(j3, timer);
        return true;
    }

    private long startCollectingGauges(ApplicationProcessState applicationProcessState, Timer timer) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(applicationProcessState);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, timer)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(applicationProcessState);
        if (startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, timer)) {
            return cpuGaugeCollectionFrequencyMs == -1 ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs);
        }
        return cpuGaugeCollectionFrequencyMs;
    }

    private boolean startCollectingMemoryMetrics(long j3, Timer timer) {
        if (j3 == -1) {
            logger.m85771a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        ((MemoryGaugeCollector) this.memoryGaugeCollector.get()).m86005j(j3, timer);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncFlush, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$stopCollectingGauges$3(String str, ApplicationProcessState applicationProcessState) {
        GaugeMetric.Builder builderM86185u = GaugeMetric.m86185u();
        while (!((CpuGaugeCollector) this.cpuGaugeCollector.get()).f91592a.isEmpty()) {
            builderM86185u.m86193i((CpuMetricReading) ((CpuGaugeCollector) this.cpuGaugeCollector.get()).f91592a.poll());
        }
        while (!((MemoryGaugeCollector) this.memoryGaugeCollector.get()).f91606b.isEmpty()) {
            builderM86185u.m86192h((AndroidMemoryReading) ((MemoryGaugeCollector) this.memoryGaugeCollector.get()).f91606b.poll());
        }
        builderM86185u.m86195m(str);
        this.transportManager.m86055A(builderM86185u.build(), applicationProcessState);
    }

    public void collectGaugeMetricOnce(Timer timer) {
        collectGaugeMetricOnce((CpuGaugeCollector) this.cpuGaugeCollector.get(), (MemoryGaugeCollector) this.memoryGaugeCollector.get(), timer);
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new GaugeMetadataManager(context);
    }

    public boolean logGaugeMetadata(String str, ApplicationProcessState applicationProcessState) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        this.transportManager.m86055A(GaugeMetric.m86185u().m86195m(str).m86194l(getGaugeMetadata()).build(), applicationProcessState);
        return true;
    }

    public void startCollectingGauges(PerfSession perfSession, final ApplicationProcessState applicationProcessState) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(applicationProcessState, perfSession.m85966f());
        if (jStartCollectingGauges == -1) {
            logger.m85779j("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        final String strM85970j = perfSession.m85970j();
        this.sessionId = strM85970j;
        this.applicationProcessState = applicationProcessState;
        try {
            long j3 = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f91617b.lambda$startCollectingGauges$2(strM85970j, applicationProcessState);
                }
            }, j3, j3, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e3) {
            logger.m85779j("Unable to start collecting Gauges: " + e3.getMessage());
        }
    }

    public void stopCollectingGauges() {
        final String str = this.sessionId;
        if (str == null) {
            return;
        }
        final ApplicationProcessState applicationProcessState = this.applicationProcessState;
        ((CpuGaugeCollector) this.cpuGaugeCollector.get()).m85987l();
        ((MemoryGaugeCollector) this.memoryGaugeCollector.get()).m86006k();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ((ScheduledExecutorService) this.gaugeManagerExecutor.get()).schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f91614b.lambda$stopCollectingGauges$3(str, applicationProcessState);
            }
        }, 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = ApplicationProcessState.APPLICATION_PROCESS_STATE_UNKNOWN;
    }
}
