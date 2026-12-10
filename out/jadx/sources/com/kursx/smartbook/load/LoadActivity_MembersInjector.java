package com.kursx.smartbook.load;

import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.epub.EpubLoader;
import com.kursx.smartbook.load.fb2.FB2Loader;
import com.kursx.smartbook.load.p217sb.SBLoader;
import com.kursx.smartbook.load.p217sb.SBZipLoader;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class LoadActivity_MembersInjector implements MembersInjector<LoadActivity> {
    /* JADX INFO: renamed from: a */
    public static void m103998a(LoadActivity loadActivity, Backends backends) {
        loadActivity.backends = backends;
    }

    /* JADX INFO: renamed from: b */
    public static void m103999b(LoadActivity loadActivity, BooksDao booksDao) {
        loadActivity.booksDao = booksDao;
    }

    /* JADX INFO: renamed from: c */
    public static void m104000c(LoadActivity loadActivity, BooksRepository booksRepository) {
        loadActivity.booksRepository = booksRepository;
    }

    /* JADX INFO: renamed from: d */
    public static void m104001d(LoadActivity loadActivity, DatabaseHelper databaseHelper) {
        loadActivity.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: e */
    public static void m104002e(LoadActivity loadActivity, DirectoriesManager directoriesManager) {
        loadActivity.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: f */
    public static void m104003f(LoadActivity loadActivity, EpubLoader epubLoader) {
        loadActivity.epubLoader = epubLoader;
    }

    /* JADX INFO: renamed from: g */
    public static void m104004g(LoadActivity loadActivity, FB2Loader fB2Loader) {
        loadActivity.fB2Loader = fB2Loader;
    }

    /* JADX INFO: renamed from: h */
    public static void m104005h(LoadActivity loadActivity, FileSystemStateManager fileSystemStateManager) {
        loadActivity.fileSystemStateManager = fileSystemStateManager;
    }

    /* JADX INFO: renamed from: i */
    public static void m104006i(LoadActivity loadActivity, FilesManager filesManager) {
        loadActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: j */
    public static void m104007j(LoadActivity loadActivity, NetworkManager networkManager) {
        loadActivity.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: k */
    public static void m104008k(LoadActivity loadActivity, PurchasesChecker purchasesChecker) {
        loadActivity.pChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: l */
    public static void m104009l(LoadActivity loadActivity, PdfDialog pdfDialog) {
        loadActivity.pdfDialog = pdfDialog;
    }

    /* JADX INFO: renamed from: m */
    public static void m104010m(LoadActivity loadActivity, PreferredLanguage preferredLanguage) {
        loadActivity.preferredLanguage = preferredLanguage;
    }

    /* JADX INFO: renamed from: n */
    public static void m104011n(LoadActivity loadActivity, Preferences preferences) {
        loadActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: o */
    public static void m104012o(LoadActivity loadActivity, PurchasesChecker purchasesChecker) {
        loadActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: p */
    public static void m104013p(LoadActivity loadActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        loadActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: q */
    public static void m104014q(LoadActivity loadActivity, Router router) {
        loadActivity.router = router;
    }

    /* JADX INFO: renamed from: r */
    public static void m104015r(LoadActivity loadActivity, SBLoader sBLoader) {
        loadActivity.sbLoader = sBLoader;
    }

    /* JADX INFO: renamed from: s */
    public static void m104016s(LoadActivity loadActivity, SBZipLoader sBZipLoader) {
        loadActivity.sbZipLoader = sBZipLoader;
    }

    /* JADX INFO: renamed from: t */
    public static void m104017t(LoadActivity loadActivity, Server server) {
        loadActivity.server = server;
    }

    /* JADX INFO: renamed from: u */
    public static void m104018u(LoadActivity loadActivity, StringResource stringResource) {
        loadActivity.stringResource = stringResource;
    }
}
