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

/* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28448OldFb2ReaderUIState_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113720a;

    /* JADX INFO: renamed from: b */
    private final Provider f113721b;

    /* JADX INFO: renamed from: c */
    private final Provider f113722c;

    /* JADX INFO: renamed from: d */
    private final Provider f113723d;

    /* JADX INFO: renamed from: e */
    private final Provider f113724e;

    /* JADX INFO: renamed from: f */
    private final Provider f113725f;

    /* JADX INFO: renamed from: g */
    private final Provider f113726g;

    /* JADX INFO: renamed from: h */
    private final Provider f113727h;

    /* JADX INFO: renamed from: i */
    private final Provider f113728i;

    /* JADX INFO: renamed from: j */
    private final Provider f113729j;

    /* JADX INFO: renamed from: k */
    private final Provider f113730k;

    /* JADX INFO: renamed from: l */
    private final Provider f113731l;

    /* JADX INFO: renamed from: m */
    private final Provider f113732m;

    /* JADX INFO: renamed from: n */
    private final Provider f113733n;

    /* JADX INFO: renamed from: o */
    private final Provider f113734o;

    /* JADX INFO: renamed from: p */
    private final Provider f113735p;

    /* JADX INFO: renamed from: q */
    private final Provider f113736q;

    /* JADX INFO: renamed from: r */
    private final Provider f113737r;

    /* JADX INFO: renamed from: s */
    private final Provider f113738s;

    /* JADX INFO: renamed from: t */
    private final Provider f113739t;

    /* JADX INFO: renamed from: u */
    private final Provider f113740u;

    /* JADX INFO: renamed from: v */
    private final Provider f113741v;

    /* JADX INFO: renamed from: w */
    private final Provider f113742w;

    /* JADX INFO: renamed from: x */
    private final Provider f113743x;

    /* JADX INFO: renamed from: y */
    private final Provider f113744y;

    /* JADX INFO: renamed from: b */
    public static OldFb2ReaderUIState m105652b(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope, Context context, CoroutineScope coroutineScope2, Preferences preferences, TranslateInspector translateInspector, FilesManager filesManager, BookmarksDao bookmarksDao, BooksDao booksDao, TTS tts, Server server, NetworkManager networkManager, WordSelector wordSelector, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, Colors colors, FirebaseRemoteConfig firebaseRemoteConfig, ReWordApi reWordApi, OnlineTranslationProvider onlineTranslationProvider, ABTesting aBTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository, DividingRepository dividingRepository) {
        return new OldFb2ReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, context, coroutineScope2, preferences, translateInspector, filesManager, bookmarksDao, booksDao, tts, server, networkManager, wordSelector, emphasisM, recommendationsRepository, colors, firebaseRemoteConfig, reWordApi, onlineTranslationProvider, aBTesting, translationManager, router, readingTimeRepository, stringResource, knownWordsRepository, wordsRepository, dividingRepository);
    }

    /* JADX INFO: renamed from: a */
    public OldFb2ReaderUIState m105653a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return m105652b(chapterModel, mutableSharedFlow, coroutineScope, (Context) this.f113720a.get(), (CoroutineScope) this.f113721b.get(), (Preferences) this.f113722c.get(), (TranslateInspector) this.f113723d.get(), (FilesManager) this.f113724e.get(), (BookmarksDao) this.f113725f.get(), (BooksDao) this.f113726g.get(), (TTS) this.f113727h.get(), (Server) this.f113728i.get(), (NetworkManager) this.f113729j.get(), (WordSelector) this.f113730k.get(), (EmphasisM) this.f113731l.get(), (RecommendationsRepository) this.f113732m.get(), (Colors) this.f113733n.get(), (FirebaseRemoteConfig) this.f113734o.get(), (ReWordApi) this.f113735p.get(), (OnlineTranslationProvider) this.f113736q.get(), (ABTesting) this.f113737r.get(), (TranslationManager) this.f113738s.get(), (Router) this.f113739t.get(), (ReadingTimeRepository) this.f113740u.get(), (StringResource) this.f113741v.get(), (KnownWordsRepository) this.f113742w.get(), (WordsRepository) this.f113743x.get(), (DividingRepository) this.f113744y.get());
    }
}
