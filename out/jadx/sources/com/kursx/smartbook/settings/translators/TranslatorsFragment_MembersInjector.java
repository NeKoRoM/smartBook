package com.kursx.smartbook.settings.translators;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.translators.p221vm.TranslatorsViewModel;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class TranslatorsFragment_MembersInjector implements MembersInjector<TranslatorsFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107791a(TranslatorsFragment translatorsFragment, TranslatorsAdapter translatorsAdapter) {
        translatorsFragment.adapter = translatorsAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m107792b(TranslatorsFragment translatorsFragment, EncrDataImpl encrDataImpl) {
        translatorsFragment.encrData = encrDataImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m107793c(TranslatorsFragment translatorsFragment, TranslatorsViewModel.Factory factory) {
        translatorsFragment.factory = factory;
    }

    /* JADX INFO: renamed from: d */
    public static void m107794d(TranslatorsFragment translatorsFragment, Preferences preferences) {
        translatorsFragment.preferences = preferences;
    }

    /* JADX INFO: renamed from: e */
    public static void m107795e(TranslatorsFragment translatorsFragment, PurchasesChecker purchasesChecker) {
        translatorsFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: f */
    public static void m107796f(TranslatorsFragment translatorsFragment, QuestionLinksImpl questionLinksImpl) {
        translatorsFragment.questionLinks = questionLinksImpl;
    }

    /* JADX INFO: renamed from: g */
    public static void m107797g(TranslatorsFragment translatorsFragment, Router router) {
        translatorsFragment.router = router;
    }
}
