package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class SchemaManager_Factory implements Factory<SchemaManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f73263a;

    /* JADX INFO: renamed from: b */
    private final Provider f73264b;

    /* JADX INFO: renamed from: c */
    private final Provider f73265c;

    public SchemaManager_Factory(Provider provider, Provider provider2, Provider provider3) {
        this.f73263a = provider;
        this.f73264b = provider2;
        this.f73265c = provider3;
    }

    /* JADX INFO: renamed from: a */
    public static SchemaManager_Factory m67130a(Provider provider, Provider provider2, Provider provider3) {
        return new SchemaManager_Factory(provider, provider2, provider3);
    }

    /* JADX INFO: renamed from: c */
    public static SchemaManager m67131c(Context context, String str, int i3) {
        return new SchemaManager(context, str, i3);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SchemaManager get() {
        return m67131c((Context) this.f73263a.get(), (String) this.f73264b.get(), ((Integer) this.f73265c.get()).intValue());
    }
}
