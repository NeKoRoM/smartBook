package com.kursx.smartbook.statistics;

import android.content.Context;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.statistics.StatisticsMvpView;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class StatisticsPresenter_Factory<V extends StatisticsMvpView> implements Factory<StatisticsPresenter<V>> {

    /* JADX INFO: renamed from: a */
    private final Provider f118713a;

    /* JADX INFO: renamed from: b */
    private final Provider f118714b;

    /* JADX INFO: renamed from: c */
    private final Provider f118715c;

    /* JADX INFO: renamed from: d */
    private final Provider f118716d;

    /* JADX INFO: renamed from: b */
    public static StatisticsPresenter m109214b(Context context, ReadingTimeRepository readingTimeRepository, BooksDao booksDao, BookStatisticsRepository bookStatisticsRepository) {
        return new StatisticsPresenter(context, readingTimeRepository, booksDao, bookStatisticsRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public StatisticsPresenter get() {
        return m109214b((Context) this.f118713a.get(), (ReadingTimeRepository) this.f118714b.get(), (BooksDao) this.f118715c.get(), (BookStatisticsRepository) this.f118716d.get());
    }
}
