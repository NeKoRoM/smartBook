package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideTranslationApiFactory implements Factory<TranslationApi> {

    /* JADX INFO: renamed from: a */
    private final Provider f108444a;

    /* JADX INFO: renamed from: b */
    public static TranslationApi m102028b(TranslatorApiProvider translatorApiProvider) {
        return (TranslationApi) Preconditions.m143820e(ServerModule.f108425a.m102005p(translatorApiProvider));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslationApi get() {
        return m102028b((TranslatorApiProvider) this.f108444a.get());
    }
}
