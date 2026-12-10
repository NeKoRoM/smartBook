package com.kursx.smartbook.reader.provider.reader_model;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14330zk;
import com.kursx.smartbook.book.text.FileParser;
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
import com.kursx.smartbook.reader.adapter.FB2ReaderAdapter;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.item.ReaderItem;
import com.kursx.smartbook.reader.provider.source.FB2ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.reader.provider.translation.OnlineTranslationProvider;
import com.kursx.smartbook.reader.provider.translation.XmlOfflineTranslationProvider;
import com.kursx.smartbook.reader.provider.translation.XmlOfflineTranslator;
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
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.assisted.AssistedFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001aBç\u0001\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0014¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0014¢\u0006\u0004\b>\u0010?JI\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00020L2\u0006\u0010A\u001a\u00020@2\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0B2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bM\u0010NR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b>\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b;\u0010\\\u001a\u0004\b]\u0010^R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006b"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState;", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "Lcom/kursx/smartbook/reader/item/ReaderItem;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "viewController", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/db/dao/WordSelector;", "wordSelector", "Lcom/kursx/smartbook/server/EmphasisM;", "emphasisM", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsManager", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/export/reword/ReWordApi;", "reWordDao", "Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "onlineTranslationProvider", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "<init>", "(Lcom/kursx/smartbook/db/book/ChapterModel;Lkotlinx/coroutines/flow/MutableSharedFlow;Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/db/dao/WordSelector;Lcom/kursx/smartbook/server/EmphasisM;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/export/reword/ReWordApi;Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;)V", "Lcom/kursx/smartbook/reader/provider/source/FB2ChapterTextProvider;", "E", "()Lcom/kursx/smartbook/reader/provider/source/FB2ChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "C", "()Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "sendEvent", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "speakingController", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "recycledViewPool", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "A", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "B", "Lcom/kursx/smartbook/db/dao/BooksDao;", "getBooksDao", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "Lcom/kursx/smartbook/db/dao/WordSelector;", "getWordSelector", "()Lcom/kursx/smartbook/db/dao/WordSelector;", "D", "Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "Lcom/kursx/smartbook/translation/TranslationManager;", "getTranslationManager", "()Lcom/kursx/smartbook/translation/TranslationManager;", "F", "Lcom/kursx/smartbook/shared/StringResource;", "Factory", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Fb2ReaderUIState extends ReaderUIState<ReaderItem> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final WordSelector wordSelector;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final OnlineTranslationProvider onlineTranslationProvider;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "Lcom/kursx/smartbook/reader/provider/reader_model/BaseFactory;", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState;", "<init>", "()V", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public static abstract class Factory implements BaseFactory<Fb2ReaderUIState> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fb2ReaderUIState(ChapterModel chapterModel, MutableSharedFlow viewController, CoroutineScope viewModelScope, Context context, Preferences prefs, TranslateInspector translateInspector, FilesManager filesManager, BookmarksDao bookmarksDao, BooksDao booksDao, TTS tts, Server server, NetworkManager networkManager, WordSelector wordSelector, EmphasisM emphasisM, RecommendationsRepository recommendationsManager, Colors colors, FirebaseRemoteConfig remoteConfig, ReWordApi reWordDao, OnlineTranslationProvider onlineTranslationProvider, ABTesting abTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, KnownWordsRepository knownWordsRepository, WordsRepository wordsRepository) {
        super(prefs, translateInspector, filesManager, chapterModel, bookmarksDao, tts, viewController, readingTimeRepository, server, networkManager, emphasisM, recommendationsManager, wordsRepository, colors, remoteConfig, viewModelScope, knownWordsRepository, router, abTesting, reWordDao);
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(viewController, "viewController");
        Intrinsics.m151744j(viewModelScope, "viewModelScope");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(wordSelector, "wordSelector");
        Intrinsics.m151744j(emphasisM, "emphasisM");
        Intrinsics.m151744j(recommendationsManager, "recommendationsManager");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(reWordDao, "reWordDao");
        Intrinsics.m151744j(onlineTranslationProvider, "onlineTranslationProvider");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        this.context = context;
        this.booksDao = booksDao;
        this.wordSelector = wordSelector;
        this.onlineTranslationProvider = onlineTranslationProvider;
        this.translationManager = translationManager;
        this.stringResource = stringResource;
    }

    @Override // com.kursx.smartbook.reader.provider.reader_model.ReaderUIState
    /* JADX INFO: renamed from: C */
    protected ChapterTranslationProvider mo105639C() {
        XmlOfflineTranslator xmlOfflineTranslator = new XmlOfflineTranslator(getChapterModel().getBookEntity(), getFilesManager(), this.context);
        return xmlOfflineTranslator.getIsUseOffline() ? new XmlOfflineTranslationProvider(getTranslateInspector(), xmlOfflineTranslator, getCom.ironsource.zk.a java.lang.String(), getNetworkManager(), getRemoteConfig(), getRecommendationsRepository(), this.translationManager, this.stringResource) : this.onlineTranslationProvider;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kursx.smartbook.reader.provider.reader_model.ReaderUIState
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public FB2ChapterTextProvider mo105638A() {
        return new FB2ChapterTextProvider(FileParser.f106021a.m100332c(getFilesManager().m101111f(getChapterModel().getBookmark().getBookFilename())), getChapterModel().getBookEntity(), getChapterModel().getBookmark());
    }

    @Override // com.kursx.smartbook.reader.provider.reader_model.ReaderUIState
    /* JADX INFO: renamed from: d */
    public ReaderAdapter mo105642d(TranslateButtonController translateButtonController, Function1 sendEvent, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool, ParagraphConfigurator paragraphConfigurator) {
        Intrinsics.m151744j(translateButtonController, "translateButtonController");
        Intrinsics.m151744j(sendEvent, "sendEvent");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(recycledViewPool, "recycledViewPool");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        return new FB2ReaderAdapter(translateButtonController, this, m105677v(), m105679x(), getCom.ironsource.zk.a java.lang.String(), sendEvent, getSettings(), getRecommendationsRepository(), getWordsRepository(), speakingController, recycledViewPool, paragraphConfigurator);
    }
}
