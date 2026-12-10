package com.kursx.smartbook.reader.provider.reader_model;

import android.content.Context;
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

/* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28447Fb2ReaderUIState_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113688a;

    /* JADX INFO: renamed from: b */
    private final Provider f113689b;

    /* JADX INFO: renamed from: c */
    private final Provider f113690c;

    /* JADX INFO: renamed from: d */
    private final Provider f113691d;

    /* JADX INFO: renamed from: e */
    private final Provider f113692e;

    /* JADX INFO: renamed from: f */
    private final Provider f113693f;

    /* JADX INFO: renamed from: g */
    private final Provider f113694g;

    /* JADX INFO: renamed from: h */
    private final Provider f113695h;

    /* JADX INFO: renamed from: i */
    private final Provider f113696i;

    /* JADX INFO: renamed from: j */
    private final Provider f113697j;

    /* JADX INFO: renamed from: k */
    private final Provider f113698k;

    /* JADX INFO: renamed from: l */
    private final Provider f113699l;

    /* JADX INFO: renamed from: m */
    private final Provider f113700m;

    /* JADX INFO: renamed from: n */
    private final Provider f113701n;

    /* JADX INFO: renamed from: o */
    private final Provider f113702o;

    /* JADX INFO: renamed from: p */
    private final Provider f113703p;

    /* JADX INFO: renamed from: q */
    private final Provider f113704q;

    /* JADX INFO: renamed from: r */
    private final Provider f113705r;

    /* JADX INFO: renamed from: s */
    private final Provider f113706s;

    /* JADX INFO: renamed from: t */
    private final Provider f113707t;

    /* JADX INFO: renamed from: u */
    private final Provider f113708u;

    /* JADX INFO: renamed from: v */
    private final Provider f113709v;

    /* JADX INFO: renamed from: w */
    private final Provider f113710w;

    /* JADX INFO: renamed from: b */
    public static Fb2ReaderUIState m105647b(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope, Context context, Preferences preferences, TranslateInspector translateInspector, FilesManager filesManager, BookmarksDao bookmarksDao, BooksDao booksDao, TTS tts, Server server, NetworkManager networkManager, WordSelector wordSelector, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, Colors colors, FirebaseRemoteConfig firebaseRemoteConfig, ReWordApi reWordApi, OnlineTranslationProvider onlineTranslationProvider, ABTesting aBTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository) {
        return new Fb2ReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, context, preferences, translateInspector, filesManager, bookmarksDao, booksDao, tts, server, networkManager, wordSelector, emphasisM, recommendationsRepository, colors, firebaseRemoteConfig, reWordApi, onlineTranslationProvider, aBTesting, translationManager, router, readingTimeRepository, stringResource, knownWordsRepository, wordsRepository);
    }

    /* JADX INFO: renamed from: a */
    public Fb2ReaderUIState m105648a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return m105647b(chapterModel, mutableSharedFlow, coroutineScope, (Context) this.f113688a.get(), (Preferences) this.f113689b.get(), (TranslateInspector) this.f113690c.get(), (FilesManager) this.f113691d.get(), (BookmarksDao) this.f113692e.get(), (BooksDao) this.f113693f.get(), (TTS) this.f113694g.get(), (Server) this.f113695h.get(), (NetworkManager) this.f113696i.get(), (WordSelector) this.f113697j.get(), (EmphasisM) this.f113698k.get(), (RecommendationsRepository) this.f113699l.get(), (Colors) this.f113700m.get(), (FirebaseRemoteConfig) this.f113701n.get(), (ReWordApi) this.f113702o.get(), (OnlineTranslationProvider) this.f113703p.get(), (ABTesting) this.f113704q.get(), (TranslationManager) this.f113705r.get(), (Router) this.f113706s.get(), (ReadingTimeRepository) this.f113707t.get(), (StringResource) this.f113708u.get(), (KnownWordsRepository) this.f113709v.get(), (WordsRepository) this.f113710w.get());
    }
}
