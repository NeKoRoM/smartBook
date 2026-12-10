package com.kursx.smartbook.reader.provider.reader_model;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.export.reword.ReWordApi;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.provider.translation.OnlineTranslationProvider;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28450SbReaderUIState_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113805a;

    /* JADX INFO: renamed from: b */
    private final Provider f113806b;

    /* JADX INFO: renamed from: c */
    private final Provider f113807c;

    /* JADX INFO: renamed from: d */
    private final Provider f113808d;

    /* JADX INFO: renamed from: e */
    private final Provider f113809e;

    /* JADX INFO: renamed from: f */
    private final Provider f113810f;

    /* JADX INFO: renamed from: g */
    private final Provider f113811g;

    /* JADX INFO: renamed from: h */
    private final Provider f113812h;

    /* JADX INFO: renamed from: i */
    private final Provider f113813i;

    /* JADX INFO: renamed from: j */
    private final Provider f113814j;

    /* JADX INFO: renamed from: k */
    private final Provider f113815k;

    /* JADX INFO: renamed from: l */
    private final Provider f113816l;

    /* JADX INFO: renamed from: m */
    private final Provider f113817m;

    /* JADX INFO: renamed from: n */
    private final Provider f113818n;

    /* JADX INFO: renamed from: o */
    private final Provider f113819o;

    /* JADX INFO: renamed from: p */
    private final Provider f113820p;

    /* JADX INFO: renamed from: q */
    private final Provider f113821q;

    /* JADX INFO: renamed from: r */
    private final Provider f113822r;

    /* JADX INFO: renamed from: s */
    private final Provider f113823s;

    /* JADX INFO: renamed from: t */
    private final Provider f113824t;

    /* JADX INFO: renamed from: u */
    private final Provider f113825u;

    /* JADX INFO: renamed from: v */
    private final Provider f113826v;

    /* JADX INFO: renamed from: b */
    public static SbReaderUIState m105687b(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope, Preferences preferences, TranslateInspector translateInspector, FilesManager filesManager, BookmarksDao bookmarksDao, BooksDao booksDao, TTS tts, Server server, NetworkManager networkManager, WordSelector wordSelector, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, Colors colors, FirebaseRemoteConfig firebaseRemoteConfig, ReWordApi reWordApi, OnlineTranslationProvider onlineTranslationProvider, ABTesting aBTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository) {
        return new SbReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, preferences, translateInspector, filesManager, bookmarksDao, booksDao, tts, server, networkManager, wordSelector, emphasisM, recommendationsRepository, colors, firebaseRemoteConfig, reWordApi, onlineTranslationProvider, aBTesting, translationManager, router, readingTimeRepository, stringResource, knownWordsRepository, wordsRepository);
    }

    /* JADX INFO: renamed from: a */
    public SbReaderUIState m105688a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return m105687b(chapterModel, mutableSharedFlow, coroutineScope, (Preferences) this.f113805a.get(), (TranslateInspector) this.f113806b.get(), (FilesManager) this.f113807c.get(), (BookmarksDao) this.f113808d.get(), (BooksDao) this.f113809e.get(), (TTS) this.f113810f.get(), (Server) this.f113811g.get(), (NetworkManager) this.f113812h.get(), (WordSelector) this.f113813i.get(), (EmphasisM) this.f113814j.get(), (RecommendationsRepository) this.f113815k.get(), (Colors) this.f113816l.get(), (FirebaseRemoteConfig) this.f113817m.get(), (ReWordApi) this.f113818n.get(), (OnlineTranslationProvider) this.f113819o.get(), (ABTesting) this.f113820p.get(), (TranslationManager) this.f113821q.get(), (Router) this.f113822r.get(), (ReadingTimeRepository) this.f113823s.get(), (StringResource) this.f113824t.get(), (KnownWordsRepository) this.f113825u.get(), (WordsRepository) this.f113826v.get());
    }
}
