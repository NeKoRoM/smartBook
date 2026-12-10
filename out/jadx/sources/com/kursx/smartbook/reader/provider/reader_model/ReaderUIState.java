package com.kursx.smartbook.reader.provider.reader_model;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.export.reword.ReWordApi;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.AdvancedPreferences;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B±\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-B§\u0001\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010.\u001a\u00020(¢\u0006\u0004\b,\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H$¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H$¢\u0006\u0004\b:\u0010;JI\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000H2\u0006\u0010=\u001a\u00020<2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0>2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH&¢\u0006\u0004\bI\u0010JR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b4\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bI\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bW\u0010l\u001a\u0004\bm\u0010nR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bs\u0010uR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\bT\u0010v\u001a\u0004\bw\u0010xR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bq\u0010}\u001a\u0004\bo\u0010~R\u0019\u0010!\u001a\u00020 8\u0006¢\u0006\u000e\n\u0004\b1\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010#\u001a\u00020\"8\u0006¢\u0006\u000f\n\u0005\bM\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010%\u001a\u00020$8\u0006¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\by\u0010\u0087\u0001R\u001a\u0010'\u001a\u00020&8\u0006¢\u0006\u000f\n\u0005\bw\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010)\u001a\u00020(8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\u000f\n\u0005\bm\u0010\u008e\u0001\u001a\u0006\b\u0085\u0001\u0010\u008f\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0091\u0001R\u001c\u0010\u0097\u0001\u001a\u00030\u0093\u00018\u0006¢\u0006\u000f\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0005\b]\u0010\u0096\u0001R\u001b\u0010\u0098\u0001\u001a\u00030\u0093\u00018\u0006¢\u0006\u000e\n\u0005\bQ\u0010\u0095\u0001\u001a\u0005\ba\u0010\u0096\u0001R\u001a\u0010\u009b\u0001\u001a\u0002008\u0006¢\u0006\u000e\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0004\bY\u00102R%\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00028\u0000068FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u0083\u0001\u0010\u009c\u0001\u001a\u0005\b\u0094\u0001\u00108R\u001e\u0010\u009e\u0001\u001a\u0002098FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b{\u0010\u009c\u0001\u001a\u0005\b\u0099\u0001\u0010;¨\u0006\u009f\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "readerVMEffectFlow", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/server/EmphasisM;", "emphasisM", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/ABTesting;", "settings", "Lcom/kursx/smartbook/export/reword/ReWordApi;", "reWordDao", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/book/ChapterModel;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/shared/TTS;Lkotlinx/coroutines/flow/MutableSharedFlow;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/server/EmphasisM;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/export/reword/ReWordApi;)V", "abTesting", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/book/ChapterModel;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/shared/TTS;Lkotlinx/coroutines/flow/MutableSharedFlow;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/server/EmphasisM;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/shared/ABTesting;)V", "", "o", "()I", "Lcom/kursx/smartbook/entities/Direction;", "c", "()Lcom/kursx/smartbook/entities/Direction;", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "A", "()Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "C", "()Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "Lkotlin/Function1;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderVMEvent;", "", "sendEvent", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "speakingController", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "recycledViewPool", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "a", "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "()Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/server/TranslateInspector;", "w", "()Lcom/kursx/smartbook/server/TranslateInspector;", "Lcom/kursx/smartbook/common/files/FilesManager;", "l", "()Lcom/kursx/smartbook/common/files/FilesManager;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "i", "()Lcom/kursx/smartbook/db/book/ChapterModel;", "e", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "h", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "f", "Lcom/kursx/smartbook/shared/TTS;", "getTts", "()Lcom/kursx/smartbook/shared/TTS;", "g", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "getReaderVMEffectFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "setReaderVMEffectFlow", "(Lkotlinx/coroutines/flow/MutableSharedFlow;)V", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "getReadingTimeRepository", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "Lcom/kursx/smartbook/server/Server;", "t", "()Lcom/kursx/smartbook/server/Server;", "j", "Lcom/kursx/smartbook/shared/NetworkManager;", C13832nb.f102296q, "()Lcom/kursx/smartbook/shared/NetworkManager;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/EmphasisM;", "()Lcom/kursx/smartbook/server/EmphasisM;", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "r", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "m", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "z", "()Lcom/kursx/smartbook/db/repository/WordsRepository;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "s", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lkotlinx/coroutines/CoroutineScope;", "y", "()Lkotlinx/coroutines/CoroutineScope;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "Lcom/kursx/smartbook/shared/routing/Router;", "getRouter", "()Lcom/kursx/smartbook/shared/routing/Router;", "Lcom/kursx/smartbook/shared/ABTesting;", "u", "()Lcom/kursx/smartbook/shared/ABTesting;", "Lcom/kursx/smartbook/export/reword/ReWordApi;", "()Lcom/kursx/smartbook/export/reword/ReWordApi;", "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "Lcom/kursx/smartbook/prefs/AdvancedPreferences;", "advancedPreferences", "", "v", "Z", "()Z", "bionicText", "bionicTranslation", "x", "I", "bionicFixation", "Lkotlin/Lazy;", "sourceTextProvider", "translationTextProvider", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class ReaderUIState<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TranslateInspector translateInspector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ChapterModel chapterModel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private MutableSharedFlow readerVMEffectFlow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final EmphasisM emphasisM;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final WordsRepository wordsRepository;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final CoroutineScope viewModelScope;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ABTesting settings;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final ReWordApi reWordDao;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final AdvancedPreferences advancedPreferences;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final boolean bionicText;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final boolean bionicTranslation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final int bionicFixation;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Lazy sourceTextProvider;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Lazy translationTextProvider;

    public ReaderUIState(Preferences prefs, TranslateInspector translateInspector, FilesManager filesManager, ChapterModel chapterModel, BookmarksDao bookmarksDao, TTS tts, MutableSharedFlow readerVMEffectFlow, ReadingTimeRepository readingTimeRepository, Server server, NetworkManager networkManager, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, WordsRepository wordsRepository, Colors colors, FirebaseRemoteConfig remoteConfig, CoroutineScope viewModelScope, KnownWordsRepository knownWordsRepository, Router router, ABTesting settings, ReWordApi reWordApi) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(readerVMEffectFlow, "readerVMEffectFlow");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(emphasisM, "emphasisM");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(viewModelScope, "viewModelScope");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(settings, "settings");
        this.prefs = prefs;
        this.translateInspector = translateInspector;
        this.filesManager = filesManager;
        this.chapterModel = chapterModel;
        this.bookmarksDao = bookmarksDao;
        this.tts = tts;
        this.readerVMEffectFlow = readerVMEffectFlow;
        this.readingTimeRepository = readingTimeRepository;
        this.server = server;
        this.networkManager = networkManager;
        this.emphasisM = emphasisM;
        this.recommendationsRepository = recommendationsRepository;
        this.wordsRepository = wordsRepository;
        this.colors = colors;
        this.remoteConfig = remoteConfig;
        this.viewModelScope = viewModelScope;
        this.knownWordsRepository = knownWordsRepository;
        this.router = router;
        this.settings = settings;
        this.reWordDao = reWordApi;
        AdvancedPreferences advancedPreferences = new AdvancedPreferences(prefs, chapterModel.getBookEntity().getFilename());
        this.advancedPreferences = advancedPreferences;
        this.bionicText = advancedPreferences.m104862f();
        this.bionicTranslation = advancedPreferences.m104863g();
        this.bionicFixation = advancedPreferences.m104857a();
        this.sourceTextProvider = LazyKt.m150666b(new Function0() { // from class: q0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderUIState.m105655B(this.f187583b);
            }
        });
        this.translationTextProvider = LazyKt.m150666b(new Function0() { // from class: q0.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderUIState.m105656D(this.f187584b);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReaderUIState(Preferences prefs, TranslateInspector translateInspector, FilesManager filesManager, ChapterModel chapterModel, BookmarksDao bookmarksDao, TTS tts, MutableSharedFlow readerVMEffectFlow, ReadingTimeRepository readingTimeRepository, Server server, NetworkManager networkManager, EmphasisM emphasisM, RecommendationsRepository recommendationsRepository, WordsRepository wordsRepository, Colors colors, FirebaseRemoteConfig remoteConfig, CoroutineScope viewModelScope, Router router, KnownWordsRepository knownWordsRepository, ABTesting abTesting) {
        this(prefs, translateInspector, filesManager, chapterModel, bookmarksDao, tts, readerVMEffectFlow, readingTimeRepository, server, networkManager, emphasisM, recommendationsRepository, wordsRepository, colors, remoteConfig, viewModelScope, knownWordsRepository, router, abTesting, null);
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(readerVMEffectFlow, "readerVMEffectFlow");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(emphasisM, "emphasisM");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(viewModelScope, "viewModelScope");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(abTesting, "abTesting");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final ChapterTextProvider m105655B(ReaderUIState readerUIState) {
        return readerUIState.mo105638A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final ChapterTranslationProvider m105656D(ReaderUIState readerUIState) {
        return readerUIState.mo105639C();
    }

    /* JADX INFO: renamed from: A */
    protected abstract ChapterTextProvider mo105638A();

    /* JADX INFO: renamed from: C */
    protected abstract ChapterTranslationProvider mo105639C();

    /* JADX INFO: renamed from: c */
    public final Direction m105659c() {
        return new Direction(this.chapterModel.mo101403e(), this.prefs.m104959v());
    }

    /* JADX INFO: renamed from: d */
    public abstract ReaderAdapter mo105642d(TranslateButtonController translateButtonController, Function1 sendEvent, SpeakingController speakingController, RecyclerView.RecycledViewPool recycledViewPool, ParagraphConfigurator paragraphConfigurator);

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getBionicFixation() {
        return this.bionicFixation;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getBionicText() {
        return this.bionicText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getBionicTranslation() {
        return this.bionicTranslation;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final BookmarksDao getBookmarksDao() {
        return this.bookmarksDao;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ChapterModel getChapterModel() {
        return this.chapterModel;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Colors getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final EmphasisM getEmphasisM() {
        return this.emphasisM;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final FilesManager getFilesManager() {
        return this.filesManager;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final KnownWordsRepository getKnownWordsRepository() {
        return this.knownWordsRepository;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final NetworkManager getNetworkManager() {
        return this.networkManager;
    }

    /* JADX INFO: renamed from: o */
    public final int m105670o() {
        return m105677v().m105815f();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ReWordApi getReWordDao() {
        return this.reWordDao;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final RecommendationsRepository getRecommendationsRepository() {
        return this.recommendationsRepository;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final FirebaseRemoteConfig getRemoteConfig() {
        return this.remoteConfig;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Server getServer() {
        return this.server;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final ABTesting getSettings() {
        return this.settings;
    }

    /* JADX INFO: renamed from: v */
    public final ChapterTextProvider m105677v() {
        return (ChapterTextProvider) this.sourceTextProvider.getValue();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final TranslateInspector getTranslateInspector() {
        return this.translateInspector;
    }

    /* JADX INFO: renamed from: x */
    public final ChapterTranslationProvider m105679x() {
        return (ChapterTranslationProvider) this.translationTextProvider.getValue();
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final CoroutineScope getViewModelScope() {
        return this.viewModelScope;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final WordsRepository getWordsRepository() {
        return this.wordsRepository;
    }
}
