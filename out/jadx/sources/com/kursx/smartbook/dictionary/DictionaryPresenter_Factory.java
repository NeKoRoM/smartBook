package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.dictionary.DictionaryMvpView;
import com.kursx.smartbook.dictionary.settings.DictionarySettingsManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.shared.TTS;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DictionaryPresenter_Factory<V extends DictionaryMvpView> implements Factory<DictionaryPresenter<V>> {

    /* JADX INFO: renamed from: a */
    private final Provider f108562a;

    /* JADX INFO: renamed from: b */
    private final Provider f108563b;

    /* JADX INFO: renamed from: c */
    private final Provider f108564c;

    /* JADX INFO: renamed from: d */
    private final Provider f108565d;

    /* JADX INFO: renamed from: e */
    private final Provider f108566e;

    /* JADX INFO: renamed from: b */
    public static DictionaryPresenter m102164b(WordsDao wordsDao, TTS tts, DatabaseHelper databaseHelper, RecommendationsRepository recommendationsRepository, DictionarySettingsManager dictionarySettingsManager) {
        return new DictionaryPresenter(wordsDao, tts, databaseHelper, recommendationsRepository, dictionarySettingsManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DictionaryPresenter get() {
        return m102164b((WordsDao) this.f108562a.get(), (TTS) this.f108563b.get(), (DatabaseHelper) this.f108564c.get(), (RecommendationsRepository) this.f108565d.get(), (DictionarySettingsManager) this.f108566e.get());
    }
}
