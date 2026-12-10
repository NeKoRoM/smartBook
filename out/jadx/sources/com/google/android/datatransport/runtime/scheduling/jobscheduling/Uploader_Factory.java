package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.persistence.ClientHealthMetricsStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class Uploader_Factory implements Factory<Uploader> {

    /* JADX INFO: renamed from: a */
    private final Provider f73174a;

    /* JADX INFO: renamed from: b */
    private final Provider f73175b;

    /* JADX INFO: renamed from: c */
    private final Provider f73176c;

    /* JADX INFO: renamed from: d */
    private final Provider f73177d;

    /* JADX INFO: renamed from: e */
    private final Provider f73178e;

    /* JADX INFO: renamed from: f */
    private final Provider f73179f;

    /* JADX INFO: renamed from: g */
    private final Provider f73180g;

    /* JADX INFO: renamed from: h */
    private final Provider f73181h;

    /* JADX INFO: renamed from: i */
    private final Provider f73182i;

    public Uploader_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.f73174a = provider;
        this.f73175b = provider2;
        this.f73176c = provider3;
        this.f73177d = provider4;
        this.f73178e = provider5;
        this.f73179f = provider6;
        this.f73180g = provider7;
        this.f73181h = provider8;
        this.f73182i = provider9;
    }

    /* JADX INFO: renamed from: a */
    public static Uploader_Factory m66977a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new Uploader_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    /* JADX INFO: renamed from: c */
    public static Uploader m66978c(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, Clock clock, Clock clock2, ClientHealthMetricsStore clientHealthMetricsStore) {
        return new Uploader(context, backendRegistry, eventStore, workScheduler, executor, synchronizationGuard, clock, clock2, clientHealthMetricsStore);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Uploader get() {
        return m66978c((Context) this.f73174a.get(), (BackendRegistry) this.f73175b.get(), (EventStore) this.f73176c.get(), (WorkScheduler) this.f73177d.get(), (Executor) this.f73178e.get(), (SynchronizationGuard) this.f73179f.get(), (Clock) this.f73180g.get(), (Clock) this.f73181h.get(), (ClientHealthMetricsStore) this.f73182i.get());
    }
}
