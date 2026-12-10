package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes12.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class TimeModule_EventClockFactory implements Factory<Clock> {

    /* JADX INFO: loaded from: classes6.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final TimeModule_EventClockFactory f73302a = new TimeModule_EventClockFactory();
    }

    /* JADX INFO: renamed from: a */
    public static TimeModule_EventClockFactory m67136a() {
        return InstanceHolder.f73302a;
    }

    /* JADX INFO: renamed from: b */
    public static Clock m67137b() {
        return (Clock) Preconditions.m66861d(TimeModule.m67134a());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Clock get() {
        return m67137b();
    }
}
