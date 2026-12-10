package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes10.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class TimeModule_UptimeClockFactory implements Factory<Clock> {

    /* JADX INFO: loaded from: classes8.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final TimeModule_UptimeClockFactory f73303a = new TimeModule_UptimeClockFactory();
    }

    /* JADX INFO: renamed from: a */
    public static TimeModule_UptimeClockFactory m67140a() {
        return InstanceHolder.f73303a;
    }

    /* JADX INFO: renamed from: c */
    public static Clock m67141c() {
        return (Clock) Preconditions.m66861d(TimeModule.m67135b());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Clock get() {
        return m67141c();
    }
}
