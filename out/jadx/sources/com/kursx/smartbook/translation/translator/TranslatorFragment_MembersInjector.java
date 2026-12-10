package com.kursx.smartbook.translation.translator;

import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.picker.TranslationPresenter;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class TranslatorFragment_MembersInjector implements MembersInjector<TranslatorFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110765a(TranslatorFragment translatorFragment, ABTesting aBTesting) {
        translatorFragment.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m110766b(TranslatorFragment translatorFragment, Colors colors) {
        translatorFragment.colors = colors;
    }

    /* JADX INFO: renamed from: c */
    public static void m110767c(TranslatorFragment translatorFragment, EncrDataImpl encrDataImpl) {
        translatorFragment.encrData = encrDataImpl;
    }

    /* JADX INFO: renamed from: d */
    public static void m110768d(TranslatorFragment translatorFragment, Lazy lazy) {
        translatorFragment.googleWordTranslator = lazy;
    }

    /* JADX INFO: renamed from: e */
    public static void m110769e(TranslatorFragment translatorFragment, LanguageStorage languageStorage) {
        translatorFragment.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: f */
    public static void m110770f(TranslatorFragment translatorFragment, PreferredLanguage preferredLanguage) {
        translatorFragment.preferredLanguage = preferredLanguage;
    }

    /* JADX INFO: renamed from: g */
    public static void m110771g(TranslatorFragment translatorFragment, Preferences preferences) {
        translatorFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: h */
    public static void m110772h(TranslatorFragment translatorFragment, TranslationPresenter translationPresenter) {
        translatorFragment.presenter = translationPresenter;
    }

    /* JADX INFO: renamed from: i */
    public static void m110773i(TranslatorFragment translatorFragment, Profile profile) {
        translatorFragment.profile = profile;
    }

    /* JADX INFO: renamed from: j */
    public static void m110774j(TranslatorFragment translatorFragment, PurchasesChecker purchasesChecker) {
        translatorFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: k */
    public static void m110775k(TranslatorFragment translatorFragment, Router router) {
        translatorFragment.router = router;
    }

    /* JADX INFO: renamed from: l */
    public static void m110776l(TranslatorFragment translatorFragment, Lazy lazy) {
        translatorFragment.translationManager = lazy;
    }

    /* JADX INFO: renamed from: m */
    public static void m110777m(TranslatorFragment translatorFragment, Lazy lazy) {
        translatorFragment.wordCardManagerButtonController = lazy;
    }
}
