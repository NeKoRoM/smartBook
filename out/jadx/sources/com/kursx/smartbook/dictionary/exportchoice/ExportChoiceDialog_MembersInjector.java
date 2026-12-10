package com.kursx.smartbook.dictionary.exportchoice;

import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class ExportChoiceDialog_MembersInjector implements MembersInjector<ExportChoiceDialog> {
    /* JADX INFO: renamed from: a */
    public static void m102360a(ExportChoiceDialog exportChoiceDialog, AnkiApi ankiApi) {
        exportChoiceDialog.ankiApi = ankiApi;
    }

    /* JADX INFO: renamed from: b */
    public static void m102361b(ExportChoiceDialog exportChoiceDialog, Preferences preferences) {
        exportChoiceDialog.prefs = preferences;
    }

    /* JADX INFO: renamed from: c */
    public static void m102362c(ExportChoiceDialog exportChoiceDialog, PurchasesChecker purchasesChecker) {
        exportChoiceDialog.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: d */
    public static void m102363d(ExportChoiceDialog exportChoiceDialog, Router router) {
        exportChoiceDialog.router = router;
    }

    /* JADX INFO: renamed from: e */
    public static void m102364e(ExportChoiceDialog exportChoiceDialog, ExportChoiceViewModel.Factory factory) {
        exportChoiceDialog.viewModelFactory = factory;
    }
}
