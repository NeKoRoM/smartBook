package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.dictionary.adapters.WordCardsAdapter;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DictionaryModule_ProvideDictionaryAdapterFactory implements Factory<WordCardsAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f108541a;

    /* JADX INFO: renamed from: b */
    private final Provider f108542b;

    /* JADX INFO: renamed from: c */
    private final Provider f108543c;

    /* JADX INFO: renamed from: d */
    private final Provider f108544d;

    /* JADX INFO: renamed from: e */
    private final Provider f108545e;

    /* JADX INFO: renamed from: f */
    private final Provider f108546f;

    /* JADX INFO: renamed from: g */
    private final Provider f108547g;

    /* JADX INFO: renamed from: b */
    public static WordCardsAdapter m102146b(Preferences preferences, DictionaryMvpPresenter dictionaryMvpPresenter, DatabaseHelper databaseHelper, AnkiCardsDao ankiCardsDao, ReWordDao reWordDao, WordsDao wordsDao, SDSynchronization sDSynchronization) {
        return (WordCardsAdapter) Preconditions.m143820e(DictionaryModule.f108539a.m102144a(preferences, dictionaryMvpPresenter, databaseHelper, ankiCardsDao, reWordDao, wordsDao, sDSynchronization));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WordCardsAdapter get() {
        return m102146b((Preferences) this.f108541a.get(), (DictionaryMvpPresenter) this.f108542b.get(), (DatabaseHelper) this.f108543c.get(), (AnkiCardsDao) this.f108544d.get(), (ReWordDao) this.f108545e.get(), (WordsDao) this.f108546f.get(), (SDSynchronization) this.f108547g.get());
    }
}
