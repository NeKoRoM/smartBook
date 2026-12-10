package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class SchedulingModule_WorkSchedulerFactory implements Factory<WorkScheduler> {

    /* JADX INFO: renamed from: a */
    private final Provider f73139a;

    /* JADX INFO: renamed from: b */
    private final Provider f73140b;

    /* JADX INFO: renamed from: c */
    private final Provider f73141c;

    /* JADX INFO: renamed from: d */
    private final Provider f73142d;

    public SchedulingModule_WorkSchedulerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f73139a = provider;
        this.f73140b = provider2;
        this.f73141c = provider3;
        this.f73142d = provider4;
    }

    /* JADX INFO: renamed from: a */
    public static SchedulingModule_WorkSchedulerFactory m66922a(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new SchedulingModule_WorkSchedulerFactory(provider, provider2, provider3, provider4);
    }

    /* JADX INFO: renamed from: c */
    public static WorkScheduler m66923c(Context context, EventStore eventStore, SchedulerConfig schedulerConfig, Clock clock) {
        return (WorkScheduler) Preconditions.m66861d(SchedulingModule.m66921a(context, eventStore, schedulerConfig, clock));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public WorkScheduler get() {
        return m66923c((Context) this.f73139a.get(), (EventStore) this.f73140b.get(), (SchedulerConfig) this.f73141c.get(), (Clock) this.f73142d.get());
    }
}
