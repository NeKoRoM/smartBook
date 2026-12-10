package com.kursx.smartbook.cards;

import com.kursx.smartbook.ads.interstitial.IronSourceInterstitialAds;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes.dex */
@DaggerGenerated
@QualifierMetadata
public final class WordCreatingActivity_MembersInjector implements MembersInjector<WordCreatingActivity> {
    /* JADX INFO: renamed from: a */
    public static void m100687a(WordCreatingActivity wordCreatingActivity, Colors colors) {
        wordCreatingActivity.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m100688b(WordCreatingActivity wordCreatingActivity, FilesManager filesManager) {
        wordCreatingActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: c */
    public static void m100689c(WordCreatingActivity wordCreatingActivity, IronSourceInterstitialAds ironSourceInterstitialAds) {
        wordCreatingActivity.ironSourceInterstitialAds = ironSourceInterstitialAds;
    }

    /* JADX INFO: renamed from: d */
    public static void m100690d(WordCreatingActivity wordCreatingActivity, LanguageStorage languageStorage) {
        wordCreatingActivity.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: e */
    public static void m100691e(WordCreatingActivity wordCreatingActivity, NetworkManager networkManager) {
        wordCreatingActivity.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: f */
    public static void m100692f(WordCreatingActivity wordCreatingActivity, Preferences preferences) {
        wordCreatingActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: g */
    public static void m100693g(WordCreatingActivity wordCreatingActivity, WordCreatingPresenter wordCreatingPresenter) {
        wordCreatingActivity.presenter = wordCreatingPresenter;
    }

    /* JADX INFO: renamed from: h */
    public static void m100694h(WordCreatingActivity wordCreatingActivity, RecommendationsRepository recommendationsRepository) {
        wordCreatingActivity.recommendationsRepository = recommendationsRepository;
    }

    /* JADX INFO: renamed from: i */
    public static void m100695i(WordCreatingActivity wordCreatingActivity, FirebaseRemoteConfig firebaseRemoteConfig) {
        wordCreatingActivity.remoteConfig = firebaseRemoteConfig;
    }

    /* JADX INFO: renamed from: j */
    public static void m100696j(WordCreatingActivity wordCreatingActivity, Router router) {
        wordCreatingActivity.router = router;
    }

    /* JADX INFO: renamed from: k */
    public static void m100697k(WordCreatingActivity wordCreatingActivity, Server server) {
        wordCreatingActivity.com.ironsource.zk.a java.lang.String = server;
    }

    /* JADX INFO: renamed from: l */
    public static void m100698l(WordCreatingActivity wordCreatingActivity, SynchronizationPossibilities synchronizationPossibilities) {
        wordCreatingActivity.synchronizationPossibilities = synchronizationPossibilities;
    }

    /* JADX INFO: renamed from: m */
    public static void m100699m(WordCreatingActivity wordCreatingActivity, TranslationManager translationManager) {
        wordCreatingActivity.translationManager = translationManager;
    }

    /* JADX INFO: renamed from: n */
    public static void m100700n(WordCreatingActivity wordCreatingActivity, TTS tts) {
        wordCreatingActivity.tts = tts;
    }
}
