package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class EventStoreModule_PackageNameFactory implements Factory<String> {

    /* JADX INFO: renamed from: a */
    private final Provider f73235a;

    public EventStoreModule_PackageNameFactory(Provider provider) {
        this.f73235a = provider;
    }

    /* JADX INFO: renamed from: a */
    public static EventStoreModule_PackageNameFactory m67023a(Provider provider) {
        return new EventStoreModule_PackageNameFactory(provider);
    }

    /* JADX INFO: renamed from: c */
    public static String m67024c(Context context) {
        return (String) Preconditions.m66861d(EventStoreModule.m67016b(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m67024c((Context) this.f73235a.get());
    }
}
