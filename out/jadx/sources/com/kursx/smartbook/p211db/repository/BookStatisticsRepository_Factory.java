package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.BookStatisticsDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BookStatisticsRepository_Factory implements Factory<BookStatisticsRepository> {

    /* JADX INFO: renamed from: a */
    private final Provider f107971a;

    /* JADX INFO: renamed from: b */
    public static BookStatisticsRepository m101563b(BookStatisticsDao bookStatisticsDao) {
        return new BookStatisticsRepository(bookStatisticsDao);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookStatisticsRepository get() {
        return m101563b((BookStatisticsDao) this.f107971a.get());
    }
}
