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

/* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28451TxtReaderUIState_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113833a;

    /* JADX INFO: renamed from: b */
    private final Provider f113834b;

    /* JADX INFO: renamed from: c */
    private final Provider f113835c;

    /* JADX INFO: renamed from: d */
    private final Provider f113836d;

    /* JADX INFO: renamed from: e */
    private final Provider f113837e;

    /* JADX INFO: renamed from: f */
    private final Provider f113838f;

    /* JADX INFO: renamed from: g */
    private final Provider f113839g;

    /* JADX INFO: renamed from: h */
    private final Provider f113840h;

    /* JADX INFO: renamed from: i */
    private final Provider f113841i;

    /* JADX INFO: renamed from: j */
    private final Provider f113842j;

    /* JADX INFO: renamed from: k */
    private final Provider f113843k;

    /* JADX INFO: renamed from: l */
    private final Provider f113844l;

    /* JADX INFO: renamed from: m */
    private final Provider f113845m;

    /* JADX INFO: renamed from: n */
    private final Provider f113846n;

    /* JADX INFO: renamed from: o */
    private final Provider f113847o;

    /* JADX INFO: renamed from: p */
    private final Provider f113848p;

    /* JADX INFO: renamed from: q */
    private final Provider f113849q;

    /* JADX INFO: renamed from: r */
    private final Provider f113850r;

    /* JADX INFO: renamed from: s */
    private final Provider f113851s;

    /* JADX INFO: renamed from: t */
    private final Provider f113852t;

    /* JADX INFO: renamed from: u */
    private final Provider f113853u;

    /* JADX INFO: renamed from: v */
    private final Provider f113854v;

    /* JADX INFO: renamed from: b */
    public static TxtReaderUIState m105692b(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope, Preferences preferences, TranslateInspector translateInspector, FilesManager filesManager, BookmarksDao bookmarksDao, BooksDao booksDao, TTS tts, Server server, NetworkManager networkManager, WordSelector wordSelector, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, Colors colors, FirebaseRemoteConfig firebaseRemoteConfig, ReWordApi reWordApi, OnlineTranslationProvider onlineTranslationProvider, ABTesting aBTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository) {
        return new TxtReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, preferences, translateInspector, filesManager, bookmarksDao, booksDao, tts, server, networkManager, wordSelector, emphasisM, recommendationsRepository, colors, firebaseRemoteConfig, reWordApi, onlineTranslationProvider, aBTesting, translationManager, router, readingTimeRepository, stringResource, knownWordsRepository, wordsRepository);
    }

    /* JADX INFO: renamed from: a */
    public TxtReaderUIState m105693a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return m105692b(chapterModel, mutableSharedFlow, coroutineScope, (Preferences) this.f113833a.get(), (TranslateInspector) this.f113834b.get(), (FilesManager) this.f113835c.get(), (BookmarksDao) this.f113836d.get(), (BooksDao) this.f113837e.get(), (TTS) this.f113838f.get(), (Server) this.f113839g.get(), (NetworkManager) this.f113840h.get(), (WordSelector) this.f113841i.get(), (EmphasisM) this.f113842j.get(), (RecommendationsRepository) this.f113843k.get(), (Colors) this.f113844l.get(), (FirebaseRemoteConfig) this.f113845m.get(), (ReWordApi) this.f113846n.get(), (OnlineTranslationProvider) this.f113847o.get(), (ABTesting) this.f113848p.get(), (TranslationManager) this.f113849q.get(), (Router) this.f113850r.get(), (ReadingTimeRepository) this.f113851s.get(), (StringResource) this.f113852t.get(), (KnownWordsRepository) this.f113853u.get(), (WordsRepository) this.f113854v.get());
    }
}
