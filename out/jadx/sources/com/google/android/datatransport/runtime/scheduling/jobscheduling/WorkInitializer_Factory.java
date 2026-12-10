package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class WorkInitializer_Factory implements Factory<WorkInitializer> {

    /* JADX INFO: renamed from: a */
    private final Provider f73187a;

    /* JADX INFO: renamed from: b */
    private final Provider f73188b;

    /* JADX INFO: renamed from: c */
    private final Provider f73189c;

    /* JADX INFO: renamed from: d */
    private final Provider f73190d;

    public WorkInitializer_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f73187a = provider;
        this.f73188b = provider2;
        this.f73189c = provider3;
        this.f73190d = provider4;
    }

    /* JADX INFO: renamed from: a */
    public static WorkInitializer_Factory m66985a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WorkInitializer_Factory(provider, provider2, provider3, provider4);
    }

    /* JADX INFO: renamed from: c */
    public static WorkInitializer m66986c(Executor executor, EventStore eventStore, WorkScheduler workScheduler, SynchronizationGuard synchronizationGuard) {
        return new WorkInitializer(executor, eventStore, workScheduler, synchronizationGuard);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public WorkInitializer get() {
        return m66986c((Executor) this.f73187a.get(), (EventStore) this.f73188b.get(), (WorkScheduler) this.f73189c.get(), (SynchronizationGuard) this.f73190d.get());
    }
}
