package com.kursx.smartbook.store;

import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RegisterDonate_Factory implements Factory<RegisterDonate> {

    /* JADX INFO: renamed from: a */
    private final Provider f119098a;

    /* JADX INFO: renamed from: b */
    private final Provider f119099b;

    /* JADX INFO: renamed from: c */
    private final Provider f119100c;

    /* JADX INFO: renamed from: d */
    private final Provider f119101d;

    /* JADX INFO: renamed from: b */
    public static RegisterDonate m109374b(Api api, AnalyticsImpl analyticsImpl, String str, CoroutineScope coroutineScope) {
        return new RegisterDonate(api, analyticsImpl, str, coroutineScope);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RegisterDonate get() {
        return m109374b((Api) this.f119098a.get(), (AnalyticsImpl) this.f119099b.get(), (String) this.f119100c.get(), (CoroutineScope) this.f119101d.get());
    }
}
