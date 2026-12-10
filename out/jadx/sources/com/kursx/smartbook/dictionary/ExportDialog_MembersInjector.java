package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.anki.AnkiExport;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class ExportDialog_MembersInjector implements MembersInjector<ExportDialog> {
    /* JADX INFO: renamed from: a */
    public static void m102215a(ExportDialog exportDialog, AnkiApi ankiApi) {
        exportDialog.ankiApi = ankiApi;
    }

    /* JADX INFO: renamed from: b */
    public static void m102216b(ExportDialog exportDialog, AnkiExport ankiExport) {
        exportDialog.ankiExport = ankiExport;
    }

    /* JADX INFO: renamed from: c */
    public static void m102217c(ExportDialog exportDialog, CoroutineScope coroutineScope) {
        exportDialog.applicationScope = coroutineScope;
    }

    /* JADX INFO: renamed from: d */
    public static void m102218d(ExportDialog exportDialog, DatabaseHelper databaseHelper) {
        exportDialog.databaseHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: e */
    public static void m102219e(ExportDialog exportDialog, Preferences preferences) {
        exportDialog.prefs = preferences;
    }

    /* JADX INFO: renamed from: f */
    public static void m102220f(ExportDialog exportDialog, PurchasesChecker purchasesChecker) {
        exportDialog.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: g */
    public static void m102221g(ExportDialog exportDialog, ReWordDao reWordDao) {
        exportDialog.reWordDao = reWordDao;
    }

    /* JADX INFO: renamed from: h */
    public static void m102222h(ExportDialog exportDialog, Router router) {
        exportDialog.router = router;
    }

    /* JADX INFO: renamed from: i */
    public static void m102223i(ExportDialog exportDialog, SBWordsDao sBWordsDao) {
        exportDialog.sbWordsDao = sBWordsDao;
    }

    /* JADX INFO: renamed from: j */
    public static void m102224j(ExportDialog exportDialog, SDSynchronization sDSynchronization) {
        exportDialog.sdSynchronization = sDSynchronization;
    }

    /* JADX INFO: renamed from: k */
    public static void m102225k(ExportDialog exportDialog, WordSelector wordSelector) {
        exportDialog.wordSelector = wordSelector;
    }
}
