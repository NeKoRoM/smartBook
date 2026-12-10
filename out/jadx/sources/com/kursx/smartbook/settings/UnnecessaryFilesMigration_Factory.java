package com.kursx.smartbook.settings;

import android.content.Context;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class UnnecessaryFilesMigration_Factory implements Factory<UnnecessaryFilesMigration> {

    /* JADX INFO: renamed from: a */
    private final Provider f115540a;

    /* JADX INFO: renamed from: b */
    private final Provider f115541b;

    /* JADX INFO: renamed from: c */
    private final Provider f115542c;

    /* JADX INFO: renamed from: d */
    private final Provider f115543d;

    /* JADX INFO: renamed from: b */
    public static UnnecessaryFilesMigration m106771b(Context context, DirectoriesManager directoriesManager, BooksDao booksDao, BookStatisticsRepository bookStatisticsRepository) {
        return new UnnecessaryFilesMigration(context, directoriesManager, booksDao, bookStatisticsRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UnnecessaryFilesMigration get() {
        return m106771b((Context) this.f115540a.get(), (DirectoriesManager) this.f115541b.get(), (BooksDao) this.f115542c.get(), (BookStatisticsRepository) this.f115543d.get());
    }
}
