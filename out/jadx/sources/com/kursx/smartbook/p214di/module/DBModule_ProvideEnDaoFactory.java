package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.dictionary.SDSynchronization;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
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
public final class DBModule_ProvideEnDaoFactory implements Factory<WordsDao> {

    /* JADX INFO: renamed from: a */
    private final Provider f108395a;

    /* JADX INFO: renamed from: b */
    private final Provider f108396b;

    /* JADX INFO: renamed from: c */
    private final Provider f108397c;

    /* JADX INFO: renamed from: d */
    private final Provider f108398d;

    /* JADX INFO: renamed from: e */
    private final Provider f108399e;

    /* JADX INFO: renamed from: f */
    private final Provider f108400f;

    /* JADX INFO: renamed from: b */
    public static WordsDao m101946b(Preferences preferences, DBHelper dBHelper, AnkiCardsDao ankiCardsDao, SDWordsDao sDWordsDao, ReWordDao reWordDao, SDSynchronization sDSynchronization) {
        return (WordsDao) Preconditions.m143820e(DBModule.f108387a.m101915g(preferences, dBHelper, ankiCardsDao, sDWordsDao, reWordDao, sDSynchronization));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WordsDao get() {
        return m101946b((Preferences) this.f108395a.get(), (DBHelper) this.f108396b.get(), (AnkiCardsDao) this.f108397c.get(), (SDWordsDao) this.f108398d.get(), (ReWordDao) this.f108399e.get(), (SDSynchronization) this.f108400f.get());
    }
}
