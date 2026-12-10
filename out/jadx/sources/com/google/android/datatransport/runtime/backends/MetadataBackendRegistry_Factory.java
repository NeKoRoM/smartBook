package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class MetadataBackendRegistry_Factory implements Factory<MetadataBackendRegistry> {

    /* JADX INFO: renamed from: a */
    private final Provider f73079a;

    /* JADX INFO: renamed from: b */
    private final Provider f73080b;

    public MetadataBackendRegistry_Factory(Provider provider, Provider provider2) {
        this.f73079a = provider;
        this.f73080b = provider2;
    }

    /* JADX INFO: renamed from: a */
    public static MetadataBackendRegistry_Factory m66852a(Provider provider, Provider provider2) {
        return new MetadataBackendRegistry_Factory(provider, provider2);
    }

    /* JADX INFO: renamed from: c */
    public static MetadataBackendRegistry m66853c(Context context, Object obj) {
        return new MetadataBackendRegistry(context, (CreationContextFactory) obj);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MetadataBackendRegistry get() {
        return m66853c((Context) this.f73079a.get(), this.f73080b.get());
    }
}
