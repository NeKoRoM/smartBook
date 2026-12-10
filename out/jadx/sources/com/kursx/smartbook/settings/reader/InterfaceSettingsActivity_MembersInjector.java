package com.kursx.smartbook.settings.reader;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.provider.translation.OnlineTranslationProvider;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class InterfaceSettingsActivity_MembersInjector implements MembersInjector<InterfaceSettingsActivity> {
    /* JADX INFO: renamed from: a */
    public static void m107497a(InterfaceSettingsActivity interfaceSettingsActivity, Colors colors) {
        interfaceSettingsActivity.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m107498b(InterfaceSettingsActivity interfaceSettingsActivity, FilesManager filesManager) {
        interfaceSettingsActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: c */
    public static void m107499c(InterfaceSettingsActivity interfaceSettingsActivity, KnownWordsRepository knownWordsRepository) {
        interfaceSettingsActivity.knownWordsRepository = knownWordsRepository;
    }

    /* JADX INFO: renamed from: d */
    public static void m107500d(InterfaceSettingsActivity interfaceSettingsActivity, NetworkManager networkManager) {
        interfaceSettingsActivity.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: e */
    public static void m107501e(InterfaceSettingsActivity interfaceSettingsActivity, OnlineTranslationProvider onlineTranslationProvider) {
        interfaceSettingsActivity.onlineTranslationProvider = onlineTranslationProvider;
    }

    /* JADX INFO: renamed from: f */
    public static void m107502f(InterfaceSettingsActivity interfaceSettingsActivity, Provider provider) {
        interfaceSettingsActivity.paragraphConfigurator = provider;
    }

    /* JADX INFO: renamed from: g */
    public static void m107503g(InterfaceSettingsActivity interfaceSettingsActivity, Preferences preferences) {
        interfaceSettingsActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: h */
    public static void m107504h(InterfaceSettingsActivity interfaceSettingsActivity, PurchasesChecker purchasesChecker) {
        interfaceSettingsActivity.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: i */
    public static void m107505i(InterfaceSettingsActivity interfaceSettingsActivity, ReadingTimeRepository readingTimeRepository) {
        interfaceSettingsActivity.readingTimeRepository = readingTimeRepository;
    }

    /* JADX INFO: renamed from: j */
    public static void m107506j(InterfaceSettingsActivity interfaceSettingsActivity, RecommendationsRepository recommendationsRepository) {
        interfaceSettingsActivity.recommendationsRepository = recommendationsRepository;
    }

    /* JADX INFO: renamed from: k */
    public static void m107507k(InterfaceSettingsActivity interfaceSettingsActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        interfaceSettingsActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: l */
    public static void m107508l(InterfaceSettingsActivity interfaceSettingsActivity, Router router) {
        interfaceSettingsActivity.router = router;
    }

    /* JADX INFO: renamed from: m */
    public static void m107509m(InterfaceSettingsActivity interfaceSettingsActivity, Server server) {
        interfaceSettingsActivity.server = server;
    }

    /* JADX INFO: renamed from: n */
    public static void m107510n(InterfaceSettingsActivity interfaceSettingsActivity, ABTesting aBTesting) {
        interfaceSettingsActivity.settings = aBTesting;
    }

    /* JADX INFO: renamed from: o */
    public static void m107511o(InterfaceSettingsActivity interfaceSettingsActivity, StringResource stringResource) {
        interfaceSettingsActivity.stringResource = stringResource;
    }

    /* JADX INFO: renamed from: p */
    public static void m107512p(InterfaceSettingsActivity interfaceSettingsActivity, TranslateInspector translateInspector) {
        interfaceSettingsActivity.translateInspector = translateInspector;
    }

    /* JADX INFO: renamed from: q */
    public static void m107513q(InterfaceSettingsActivity interfaceSettingsActivity, TranslationManager translationManager) {
        interfaceSettingsActivity.translationManager = translationManager;
    }

    /* JADX INFO: renamed from: r */
    public static void m107514r(InterfaceSettingsActivity interfaceSettingsActivity, TTS tts) {
        interfaceSettingsActivity.tts = tts;
    }

    /* JADX INFO: renamed from: s */
    public static void m107515s(InterfaceSettingsActivity interfaceSettingsActivity, WordSelector wordSelector) {
        interfaceSettingsActivity.wordSelector = wordSelector;
    }
}
