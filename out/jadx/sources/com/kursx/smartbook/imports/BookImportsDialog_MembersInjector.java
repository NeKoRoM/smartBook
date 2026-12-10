package com.kursx.smartbook.imports;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes8.dex */
@DaggerGenerated
@QualifierMetadata
public final class BookImportsDialog_MembersInjector implements MembersInjector<BookImportsDialog> {
    /* JADX INFO: renamed from: a */
    public static void m103639a(BookImportsDialog bookImportsDialog, AnalyticsImpl analyticsImpl) {
        bookImportsDialog.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: b */
    public static void m103640b(BookImportsDialog bookImportsDialog, Backends backends) {
        bookImportsDialog.backends = backends;
    }

    /* JADX INFO: renamed from: c */
    public static void m103641c(BookImportsDialog bookImportsDialog, FileSystemStateManager fileSystemStateManager) {
        bookImportsDialog.fileSystemStateManager = fileSystemStateManager;
    }

    /* JADX INFO: renamed from: d */
    public static void m103642d(BookImportsDialog bookImportsDialog, PdfDialog pdfDialog) {
        bookImportsDialog.pdfDialog = pdfDialog;
    }

    /* JADX INFO: renamed from: e */
    public static void m103643e(BookImportsDialog bookImportsDialog, Preferences preferences) {
        bookImportsDialog.prefs = preferences;
    }

    /* JADX INFO: renamed from: f */
    public static void m103644f(BookImportsDialog bookImportsDialog, PurchasesChecker purchasesChecker) {
        bookImportsDialog.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: g */
    public static void m103645g(BookImportsDialog bookImportsDialog, RegionManagerImpl regionManagerImpl) {
        bookImportsDialog.regionManager = regionManagerImpl;
    }

    /* JADX INFO: renamed from: h */
    public static void m103646h(BookImportsDialog bookImportsDialog, FirebaseRemoteConfig firebaseRemoteConfig) {
        bookImportsDialog.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: i */
    public static void m103647i(BookImportsDialog bookImportsDialog, Router router) {
        bookImportsDialog.router = router;
    }
}
