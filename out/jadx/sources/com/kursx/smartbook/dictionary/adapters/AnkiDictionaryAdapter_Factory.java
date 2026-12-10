package com.kursx.smartbook.dictionary.adapters;

import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AnkiDictionaryAdapter_Factory implements Factory<AnkiDictionaryAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f108749a;

    /* JADX INFO: renamed from: b */
    private final Provider f108750b;

    /* JADX INFO: renamed from: c */
    private final Provider f108751c;

    /* JADX INFO: renamed from: b */
    public static AnkiDictionaryAdapter m102283b(DictionaryMvpPresenter dictionaryMvpPresenter, AnkiCardsDao ankiCardsDao, Preferences preferences) {
        return new AnkiDictionaryAdapter(dictionaryMvpPresenter, ankiCardsDao, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AnkiDictionaryAdapter get() {
        return m102283b((DictionaryMvpPresenter) this.f108749a.get(), (AnkiCardsDao) this.f108750b.get(), (Preferences) this.f108751c.get());
    }
}
