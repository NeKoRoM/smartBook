package com.kursx.smartbook.p211db;

import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class PreferredLanguageUseCase_Factory implements Factory<PreferredLanguageUseCase> {

    /* JADX INFO: renamed from: a */
    private final Provider f107748a;

    /* JADX INFO: renamed from: b */
    private final Provider f107749b;

    /* JADX INFO: renamed from: c */
    private final Provider f107750c;

    /* JADX INFO: renamed from: b */
    public static PreferredLanguageUseCase m101394b(WordsDao wordsDao, DatabaseHelper databaseHelper, Preferences preferences) {
        return new PreferredLanguageUseCase(wordsDao, databaseHelper, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PreferredLanguageUseCase get() {
        return m101394b((WordsDao) this.f107748a.get(), (DatabaseHelper) this.f107749b.get(), (Preferences) this.f107750c.get());
    }
}
