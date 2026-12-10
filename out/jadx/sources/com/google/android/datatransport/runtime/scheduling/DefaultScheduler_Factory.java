package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class DefaultScheduler_Factory implements Factory<DefaultScheduler> {

    /* JADX INFO: renamed from: a */
    private final Provider f73133a;

    /* JADX INFO: renamed from: b */
    private final Provider f73134b;

    /* JADX INFO: renamed from: c */
    private final Provider f73135c;

    /* JADX INFO: renamed from: d */
    private final Provider f73136d;

    /* JADX INFO: renamed from: e */
    private final Provider f73137e;

    public DefaultScheduler_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f73133a = provider;
        this.f73134b = provider2;
        this.f73135c = provider3;
        this.f73136d = provider4;
        this.f73137e = provider5;
    }

    /* JADX INFO: renamed from: a */
    public static DefaultScheduler_Factory m66914a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new DefaultScheduler_Factory(provider, provider2, provider3, provider4, provider5);
    }

    /* JADX INFO: renamed from: c */
    public static DefaultScheduler m66915c(Executor executor, BackendRegistry backendRegistry, WorkScheduler workScheduler, EventStore eventStore, SynchronizationGuard synchronizationGuard) {
        return new DefaultScheduler(executor, backendRegistry, workScheduler, eventStore, synchronizationGuard);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DefaultScheduler get() {
        return m66915c((Executor) this.f73133a.get(), (BackendRegistry) this.f73134b.get(), (WorkScheduler) this.f73135c.get(), (EventStore) this.f73136d.get(), (SynchronizationGuard) this.f73137e.get());
    }
}
