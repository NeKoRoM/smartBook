package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes7.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class EventStoreModule_SchemaVersionFactory implements Factory<Integer> {

    /* JADX INFO: loaded from: classes8.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final EventStoreModule_SchemaVersionFactory f73236a = new EventStoreModule_SchemaVersionFactory();
    }

    /* JADX INFO: renamed from: a */
    public static EventStoreModule_SchemaVersionFactory m67026a() {
        return InstanceHolder.f73236a;
    }

    /* JADX INFO: renamed from: c */
    public static int m67027c() {
        return EventStoreModule.m67017c();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(m67027c());
    }
}
