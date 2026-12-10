package com.kursx.smartbook.settings.reader;

import android.speech.tts.Voice;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14330zk;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.p211db.table.EmphasisEntity;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.item.ParagraphItem;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.reader.provider.translation.OnlineTranslationProvider;
import com.kursx.smartbook.reader.provider.translation.ParagraphTranslationProvider;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u00ad\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0014¢\u0006\u0004\b2\u00103JI\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020<2\u0006\u00105\u001a\u0002042\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000208062\u0006\u0010;\u001a\u00020:2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b2\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0017\u0010U\u001a\u00020P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T¨\u0006V"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/ReaderUIStateStub;", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "Lcom/kursx/smartbook/reader/item/ParagraphItem;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "readerVMEffectFlow", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "onlineTranslationProvider", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "recycledViewPool", "<init>", "(Lkotlinx/coroutines/flow/MutableSharedFlow;Landroidx/appcompat/app/AppCompatActivity;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/TTS;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;Landroidx/recyclerview/widget/RecyclerView;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/shared/StringResource;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;)V", "Lcom/kursx/smartbook/settings/reader/ChapterTextProviderStub;", "H", "()Lcom/kursx/smartbook/settings/reader/ChapterTextProviderStub;", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "C", "()Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "sendEvent", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "speakingController", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "A", "Landroidx/appcompat/app/AppCompatActivity;", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "B", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "getOnlineTranslationProvider", "()Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "D", "Lcom/kursx/smartbook/translation/TranslationManager;", "getTranslationManager", "()Lcom/kursx/smartbook/translation/TranslationManager;", "E", "Lcom/kursx/smartbook/shared/StringResource;", "Lcom/kursx/smartbook/settings/reader/SettingsReaderAdapter;", "F", "Lcom/kursx/smartbook/settings/reader/SettingsReaderAdapter;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Lcom/kursx/smartbook/settings/reader/SettingsReaderAdapter;", "adapter", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReaderUIStateStub extends ReaderUIState<ParagraphItem> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final AppCompatActivity activity;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final RecyclerView recyclerView;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final OnlineTranslationProvider onlineTranslationProvider;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final SettingsReaderAdapter adapter;

    public ReaderUIStateStub(MutableSharedFlow readerVMEffectFlow, AppCompatActivity activity, FirebaseRemoteConfig remoteConfig, Server server, Preferences prefs, Colors colors, FilesManager filesManager, final TTS tts, CoroutineScope coroutineScope, ParagraphConfigurator paragraphConfigurator, RecyclerView recyclerView, TranslateInspector translateInspector, OnlineTranslationProvider onlineTranslationProvider, NetworkManager networkManager, ABTesting abTesting, TranslationManager translationManager, Router router, ReadingTimeRepository readingTimeRepository, StringResource stringResource, RecyclerView.RecycledViewPool recycledViewPool) {
        Intrinsics.m151744j(readerVMEffectFlow, "readerVMEffectFlow");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        Intrinsics.m151744j(recyclerView, "recyclerView");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(onlineTranslationProvider, "onlineTranslationProvider");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(recycledViewPool, "recycledViewPool");
        BookEntity bookEntity = new BookEntity();
        bookEntity.m101680M(new BookConfig(CollectionsKt.m151033e(new ChapterConfig("", 0, 0, null, null, 30, null))));
        Unit unit = Unit.f175455a;
        super(prefs, translateInspector, filesManager, new ChapterModel(prefs, bookEntity, new Bookmark("0", "", 0L)), new BookmarksDaoStub(), tts, readerVMEffectFlow, readingTimeRepository, server, networkManager, new EmphasisM() { // from class: com.kursx.smartbook.settings.reader.ReaderUIStateStub.2
            @Override // com.kursx.smartbook.server.EmphasisM
            /* JADX INFO: renamed from: a */
            public void mo104212a(FragmentActivity activity2, BookEntity bookEntity2) {
                Intrinsics.m151744j(activity2, "activity");
                Intrinsics.m151744j(bookEntity2, "bookEntity");
            }

            @Override // com.kursx.smartbook.server.EmphasisM
            /* JADX INFO: renamed from: b */
            public Object mo104213b(String str, boolean z2, Continuation continuation) {
                return new EmphasisEntity(null, null, 3, null);
            }
        }, new RecommendationsRepository() { // from class: com.kursx.smartbook.settings.reader.ReaderUIStateStub.3
            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: a */
            public void mo101620a(String word, String language) {
                Intrinsics.m151744j(word, "word");
                Intrinsics.m151744j(language, "language");
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public MutableSharedFlow mo101622f(String language) {
                Intrinsics.m151744j(language, "language");
                return SharedFlowKt.m159283b(0, 0, null, 7, null);
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: e */
            public void mo101621e(boolean enabled) {
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: g */
            public Object mo101623g(RecommendationEntity recommendationEntity, Continuation continuation) {
                return Unit.f175455a;
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: h */
            public boolean mo101624h(String word, String language) {
                Intrinsics.m151744j(word, "word");
                Intrinsics.m151744j(language, "language");
                return Intrinsics.m151739e(word, "days");
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: i */
            public void mo101625i(String word, String language) {
                Intrinsics.m151744j(word, "word");
                Intrinsics.m151744j(language, "language");
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: j */
            public Flow mo101626j() {
                return FlowKt.m159076H(new ArrayList());
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: k */
            public void mo101627k(RecommendationEntity recommendation) {
                Intrinsics.m151744j(recommendation, "recommendation");
            }

            @Override // com.kursx.smartbook.p211db.repository.RecommendationsRepository
            /* JADX INFO: renamed from: l */
            public Object mo101628l(Continuation continuation) {
                return Boxing.m151433a(true);
            }
        }, new WordsRepository() { // from class: com.kursx.smartbook.settings.reader.ReaderUIStateStub.4
            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: a */
            public String mo101652a(String lang, String word) {
                Intrinsics.m151744j(lang, "lang");
                Intrinsics.m151744j(word, "word");
                String str = "saved translation of " + word;
                if (Intrinsics.m151739e(word, "gone")) {
                    return str;
                }
                return null;
            }

            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: b */
            public boolean mo101653b(WordCard wordCard) {
                Intrinsics.m151744j(wordCard, "wordCard");
                return false;
            }

            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: c */
            public Object mo101654c(WordCard wordCard, List tags) {
                Intrinsics.m151744j(wordCard, "wordCard");
                Intrinsics.m151744j(tags, "tags");
                Result.Companion companion = Result.INSTANCE;
                return Result.m150685b(Boolean.FALSE);
            }

            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: d */
            public /* bridge */ /* synthetic */ ArrayList mo101655d(String str, String str2) {
                return (ArrayList) m107549i(str, str2);
            }

            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: e */
            public Object mo101656e(WordCard wordCard, Continuation continuation) {
                return Unit.f175455a;
            }

            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: g */
            public Object mo101658g(String str, String str2, Continuation continuation) {
                return CollectionsKt.m151042n();
            }

            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: h */
            public Object mo101659h(String str, String str2, int i3, Continuation continuation) {
                return null;
            }

            /* JADX INFO: renamed from: i */
            public Void m107549i(String lang, String word) {
                Intrinsics.m151744j(lang, "lang");
                Intrinsics.m151744j(word, "word");
                return null;
            }

            @Override // com.kursx.smartbook.p211db.repository.WordsRepository
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public MutableSharedFlow mo101657f(String language) {
                Intrinsics.m151744j(language, "language");
                return SharedFlowKt.m159283b(0, 0, null, 7, null);
            }
        }, colors, remoteConfig, coroutineScope, router, new KnownWordsRepository() { // from class: com.kursx.smartbook.settings.reader.ReaderUIStateStub.5
            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: a */
            public Object mo101289a(Continuation continuation) {
                return Boxing.m151437e(0);
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: b */
            public Object mo101290b(Continuation continuation) {
                return CollectionsKt.m151042n();
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: c */
            public Object mo101291c(Direction direction, Continuation continuation) {
                return Unit.f175455a;
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: d */
            public Flow mo101292d(Direction direction) {
                Intrinsics.m151744j(direction, "direction");
                return FlowKt.m159076H(new ArrayList());
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: e */
            public void mo101293e(boolean checked) {
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: f */
            public Object mo101294f(Direction direction, Continuation continuation) {
                return CollectionsKt.m151042n();
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: g */
            public Object mo101295g(Continuation continuation) {
                return Unit.f175455a;
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: h */
            public void mo101296h(String word, Direction direction) {
                Intrinsics.m151744j(word, "word");
                Intrinsics.m151744j(direction, "direction");
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: i */
            public boolean mo101297i(Direction direction) {
                Intrinsics.m151744j(direction, "direction");
                return true;
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: k */
            public Boolean mo101299k(Direction direction, String word) {
                Intrinsics.m151744j(direction, "direction");
                Intrinsics.m151744j(word, "word");
                return Boolean.valueOf(Intrinsics.m151739e(word, "boy"));
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: l */
            public void mo101300l(String word, Direction direction) {
                Intrinsics.m151744j(word, "word");
                Intrinsics.m151744j(direction, "direction");
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: m */
            public Object mo101301m(String str, Direction direction, Continuation continuation) {
                return Boxing.m151433a(false);
            }

            @Override // com.kursx.smartbook.database.repository.KnownWordsRepository
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public MutableSharedFlow mo101298j(Direction direction) {
                Intrinsics.m151744j(direction, "direction");
                return SharedFlowKt.m159283b(0, 0, null, 7, null);
            }
        }, abTesting);
        this.activity = activity;
        this.recyclerView = recyclerView;
        this.onlineTranslationProvider = onlineTranslationProvider;
        this.translationManager = translationManager;
        this.stringResource = stringResource;
        this.adapter = new SettingsReaderAdapter(coroutineScope, this, server, paragraphConfigurator, new Function1() { // from class: com.kursx.smartbook.settings.reader.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderUIStateStub.m107545F((ReaderVMEvent) obj);
            }
        }, getRecommendationsRepository(), getWordsRepository(), new SpeakingController(tts) { // from class: com.kursx.smartbook.settings.reader.ReaderUIStateStub$adapter$2

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final TTS tts;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private StateFlow speakingPosition = StateFlowKt.m159308a(null);

            {
                this.tts = tts;
            }

            @Override // com.kursx.smartbook.reader.controllers.SpeakingController
            /* JADX INFO: renamed from: a, reason: from getter */
            public StateFlow getSpeakingPosition() {
                return this.speakingPosition;
            }

            @Override // com.kursx.smartbook.reader.controllers.SpeakingController
            /* JADX INFO: renamed from: b, reason: from getter */
            public TTS getTts() {
                return this.tts;
            }

            @Override // com.kursx.smartbook.reader.controllers.SpeakingController
            /* JADX INFO: renamed from: c */
            public void mo105364c(int absolutePosition, SpeakingController.Type type, CoroutineScope coroutineScope2, String text, Voice voice) {
                Intrinsics.m151744j(type, "type");
                Intrinsics.m151744j(coroutineScope2, "coroutineScope");
            }

            @Override // com.kursx.smartbook.reader.controllers.SpeakingController
            public void pause() {
            }
        }, recycledViewPool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final Unit m107545F(ReaderVMEvent it) {
        Intrinsics.m151744j(it, "it");
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.reader.provider.reader_model.ReaderUIState
    /* JADX INFO: renamed from: C */
    protected ChapterTranslationProvider mo105639C() {
        return Intrinsics.m151739e(getPrefs().m104959v(), "ru") ? new ParagraphTranslationProvider(getPrefs(), getTranslateInspector(), getCom.ironsource.zk.a java.lang.String(), getNetworkManager(), getRemoteConfig(), getRecommendationsRepository(), this.translationManager, this.stringResource) : this.onlineTranslationProvider;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final SettingsReaderAdapter getAdapter() {
        return this.adapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kursx.smartbook.reader.provider.reader_model.ReaderUIState
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public ChapterTextProviderStub mo105638A() {
        return new ChapterTextProviderStub(getChapterModel(), this.activity);
    }

    @Override // com.kursx.smartbook.reader.provider.reader_model.ReaderUIState
    /* JADX INFO: renamed from: d */
    public ReaderAdapter mo105642d(TranslateButtonController translateButtonController, Function1 sendEvent, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool, ParagraphConfigurator paragraphConfigurator) {
        Intrinsics.m151744j(translateButtonController, "translateButtonController");
        Intrinsics.m151744j(sendEvent, "sendEvent");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(recycledViewPool, "recycledViewPool");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        return this.adapter;
    }
}
