package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes12.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class EventStoreModule_DbNameFactory implements Factory<String> {

    /* JADX INFO: loaded from: classes9.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final EventStoreModule_DbNameFactory f73234a = new EventStoreModule_DbNameFactory();
    }

    /* JADX INFO: renamed from: a */
    public static EventStoreModule_DbNameFactory m67019a() {
        return InstanceHolder.f73234a;
    }

    /* JADX INFO: renamed from: b */
    public static String m67020b() {
        return (String) Preconditions.m66861d(EventStoreModule.m67015a());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m67020b();
    }
}
