package com.kursx.smartbook.dictionary.adapters;

import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class RecommendationsAdapter_Factory implements Factory<RecommendationsAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f108781a;

    /* JADX INFO: renamed from: b */
    public static RecommendationsAdapter m102300b(DictionaryMvpPresenter dictionaryMvpPresenter) {
        return new RecommendationsAdapter(dictionaryMvpPresenter);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public RecommendationsAdapter get() {
        return m102300b((DictionaryMvpPresenter) this.f108781a.get());
    }
}
