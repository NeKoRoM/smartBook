package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes14.dex */
public class DefaultScheduler implements Scheduler {

    /* JADX INFO: renamed from: f */
    private static final Logger f73127f = Logger.getLogger(TransportRuntime.class.getName());

    /* JADX INFO: renamed from: a */
    private final WorkScheduler f73128a;

    /* JADX INFO: renamed from: b */
    private final Executor f73129b;

    /* JADX INFO: renamed from: c */
    private final BackendRegistry f73130c;

    /* JADX INFO: renamed from: d */
    private final EventStore f73131d;

    /* JADX INFO: renamed from: e */
    private final SynchronizationGuard f73132e;

    public DefaultScheduler(Executor executor, BackendRegistry backendRegistry, WorkScheduler workScheduler, EventStore eventStore, SynchronizationGuard synchronizationGuard) {
        this.f73129b = executor;
        this.f73130c = backendRegistry;
        this.f73128a = workScheduler;
        this.f73131d = eventStore;
        this.f73132e = synchronizationGuard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object m66911d(TransportContext transportContext, EventInternal eventInternal) {
        this.f73131d.mo67010Y1(transportContext, eventInternal);
        this.f73128a.mo66926b(transportContext, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m66912e(final TransportContext transportContext, TransportScheduleCallback transportScheduleCallback, EventInternal eventInternal) {
        try {
            TransportBackend transportBackend = this.f73130c.get(transportContext.mo66777b());
            if (transportBackend == null) {
                String str = String.format("Transport backend '%s' is not registered", transportContext.mo66777b());
                f73127f.warning(str);
                transportScheduleCallback.mo66595a(new IllegalArgumentException(str));
            } else {
                final EventInternal eventInternalMo66614a = transportBackend.mo66614a(eventInternal);
                this.f73132e.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: s.b
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return this.f194386a.m66911d(transportContext, eventInternalMo66614a);
                    }
                });
                transportScheduleCallback.mo66595a(null);
            }
        } catch (Exception e3) {
            f73127f.warning("Error scheduling event " + e3.getMessage());
            transportScheduleCallback.mo66595a(e3);
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.Scheduler
    /* JADX INFO: renamed from: a */
    public void mo66913a(final TransportContext transportContext, final EventInternal eventInternal, final TransportScheduleCallback transportScheduleCallback) {
        this.f73129b.execute(new Runnable() { // from class: s.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f194382b.m66912e(transportContext, transportScheduleCallback, eventInternal);
            }
        });
    }
}
