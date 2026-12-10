package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.dictionary.adapters.RecommendationsAdapter;
import com.kursx.smartbook.dictionary.adapters.WordCardsAdapter;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class DictionaryFragment_MembersInjector implements MembersInjector<DictionaryFragment> {
    /* JADX INFO: renamed from: a */
    public static void m102122a(DictionaryFragment dictionaryFragment, WordCardsAdapter wordCardsAdapter) {
        dictionaryFragment.adapter = wordCardsAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m102123b(DictionaryFragment dictionaryFragment, AnalyticsImpl analyticsImpl) {
        dictionaryFragment.analytics = analyticsImpl;
    }

    /* JADX INFO: renamed from: c */
    public static void m102124c(DictionaryFragment dictionaryFragment, AnkiApi ankiApi) {
        dictionaryFragment.ankiApi = ankiApi;
    }

    /* JADX INFO: renamed from: d */
    public static void m102125d(DictionaryFragment dictionaryFragment, AnkiCardsDao ankiCardsDao) {
        dictionaryFragment.ankiCardsDao = ankiCardsDao;
    }

    /* JADX INFO: renamed from: e */
    public static void m102126e(DictionaryFragment dictionaryFragment, Colors colors) {
        dictionaryFragment.colors = colors;
    }

    /* JADX INFO: renamed from: f */
    public static void m102127f(DictionaryFragment dictionaryFragment, DatabaseHelper databaseHelper) {
        dictionaryFragment.dbHelper = databaseHelper;
    }

    /* JADX INFO: renamed from: g */
    public static void m102128g(DictionaryFragment dictionaryFragment, DirectoriesManager directoriesManager) {
        dictionaryFragment.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: h */
    public static void m102129h(DictionaryFragment dictionaryFragment, PreferredLanguage preferredLanguage) {
        dictionaryFragment.preferredLanguage = preferredLanguage;
    }

    /* JADX INFO: renamed from: i */
    public static void m102130i(DictionaryFragment dictionaryFragment, Preferences preferences) {
        dictionaryFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: j */
    public static void m102131j(DictionaryFragment dictionaryFragment, DictionaryMvpPresenter dictionaryMvpPresenter) {
        dictionaryFragment.presenter = dictionaryMvpPresenter;
    }

    /* JADX INFO: renamed from: k */
    public static void m102132k(DictionaryFragment dictionaryFragment, PurchasesChecker purchasesChecker) {
        dictionaryFragment.purchasesChecker = purchasesChecker;
    }

    /* JADX INFO: renamed from: l */
    public static void m102133l(DictionaryFragment dictionaryFragment, ReWordDao reWordDao) {
        dictionaryFragment.reWordDao = reWordDao;
    }

    /* JADX INFO: renamed from: m */
    public static void m102134m(DictionaryFragment dictionaryFragment, RecommendationsAdapter recommendationsAdapter) {
        dictionaryFragment.recommendationsAdapter = recommendationsAdapter;
    }

    /* JADX INFO: renamed from: n */
    public static void m102135n(DictionaryFragment dictionaryFragment, RecommendationsRepository recommendationsRepository) {
        dictionaryFragment.recommendationsManager = recommendationsRepository;
    }

    /* JADX INFO: renamed from: o */
    public static void m102136o(DictionaryFragment dictionaryFragment, Router router) {
        dictionaryFragment.router = router;
    }

    /* JADX INFO: renamed from: p */
    public static void m102137p(DictionaryFragment dictionaryFragment, SDSynchronization sDSynchronization) {
        dictionaryFragment.sdSynchronization = sDSynchronization;
    }

    /* JADX INFO: renamed from: q */
    public static void m102138q(DictionaryFragment dictionaryFragment, SDWordsDao sDWordsDao) {
        dictionaryFragment.sdWordsDao = sDWordsDao;
    }

    /* JADX INFO: renamed from: r */
    public static void m102139r(DictionaryFragment dictionaryFragment, Server server) {
        dictionaryFragment.com.ironsource.zk.a java.lang.String = server;
    }

    /* JADX INFO: renamed from: s */
    public static void m102140s(DictionaryFragment dictionaryFragment, SynchronizationPossibilities synchronizationPossibilities) {
        dictionaryFragment.synchronizationPossibilities = synchronizationPossibilities;
    }

    /* JADX INFO: renamed from: t */
    public static void m102141t(DictionaryFragment dictionaryFragment, TTS tts) {
        dictionaryFragment.tts = tts;
    }

    /* JADX INFO: renamed from: u */
    public static void m102142u(DictionaryFragment dictionaryFragment, WordSelector wordSelector) {
        dictionaryFragment.wordSelector = wordSelector;
    }

    /* JADX INFO: renamed from: v */
    public static void m102143v(DictionaryFragment dictionaryFragment, WordsDao wordsDao) {
        dictionaryFragment.wordsDao = wordsDao;
    }
}
