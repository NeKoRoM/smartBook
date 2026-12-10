package com.kursx.smartbook.p214di.module;

import android.database.sqlite.SQLiteDatabase;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DBModule_ProvideReadingTimeRepositoryFactory implements Factory<ReadingTimeRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f108410a;

    /* JADX INFO: renamed from: b */
    private final Provider f108411b;

    /* JADX INFO: renamed from: c */
    private final Provider f108412c;

    /* JADX INFO: renamed from: d */
    private final Provider f108413d;

    /* JADX INFO: renamed from: b */
    public static ReadingTimeRepository m101966b(SQLiteDatabase sQLiteDatabase, ReadingTimeDao readingTimeDao, BookStatisticsRepository bookStatisticsRepository, Preferences preferences) {
        return (ReadingTimeRepository) Preconditions.m143820e(DBModule.f108387a.m101925q(sQLiteDatabase, readingTimeDao, bookStatisticsRepository, preferences));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ReadingTimeRepository get() {
        return m101966b((SQLiteDatabase) this.f108410a.get(), (ReadingTimeDao) this.f108411b.get(), (BookStatisticsRepository) this.f108412c.get(), (Preferences) this.f108413d.get());
    }
}
