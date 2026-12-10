package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.PersistedEvent;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes11.dex */
public class Uploader {

    /* JADX INFO: renamed from: a */
    private final Context f73165a;

    /* JADX INFO: renamed from: b */
    private final BackendRegistry f73166b;

    /* JADX INFO: renamed from: c */
    private final EventStore f73167c;

    /* JADX INFO: renamed from: d */
    private final WorkScheduler f73168d;

    /* JADX INFO: renamed from: e */
    private final Executor f73169e;

    /* JADX INFO: renamed from: f */
    private final SynchronizationGuard f73170f;

    /* JADX INFO: renamed from: g */
    private final Clock f73171g;

    /* JADX INFO: renamed from: h */
    private final Clock f73172h;

    /* JADX INFO: renamed from: i */
    private final ClientHealthMetricsStore f73173i;

    public Uploader(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, Clock clock, Clock clock2, ClientHealthMetricsStore clientHealthMetricsStore) {
        this.f73165a = context;
        this.f73166b = backendRegistry;
        this.f73167c = eventStore;
        this.f73168d = workScheduler;
        this.f73169e = executor;
        this.f73170f = synchronizationGuard;
        this.f73171g = clock;
        this.f73172h = clock2;
        this.f73173i = clientHealthMetricsStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ Boolean m66964l(TransportContext transportContext) {
        return Boolean.valueOf(this.f73167c.mo67012p1(transportContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ Iterable m66965m(TransportContext transportContext) {
        return this.f73167c.mo67005D1(transportContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object m66966n(Iterable iterable, TransportContext transportContext, long j3) {
        this.f73167c.mo67013q1(iterable);
        this.f73167c.mo67008R(transportContext, this.f73171g.mo67133a() + j3);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object m66967o(Iterable iterable) {
        this.f73167c.mo67007O0(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object m66968p() {
        this.f73173i.mo67002a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object m66969q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f73173i.mo67004c(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object m66970r(TransportContext transportContext, long j3) {
        this.f73167c.mo67008R(transportContext, this.f73171g.mo67133a() + j3);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object m66971s(TransportContext transportContext, int i3) {
        this.f73168d.mo66926b(transportContext, i3 + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m66972t(final TransportContext transportContext, final int i3, Runnable runnable) {
        try {
            try {
                SynchronizationGuard synchronizationGuard = this.f73170f;
                final EventStore eventStore = this.f73167c;
                Objects.requireNonNull(eventStore);
                synchronizationGuard.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.e
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return Integer.valueOf(eventStore.mo67006M());
                    }
                });
                if (m66974k()) {
                    m66975u(transportContext, i3);
                } else {
                    this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.f
                        @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                        public final Object execute() {
                            return this.f73199a.m66971s(transportContext, i3);
                        }
                    });
                }
            } catch (SynchronizationException unused) {
                this.f73168d.mo66926b(transportContext, i3 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: j */
    public EventInternal m66973j(TransportBackend transportBackend) {
        SynchronizationGuard synchronizationGuard = this.f73170f;
        final ClientHealthMetricsStore clientHealthMetricsStore = this.f73173i;
        Objects.requireNonNull(clientHealthMetricsStore);
        return transportBackend.mo66614a(EventInternal.m66792a().mo66759i(this.f73171g.mo67133a()).mo66765o(this.f73172h.mo67133a()).mo66764n("GDT_CLIENT_METRICS").mo66758h(new EncodedPayload(Encoding.m66585b("proto"), ((ClientMetrics) synchronizationGuard.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.d
            @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
            public final Object execute() {
                return clientHealthMetricsStore.mo67003b();
            }
        })).m66867f())).mo66754d());
    }

    /* JADX INFO: renamed from: k */
    boolean m66974k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f73165a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: u */
    public BackendResponse m66975u(final TransportContext transportContext, int i3) {
        BackendResponse backendResponseMo66615b;
        TransportBackend transportBackend = this.f73166b.get(transportContext.mo66777b());
        long jMax = 0;
        BackendResponse backendResponseM66841e = BackendResponse.m66841e(0L);
        while (true) {
            final long j3 = jMax;
            while (true) {
                if (!((Boolean) this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.g
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return this.f73202a.m66964l(transportContext);
                    }
                })).booleanValue()) {
                    this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.m
                        @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                        public final Object execute() {
                            return this.f73215a.m66970r(transportContext, j3);
                        }
                    });
                    return backendResponseM66841e;
                }
                final Iterable iterable = (Iterable) this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.h
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return this.f73204a.m66965m(transportContext);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return backendResponseM66841e;
                }
                if (transportBackend == null) {
                    Logging.m66902b("Uploader", "Unknown backend for %s, deleting event batch for it...", transportContext);
                    backendResponseMo66615b = BackendResponse.m66839a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((PersistedEvent) it.next()).mo66999b());
                    }
                    if (transportContext.m66812e()) {
                        arrayList.add(m66973j(transportBackend));
                    }
                    backendResponseMo66615b = transportBackend.mo66615b(BackendRequest.m66838a().mo66830b(arrayList).mo66831c(transportContext.mo66778c()).mo66829a());
                }
                backendResponseM66841e = backendResponseMo66615b;
                if (backendResponseM66841e.mo66833c() == BackendResponse.Status.TRANSIENT_ERROR) {
                    this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.i
                        @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                        public final Object execute() {
                            return this.f73206a.m66966n(iterable, transportContext, j3);
                        }
                    });
                    this.f73168d.mo66925a(transportContext, i3 + 1, true);
                    return backendResponseM66841e;
                }
                this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.j
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return this.f73210a.m66967o(iterable);
                    }
                });
                if (backendResponseM66841e.mo66833c() == BackendResponse.Status.OK) {
                    break;
                }
                if (backendResponseM66841e.mo66833c() == BackendResponse.Status.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String strMo66752n = ((PersistedEvent) it2.next()).mo66999b().mo66752n();
                        if (map.containsKey(strMo66752n)) {
                            map.put(strMo66752n, Integer.valueOf(((Integer) map.get(strMo66752n)).intValue() + 1));
                        } else {
                            map.put(strMo66752n, 1);
                        }
                    }
                    this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.l
                        @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                        public final Object execute() {
                            return this.f73213a.m66969q(map);
                        }
                    });
                }
            }
            jMax = Math.max(j3, backendResponseM66841e.mo66832b());
            if (transportContext.m66812e()) {
                this.f73170f.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.k
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return this.f73212a.m66968p();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public void m66976v(final TransportContext transportContext, final int i3, final Runnable runnable) {
        this.f73169e.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f73193b.m66972t(transportContext, i3, runnable);
            }
        });
    }
}
