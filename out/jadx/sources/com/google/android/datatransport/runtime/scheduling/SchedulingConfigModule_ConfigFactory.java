package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class SchedulingConfigModule_ConfigFactory implements Factory<SchedulerConfig> {

    /* JADX INFO: renamed from: a */
    private final Provider f73138a;

    public SchedulingConfigModule_ConfigFactory(Provider provider) {
        this.f73138a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static SchedulerConfig m66918a(Clock clock) {
        return (SchedulerConfig) Preconditions.m66861d(SchedulingConfigModule.m66917a(clock));
    }

    /* JADX INFO: renamed from: b */
    public static SchedulingConfigModule_ConfigFactory m66919b(Provider provider) {
        return new SchedulingConfigModule_ConfigFactory(provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return m66918a((Clock) this.f73138a.get());
    }
}
