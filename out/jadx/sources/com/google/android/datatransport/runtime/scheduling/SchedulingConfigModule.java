package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes5.dex */
@Module
public abstract class SchedulingConfigModule {
    /* JADX INFO: renamed from: a */
    static SchedulerConfig m66917a(Clock clock) {
        return SchedulerConfig.m66946f(clock);
    }
}
