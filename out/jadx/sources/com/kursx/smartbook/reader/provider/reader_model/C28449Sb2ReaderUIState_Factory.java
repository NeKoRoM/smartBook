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

/* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28449Sb2ReaderUIState_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113777a;

    /* JADX INFO: renamed from: b */
    private final Provider f113778b;

    /* JADX INFO: renamed from: c */
    private final Provider f113779c;

    /* JADX INFO: renamed from: d */
    private final Provider f113780d;

    /* JADX INFO: renamed from: e */
    private final Provider f113781e;

    /* JADX INFO: renamed from: f */
    private final Provider f113782f;

    /* JADX INFO: renamed from: g */
    private final Provider f113783g;

    /* JADX INFO: renamed from: h */
    private final Provider f113784h;

    /* JADX INFO: renamed from: i */
    private final Provider f113785i;

    /* JADX INFO: renamed from: j */
    private final Provider f113786j;

    /* JADX INFO: renamed from: k */
    private final Provider f113787k;

    /* JADX INFO: renamed from: l */
    private final Provider f113788l;

    /* JADX INFO: renamed from: m */
    private final Provider f113789m;

    /* JADX INFO: renamed from: n */
    private final Provider f113790n;

    /* JADX INFO: renamed from: o */
    private final Provider f113791o;

    /* JADX INFO: renamed from: p */
    private final Provider f113792p;

    /* JADX INFO: renamed from: q */
    private final Provider f113793q;

    /* JADX INFO: renamed from: r */
    private final Provider f113794r;

    /* JADX INFO: renamed from: s */
    private final Provider f113795s;

    /* JADX INFO: renamed from: t */
    private final Provider f113796t;

    /* JADX INFO: renamed from: u */
    private final Provider f113797u;

    /* JADX INFO: renamed from: v */
    private final Provider f113798v;

    /* JADX INFO: renamed from: b */
    public static Sb2ReaderUIState m105683b(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope, Preferences preferences, TranslateInspector translateInspector, FilesManager filesManager, BookmarksDao bookmarksDao, BooksDao booksDao, TTS tts, Server server, NetworkManager networkManager, WordSelector wordSelector, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, Colors colors, FirebaseRemoteConfig firebaseRemoteConfig, ReWordApi reWordApi, OnlineTranslationProvider onlineTranslationProvider, ABTesting aBTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository) {
        return new Sb2ReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, preferences, translateInspector, filesManager, bookmarksDao, booksDao, tts, server, networkManager, wordSelector, emphasisM, recommendationsRepository, colors, firebaseRemoteConfig, reWordApi, onlineTranslationProvider, aBTesting, translationManager, router, readingTimeRepository, stringResource, knownWordsRepository, wordsRepository);
    }

    /* JADX INFO: renamed from: a */
    public Sb2ReaderUIState m105684a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return m105683b(chapterModel, mutableSharedFlow, coroutineScope, (Preferences) this.f113777a.get(), (TranslateInspector) this.f113778b.get(), (FilesManager) this.f113779c.get(), (BookmarksDao) this.f113780d.get(), (BooksDao) this.f113781e.get(), (TTS) this.f113782f.get(), (Server) this.f113783g.get(), (NetworkManager) this.f113784h.get(), (WordSelector) this.f113785i.get(), (EmphasisM) this.f113786j.get(), (RecommendationsRepository) this.f113787k.get(), (Colors) this.f113788l.get(), (FirebaseRemoteConfig) this.f113789m.get(), (ReWordApi) this.f113790n.get(), (OnlineTranslationProvider) this.f113791o.get(), (ABTesting) this.f113792p.get(), (TranslationManager) this.f113793q.get(), (Router) this.f113794r.get(), (ReadingTimeRepository) this.f113795s.get(), (StringResource) this.f113796t.get(), (KnownWordsRepository) this.f113797u.get(), (WordsRepository) this.f113798v.get());
    }
}
