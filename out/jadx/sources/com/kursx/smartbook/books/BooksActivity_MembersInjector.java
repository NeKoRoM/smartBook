package com.kursx.smartbook.books;

import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.interfaces.BookSitesInitializer;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
@QualifierMetadata
public final class BooksActivity_MembersInjector implements MembersInjector<BooksActivity> {
    /* JADX INFO: renamed from: a */
    public static void m100501a(BooksActivity booksActivity, BooksAdapter booksAdapter) {
        booksActivity.adapter = booksAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m100502b(BooksActivity booksActivity, BannerAds bannerAds) {
        booksActivity.com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS java.lang.String = bannerAds;
    }

    /* JADX INFO: renamed from: c */
    public static void m100503c(BooksActivity booksActivity, AnalyticsImpl analyticsImpl) {
        booksActivity.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: d */
    public static void m100504d(BooksActivity booksActivity, AnkiApi ankiApi) {
        booksActivity.ankiApi = ankiApi;
    }

    /* JADX INFO: renamed from: e */
    public static void m100505e(BooksActivity booksActivity, Backends backends) {
        booksActivity.backends = backends;
    }

    /* JADX INFO: renamed from: f */
    public static void m100506f(BooksActivity booksActivity, BookSitesInitializer bookSitesInitializer) {
        booksActivity.bookSitesInitializer = bookSitesInitializer;
    }

    /* JADX INFO: renamed from: g */
    public static void m100507g(BooksActivity booksActivity, BookStatisticsRepository bookStatisticsRepository) {
        booksActivity.bookStatisticsRepository = bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: h */
    public static void m100508h(BooksActivity booksActivity, DatabaseHelper databaseHelper) {
        booksActivity.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: i */
    public static void m100509i(BooksActivity booksActivity, FileSystemStateManager fileSystemStateManager) {
        booksActivity.fileSystemStateManager = fileSystemStateManager;
    }

    /* JADX INFO: renamed from: j */
    public static void m100510j(BooksActivity booksActivity, FilesManager filesManager) {
        booksActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: k */
    public static void m100511k(BooksActivity booksActivity, PdfDialog pdfDialog) {
        booksActivity.pdfDialog = pdfDialog;
    }

    /* JADX INFO: renamed from: l */
    public static void m100512l(BooksActivity booksActivity, Preferences preferences) {
        booksActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: m */
    public static void m100513m(BooksActivity booksActivity, BooksMvpPresenter booksMvpPresenter) {
        booksActivity.presenter = booksMvpPresenter;
    }

    /* JADX INFO: renamed from: n */
    public static void m100514n(BooksActivity booksActivity, PurchasesChecker purchasesChecker) {
        booksActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: o */
    public static void m100515o(BooksActivity booksActivity, ReadingTimeRepository readingTimeRepository) {
        booksActivity.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: p */
    public static void m100516p(BooksActivity booksActivity, RegionManagerImpl regionManagerImpl) {
        booksActivity.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: q */
    public static void m100517q(BooksActivity booksActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        booksActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: r */
    public static void m100518r(BooksActivity booksActivity, Router router) {
        booksActivity.router = router;
    }

    /* JADX INFO: renamed from: s */
    public static void m100519s(BooksActivity booksActivity, Server server) {
        booksActivity.com.ironsource.zk.a java.lang.String = server;
    }

    /* JADX INFO: renamed from: t */
    public static void m100520t(BooksActivity booksActivity, ThumbnailDrawer thumbnailDrawer) {
        booksActivity.thumbnailDrawer = thumbnailDrawer;
    }
}
