package com.kursx.smartbook.shared;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DeepLinkFlow_Factory implements Factory<DeepLinkFlow> {

    /* JADX INFO: renamed from: a */
    private final Provider f117270a;

    /* JADX INFO: renamed from: b */
    public static DeepLinkFlow m108216b(CoroutineScope coroutineScope) {
        return new DeepLinkFlow(coroutineScope);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DeepLinkFlow get() {
        return m108216b((CoroutineScope) this.f117270a.get());
    }
}
