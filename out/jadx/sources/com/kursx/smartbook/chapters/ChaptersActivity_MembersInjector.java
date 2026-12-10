package com.kursx.smartbook.chapters;

import com.kursx.chapters.ChaptersMvpPresenter;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
@QualifierMetadata
public final class ChaptersActivity_MembersInjector implements MembersInjector<ChaptersActivity> {
    /* JADX INFO: renamed from: a */
    public static void m100804a(ChaptersActivity chaptersActivity, ChaptersAdapter chaptersAdapter) {
        chaptersActivity.adapter = chaptersAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m100805b(ChaptersActivity chaptersActivity, AnalyticsImpl analyticsImpl) {
        chaptersActivity.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m100806c(ChaptersActivity chaptersActivity, Backends backends) {
        chaptersActivity.backends = backends;
    }

    /* JADX INFO: renamed from: d */
    public static void m100807d(ChaptersActivity chaptersActivity, BookStatisticsRepository bookStatisticsRepository) {
        chaptersActivity.bookStatisticsRepository = bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: e */
    public static void m100808e(ChaptersActivity chaptersActivity, BooksDao booksDao) {
        chaptersActivity.booksDao = booksDao;
    }

    /* JADX INFO: renamed from: f */
    public static void m100809f(ChaptersActivity chaptersActivity, DatabaseHelper databaseHelper) {
        chaptersActivity.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: g */
    public static void m100810g(ChaptersActivity chaptersActivity, DefaultBooks defaultBooks) {
        chaptersActivity.defaultBooks = defaultBooks;
    }

    /* JADX INFO: renamed from: h */
    public static void m100811h(ChaptersActivity chaptersActivity, Lazy lazy) {
        chaptersActivity.defaultViewModelFactory = lazy;
    }

    /* JADX INFO: renamed from: i */
    public static void m100812i(ChaptersActivity chaptersActivity, FilesManager filesManager) {
        chaptersActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: j */
    public static void m100813j(ChaptersActivity chaptersActivity, LanguageStorage languageStorage) {
        chaptersActivity.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: k */
    public static void m100814k(ChaptersActivity chaptersActivity, NetworkManager networkManager) {
        chaptersActivity.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: l */
    public static void m100815l(ChaptersActivity chaptersActivity, PurchasesChecker purchasesChecker) {
        chaptersActivity.pChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: m */
    public static void m100816m(ChaptersActivity chaptersActivity, PreferredLanguage preferredLanguage) {
        chaptersActivity.preferredLanguage = preferredLanguage;
    }

    /* JADX INFO: renamed from: n */
    public static void m100817n(ChaptersActivity chaptersActivity, Preferences preferences) {
        chaptersActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: o */
    public static void m100818o(ChaptersActivity chaptersActivity, ChaptersMvpPresenter chaptersMvpPresenter) {
        chaptersActivity.presenter = chaptersMvpPresenter;
    }

    /* JADX INFO: renamed from: p */
    public static void m100819p(ChaptersActivity chaptersActivity, PurchasesChecker purchasesChecker) {
        chaptersActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: q */
    public static void m100820q(ChaptersActivity chaptersActivity, ReadingTimeRepository readingTimeRepository) {
        chaptersActivity.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: r */
    public static void m100821r(ChaptersActivity chaptersActivity, RegionManagerImpl regionManagerImpl) {
        chaptersActivity.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: s */
    public static void m100822s(ChaptersActivity chaptersActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        chaptersActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: t */
    public static void m100823t(ChaptersActivity chaptersActivity, Router router) {
        chaptersActivity.router = router;
    }

    /* JADX INFO: renamed from: u */
    public static void m100824u(ChaptersActivity chaptersActivity, Server server) {
        chaptersActivity.com.ironsource.zk.a java.lang.String = server;
    }

    /* JADX INFO: renamed from: v */
    public static void m100825v(ChaptersActivity chaptersActivity, TranslateInspector translateInspector) {
        chaptersActivity.translateInspector = translateInspector;
    }

    /* JADX INFO: renamed from: w */
    public static void m100826w(ChaptersActivity chaptersActivity, ChaptersViewModel.Factory factory) {
        chaptersActivity.viewModelFactory = factory;
    }
}
