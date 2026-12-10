package com.kursx.smartbook.reader.provider.reader_model;

import android.content.Context;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.export.reword.ReWordApi;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.repository.DividingRepository;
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

/* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28446EpubReaderUIState_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113656a;

    /* JADX INFO: renamed from: b */
    private final Provider f113657b;

    /* JADX INFO: renamed from: c */
    private final Provider f113658c;

    /* JADX INFO: renamed from: d */
    private final Provider f113659d;

    /* JADX INFO: renamed from: e */
    private final Provider f113660e;

    /* JADX INFO: renamed from: f */
    private final Provider f113661f;

    /* JADX INFO: renamed from: g */
    private final Provider f113662g;

    /* JADX INFO: renamed from: h */
    private final Provider f113663h;

    /* JADX INFO: renamed from: i */
    private final Provider f113664i;

    /* JADX INFO: renamed from: j */
    private final Provider f113665j;

    /* JADX INFO: renamed from: k */
    private final Provider f113666k;

    /* JADX INFO: renamed from: l */
    private final Provider f113667l;

    /* JADX INFO: renamed from: m */
    private final Provider f113668m;

    /* JADX INFO: renamed from: n */
    private final Provider f113669n;

    /* JADX INFO: renamed from: o */
    private final Provider f113670o;

    /* JADX INFO: renamed from: p */
    private final Provider f113671p;

    /* JADX INFO: renamed from: q */
    private final Provider f113672q;

    /* JADX INFO: renamed from: r */
    private final Provider f113673r;

    /* JADX INFO: renamed from: s */
    private final Provider f113674s;

    /* JADX INFO: renamed from: t */
    private final Provider f113675t;

    /* JADX INFO: renamed from: u */
    private final Provider f113676u;

    /* JADX INFO: renamed from: v */
    private final Provider f113677v;

    /* JADX INFO: renamed from: w */
    private final Provider f113678w;

    /* JADX INFO: renamed from: x */
    private final Provider f113679x;

    /* JADX INFO: renamed from: y */
    private final Provider f113680y;

    /* JADX INFO: renamed from: b */
    public static EpubReaderUIState m105643b(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope, Context context, CoroutineScope coroutineScope2, Preferences preferences, TranslateInspector translateInspector, FilesManager filesManager, BookmarksDao bookmarksDao, BooksDao booksDao, TTS tts, Server server, NetworkManager networkManager, WordSelector wordSelector, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, Colors colors, FirebaseRemoteConfig firebaseRemoteConfig, ReWordApi reWordApi, OnlineTranslationProvider onlineTranslationProvider, ABTesting aBTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository, DividingRepository dividingRepository) {
        return new EpubReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, context, coroutineScope2, preferences, translateInspector, filesManager, bookmarksDao, booksDao, tts, server, networkManager, wordSelector, emphasisM, recommendationsRepository, colors, firebaseRemoteConfig, reWordApi, onlineTranslationProvider, aBTesting, translationManager, router, readingTimeRepository, stringResource, knownWordsRepository, wordsRepository, dividingRepository);
    }

    /* JADX INFO: renamed from: a */
    public EpubReaderUIState m105644a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return m105643b(chapterModel, mutableSharedFlow, coroutineScope, (Context) this.f113656a.get(), (CoroutineScope) this.f113657b.get(), (Preferences) this.f113658c.get(), (TranslateInspector) this.f113659d.get(), (FilesManager) this.f113660e.get(), (BookmarksDao) this.f113661f.get(), (BooksDao) this.f113662g.get(), (TTS) this.f113663h.get(), (Server) this.f113664i.get(), (NetworkManager) this.f113665j.get(), (WordSelector) this.f113666k.get(), (EmphasisM) this.f113667l.get(), (RecommendationsRepository) this.f113668m.get(), (Colors) this.f113669n.get(), (FirebaseRemoteConfig) this.f113670o.get(), (ReWordApi) this.f113671p.get(), (OnlineTranslationProvider) this.f113672q.get(), (ABTesting) this.f113673r.get(), (TranslationManager) this.f113674s.get(), (Router) this.f113675t.get(), (ReadingTimeRepository) this.f113676u.get(), (StringResource) this.f113677v.get(), (KnownWordsRepository) this.f113678w.get(), (WordsRepository) this.f113679x.get(), (DividingRepository) this.f113680y.get());
    }
}
