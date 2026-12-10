package com.kursx.smartbook.shared;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class NetworkManager_Factory implements Factory<NetworkManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f117366a;

    /* JADX INFO: renamed from: b */
    private final Provider f117367b;

    /* JADX INFO: renamed from: b */
    public static NetworkManager m108362b(Context context, CoroutineScope coroutineScope) {
        return new NetworkManager(context, coroutineScope);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public NetworkManager get() {
        return m108362b((Context) this.f117366a.get(), (CoroutineScope) this.f117367b.get());
    }
}
