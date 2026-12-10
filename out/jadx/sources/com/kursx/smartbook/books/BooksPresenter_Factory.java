package com.kursx.smartbook.books;

import com.kursx.smartbook.books.BooksMvpView;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class BooksPresenter_Factory<V extends BooksMvpView> implements Factory<BooksPresenter<V>> {

    /* JADX INFO: renamed from: a */
    private final Provider f106226a;

    /* JADX INFO: renamed from: b */
    private final Provider f106227b;

    /* JADX INFO: renamed from: c */
    private final Provider f106228c;

    /* JADX INFO: renamed from: d */
    private final Provider f106229d;

    /* JADX INFO: renamed from: e */
    private final Provider f106230e;

    /* JADX INFO: renamed from: f */
    private final Provider f106231f;

    /* JADX INFO: renamed from: g */
    private final Provider f106232g;

    /* JADX INFO: renamed from: h */
    private final Provider f106233h;

    /* JADX INFO: renamed from: i */
    private final Provider f106234i;

    /* JADX INFO: renamed from: j */
    private final Provider f106235j;

    /* JADX INFO: renamed from: k */
    private final Provider f106236k;

    /* JADX INFO: renamed from: b */
    public static BooksPresenter m100553b(Preferences preferences, BookmarksDao bookmarksDao, BookStatisticsRepository bookStatisticsRepository, BooksDao booksDao, FilesManager filesManager, DirectoriesManager directoriesManager, DatabaseHelper databaseHelper, Router router, Server server, AnalyticsImpl analyticsImpl, ReadingTimeRepository readingTimeRepository) {
        return new BooksPresenter(preferences, bookmarksDao, bookStatisticsRepository, booksDao, filesManager, directoriesManager, databaseHelper, router, server, analyticsImpl, readingTimeRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BooksPresenter get() {
        return m100553b((Preferences) this.f106226a.get(), (BookmarksDao) this.f106227b.get(), (BookStatisticsRepository) this.f106228c.get(), (BooksDao) this.f106229d.get(), (FilesManager) this.f106230e.get(), (DirectoriesManager) this.f106231f.get(), (DatabaseHelper) this.f106232g.get(), (Router) this.f106233h.get(), (Server) this.f106234i.get(), (AnalyticsImpl) this.f106235j.get(), (ReadingTimeRepository) this.f106236k.get());
    }
}
