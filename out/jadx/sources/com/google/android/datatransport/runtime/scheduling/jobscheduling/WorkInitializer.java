package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes14.dex */
public class WorkInitializer {

    /* JADX INFO: renamed from: a */
    private final Executor f73183a;

    /* JADX INFO: renamed from: b */
    private final EventStore f73184b;

    /* JADX INFO: renamed from: c */
    private final WorkScheduler f73185c;

    /* JADX INFO: renamed from: d */
    private final SynchronizationGuard f73186d;

    WorkInitializer(Executor executor, EventStore eventStore, WorkScheduler workScheduler, SynchronizationGuard synchronizationGuard) {
        this.f73183a = executor;
        this.f73184b = eventStore;
        this.f73185c = workScheduler;
        this.f73186d = synchronizationGuard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object m66982d() {
        Iterator it = this.f73184b.mo67009Y0().iterator();
        while (it.hasNext()) {
            this.f73185c.mo66926b((TransportContext) it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m66983e() {
        this.f73186d.mo67104d(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.o
            @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
            public final Object execute() {
                return this.f73219a.m66982d();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m66984c() {
        this.f73183a.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f73218b.m66983e();
            }
        });
    }
}
