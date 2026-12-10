package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.auth.UserEmailProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ApplicationModule_ProvideUserEmailFactory implements Factory<String> {

    /* JADX INFO: renamed from: a */
    private final Provider f108380a;

    /* JADX INFO: renamed from: b */
    public static String m101893b(UserEmailProvider userEmailProvider) {
        return ApplicationModule.f108372a.m101877g(userEmailProvider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m101893b((UserEmailProvider) this.f108380a.get());
    }
}
