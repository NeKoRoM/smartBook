package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class CreationContextFactory_Factory implements Factory<CreationContextFactory> {

    /* JADX INFO: renamed from: a */
    private final Provider f73071a;

    /* JADX INFO: renamed from: b */
    private final Provider f73072b;

    /* JADX INFO: renamed from: c */
    private final Provider f73073c;

    public CreationContextFactory_Factory(Provider provider, Provider provider2, Provider provider3) {
        this.f73071a = provider;
        this.f73072b = provider2;
        this.f73073c = provider3;
    }

    /* JADX INFO: renamed from: a */
    public static CreationContextFactory_Factory m66845a(Provider provider, Provider provider2, Provider provider3) {
        return new CreationContextFactory_Factory(provider, provider2, provider3);
    }

    /* JADX INFO: renamed from: c */
    public static CreationContextFactory m66846c(Context context, Clock clock, Clock clock2) {
        return new CreationContextFactory(context, clock, clock2);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CreationContextFactory get() {
        return m66846c((Context) this.f73071a.get(), (Clock) this.f73072b.get(), (Clock) this.f73073c.get());
    }
}
