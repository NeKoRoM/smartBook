package com.kursx.smartbook.settings.advanced;

import android.content.Context;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ImportBackupInteractor_Factory implements Factory<ImportBackupInteractor> {

    /* JADX INFO: renamed from: a */
    private final Provider f115878a;

    /* JADX INFO: renamed from: b */
    private final Provider f115879b;

    /* JADX INFO: renamed from: c */
    private final Provider f115880c;

    /* JADX INFO: renamed from: d */
    private final Provider f115881d;

    /* JADX INFO: renamed from: e */
    private final Provider f115882e;

    /* JADX INFO: renamed from: f */
    private final Provider f115883f;

    /* JADX INFO: renamed from: g */
    private final Provider f115884g;

    /* JADX INFO: renamed from: h */
    private final Provider f115885h;

    /* JADX INFO: renamed from: b */
    public static ImportBackupInteractor m107102b(Context context, DatabaseHelper databaseHelper, Preferences preferences, BooksDao booksDao, DirectoriesManager directoriesManager, BookStatisticsRepository bookStatisticsRepository, KnownWordsRepository knownWordsRepository, RecommendationsRepository recommendationsRepository) {
        return new ImportBackupInteractor(context, databaseHelper, preferences, booksDao, directoriesManager, bookStatisticsRepository, knownWordsRepository, recommendationsRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ImportBackupInteractor get() {
        return m107102b((Context) this.f115878a.get(), (DatabaseHelper) this.f115879b.get(), (Preferences) this.f115880c.get(), (BooksDao) this.f115881d.get(), (DirectoriesManager) this.f115882e.get(), (BookStatisticsRepository) this.f115883f.get(), (KnownWordsRepository) this.f115884g.get(), (RecommendationsRepository) this.f115885h.get());
    }
}
