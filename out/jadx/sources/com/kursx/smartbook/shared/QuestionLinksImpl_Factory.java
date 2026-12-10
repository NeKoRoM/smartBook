package com.kursx.smartbook.shared;

import com.kursx.smartbook.common.RemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class QuestionLinksImpl_Factory implements Factory<QuestionLinksImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f117407a;

    /* JADX INFO: renamed from: b */
    private final Provider f117408b;

    /* JADX INFO: renamed from: b */
    public static QuestionLinksImpl m108413b(RemoteConfig remoteConfig, Json json) {
        return new QuestionLinksImpl(remoteConfig, json);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public QuestionLinksImpl get() {
        return m108413b((RemoteConfig) this.f117407a.get(), (Json) this.f117408b.get());
    }
}
