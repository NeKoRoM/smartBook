package com.kursx.smartbook.home.p216vm.mapper;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BookmarkItemMapper_Factory implements Factory<BookmarkItemMapper> {

    /* JADX INFO: renamed from: a */
    private final Provider f110393a;

    /* JADX INFO: renamed from: b */
    private final Provider f110394b;

    /* JADX INFO: renamed from: c */
    private final Provider f110395c;

    /* JADX INFO: renamed from: d */
    private final Provider f110396d;

    /* JADX INFO: renamed from: e */
    private final Provider f110397e;

    /* JADX INFO: renamed from: f */
    private final Provider f110398f;

    /* JADX INFO: renamed from: b */
    public static BookmarkItemMapper m103528b(BooksDao booksDao, StringResource stringResource, DatabaseHelper databaseHelper, FilesManager filesManager, BookStatisticsRepository bookStatisticsRepository, ReadingTimeRepository readingTimeRepository) {
        return new BookmarkItemMapper(booksDao, stringResource, databaseHelper, filesManager, bookStatisticsRepository, readingTimeRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookmarkItemMapper get() {
        return m103528b((BooksDao) this.f110393a.get(), (StringResource) this.f110394b.get(), (DatabaseHelper) this.f110395c.get(), (FilesManager) this.f110396d.get(), (BookStatisticsRepository) this.f110397e.get(), (ReadingTimeRepository) this.f110398f.get());
    }
}
