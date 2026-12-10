package com.kursx.smartbook.offline;

import androidx.work.WorkManager;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class OfflineLoaderDialog_MembersInjector implements MembersInjector<OfflineLoaderDialog> {
    /* JADX INFO: renamed from: a */
    public static void m104354a(OfflineLoaderDialog offlineLoaderDialog, AnalyticsImpl analyticsImpl) {
        offlineLoaderDialog.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m104355b(OfflineLoaderDialog offlineLoaderDialog, CoroutineScope coroutineScope) {
        offlineLoaderDialog.applicationScope = coroutineScope;
    }

    /* JADX INFO: renamed from: c */
    public static void m104356c(OfflineLoaderDialog offlineLoaderDialog, DatabaseHelper databaseHelper) {
        offlineLoaderDialog.databaseHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: d */
    public static void m104357d(OfflineLoaderDialog offlineLoaderDialog, DirectoriesManager directoriesManager) {
        offlineLoaderDialog.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: e */
    public static void m104358e(OfflineLoaderDialog offlineLoaderDialog, EncrDataImpl encrDataImpl) {
        offlineLoaderDialog.encrData = encrDataImpl;
    }

    /* JADX INFO: renamed from: f */
    public static void m104359f(OfflineLoaderDialog offlineLoaderDialog, EpubReaderUIState.Factory factory) {
        offlineLoaderDialog.epubReaderFactory = factory;
    }

    /* JADX INFO: renamed from: g */
    public static void m104360g(OfflineLoaderDialog offlineLoaderDialog, Fb2ReaderUIState.Factory factory) {
        offlineLoaderDialog.fb2ReaderFactory = factory;
    }

    /* JADX INFO: renamed from: h */
    public static void m104361h(OfflineLoaderDialog offlineLoaderDialog, FilesManager filesManager) {
        offlineLoaderDialog.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: i */
    public static void m104362i(OfflineLoaderDialog offlineLoaderDialog, GoogleOfflineTranslator googleOfflineTranslator) {
        offlineLoaderDialog.googleOfflineTranslator = googleOfflineTranslator;
    }

    /* JADX INFO: renamed from: j */
    public static void m104363j(OfflineLoaderDialog offlineLoaderDialog, NetworkManager networkManager) {
        offlineLoaderDialog.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: k */
    public static void m104364k(OfflineLoaderDialog offlineLoaderDialog, NotTranslatableRepository notTranslatableRepository) {
        offlineLoaderDialog.notTranslatableRepository = notTranslatableRepository;
    }

    /* JADX INFO: renamed from: l */
    public static void m104365l(OfflineLoaderDialog offlineLoaderDialog, OfflineTranslationRepository offlineTranslationRepository) {
        offlineLoaderDialog.offlineTranslationRepository = offlineTranslationRepository;
    }

    /* JADX INFO: renamed from: m */
    public static void m104366m(OfflineLoaderDialog offlineLoaderDialog, OldFb2ReaderUIState.Factory factory) {
        offlineLoaderDialog.oldFb2ReaderFactory = factory;
    }

    /* JADX INFO: renamed from: n */
    public static void m104367n(OfflineLoaderDialog offlineLoaderDialog, Preferences preferences) {
        offlineLoaderDialog.prefs = preferences;
    }

    /* JADX INFO: renamed from: o */
    public static void m104368o(OfflineLoaderDialog offlineLoaderDialog, PurchasesChecker purchasesChecker) {
        offlineLoaderDialog.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: p */
    public static void m104369p(OfflineLoaderDialog offlineLoaderDialog, FirebaseRemoteConfig firebaseRemoteConfig) {
        offlineLoaderDialog.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: q */
    public static void m104370q(OfflineLoaderDialog offlineLoaderDialog, Router router) {
        offlineLoaderDialog.router = router;
    }

    /* JADX INFO: renamed from: r */
    public static void m104371r(OfflineLoaderDialog offlineLoaderDialog, Sb2ReaderUIState.Factory factory) {
        offlineLoaderDialog.sb2ReaderFactory = factory;
    }

    /* JADX INFO: renamed from: s */
    public static void m104372s(OfflineLoaderDialog offlineLoaderDialog, SbReaderUIState.Factory factory) {
        offlineLoaderDialog.sbReaderFactory = factory;
    }

    /* JADX INFO: renamed from: t */
    public static void m104373t(OfflineLoaderDialog offlineLoaderDialog, Server server) {
        offlineLoaderDialog.server = server;
    }

    /* JADX INFO: renamed from: u */
    public static void m104374u(OfflineLoaderDialog offlineLoaderDialog, StringResource stringResource) {
        offlineLoaderDialog.stringResource = stringResource;
    }

    /* JADX INFO: renamed from: v */
    public static void m104375v(OfflineLoaderDialog offlineLoaderDialog, TextTranslationRepository textTranslationRepository) {
        offlineLoaderDialog.textTranslationRepository = textTranslationRepository;
    }

    /* JADX INFO: renamed from: w */
    public static void m104376w(OfflineLoaderDialog offlineLoaderDialog, TranslatorApiProvider translatorApiProvider) {
        offlineLoaderDialog.translatorApiProvider = translatorApiProvider;
    }

    /* JADX INFO: renamed from: x */
    public static void m104377x(OfflineLoaderDialog offlineLoaderDialog, TxtReaderUIState.Factory factory) {
        offlineLoaderDialog.txtReaderFactory = factory;
    }

    /* JADX INFO: renamed from: y */
    public static void m104378y(OfflineLoaderDialog offlineLoaderDialog, WorkManager workManager) {
        offlineLoaderDialog.workManager = workManager;
    }
}
