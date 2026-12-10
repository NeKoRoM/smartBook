package com.kursx.smartbook.offline;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.hilt.work.HiltWorker;
import androidx.work.CoroutineWorker;
import androidx.work.Data;
import androidx.work.ForegroundInfo;
import androidx.work.ListenableWorker;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import com.json.C13832nb;
import com.json.C14330zk;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.SingleShotTranslator;
import com.kursx.smartbook.server.TranslationUseCase;
import com.kursx.smartbook.server.p220ai.claude.ClaudeTextTranslator;
import com.kursx.smartbook.server.p220ai.gpt.ChatGptTextTranslator;
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterTextTranslator;
import com.kursx.smartbook.server.text.deepl.DeeplTextTranslator;
import com.kursx.smartbook.server.usecase.OfflineTranslationResponseUseCase;
import com.kursx.smartbook.shared.ApplicationScope;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@HiltWorker
@Metadata(m150670d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 k2\u00020\u0001:\u0001lB§\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\b\b\u0001\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0018\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0082@¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/H\u0096@¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202H\u0096@¢\u0006\u0004\b3\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u001b\u0010e\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\bh\u0010i¨\u0006m"}, m150671d2 = {"Lcom/kursx/smartbook/offline/TextTranslationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/kursx/smartbook/server/SingleShotTranslator;", "translationManager", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "textTranslationRepository", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "offlineTranslationRepository", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", "offlineTranslationResponse", "Lcom/kursx/smartbook/server/ai/gpt/ChatGptTextTranslator;", "chatGptTextTranslator", "Lcom/kursx/smartbook/server/text/deepl/DeeplTextTranslator;", "deeplTextTranslator", "Lcom/kursx/smartbook/server/ai/claude/ClaudeTextTranslator;", "claudeTextTranslator", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterTextTranslator;", "openRouterTextTranslator", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/kursx/smartbook/server/SingleShotTranslator;Lcom/kursx/smartbook/database/repository/TextTranslationRepository;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;Lcom/kursx/smartbook/server/ai/gpt/ChatGptTextTranslator;Lcom/kursx/smartbook/server/text/deepl/DeeplTextTranslator;Lcom/kursx/smartbook/server/ai/claude/ClaudeTextTranslator;Lcom/kursx/smartbook/server/ai/open/router/OpenRouterTextTranslator;Lkotlinx/coroutines/CoroutineScope;)V", "", NotificationCompat.CATEGORY_PROGRESS, "", "O", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/ListenableWorker$Result;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/ForegroundInfo;", "getForegroundInfo", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "c", "Lcom/kursx/smartbook/server/SingleShotTranslator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "f", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "i", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "j", "Lcom/kursx/smartbook/shared/NetworkManager;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/Server;", "l", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "m", "Lcom/kursx/smartbook/db/dao/BooksDao;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/StringResource;", "o", "Lcom/kursx/smartbook/server/usecase/OfflineTranslationResponseUseCase;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/server/ai/gpt/ChatGptTextTranslator;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/server/text/deepl/DeeplTextTranslator;", "r", "Lcom/kursx/smartbook/server/ai/claude/ClaudeTextTranslator;", "s", "Lcom/kursx/smartbook/server/ai/open/router/OpenRouterTextTranslator;", "t", "Lkotlinx/coroutines/CoroutineScope;", "Landroid/app/NotificationManager;", "u", "Landroid/app/NotificationManager;", "notificationManager", "Landroidx/core/app/NotificationCompat$Builder;", "v", "Landroidx/core/app/NotificationCompat$Builder;", "notificationBuilder", "Lcom/kursx/smartbook/db/table/BookEntity;", "w", "Lkotlin/Lazy;", "M", "()Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/entities/TextTranslator;", "x", "N", "()Lcom/kursx/smartbook/entities/TextTranslator;", "translator", "y", "Companion", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextTranslationWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: A */
    private static TxtReaderUIState.Factory f111758A;

    /* JADX INFO: renamed from: B */
    private static SbReaderUIState.Factory f111759B;

    /* JADX INFO: renamed from: C */
    private static Sb2ReaderUIState.Factory f111760C;

    /* JADX INFO: renamed from: D */
    private static OldFb2ReaderUIState.Factory f111761D;

    /* JADX INFO: renamed from: E */
    private static Fb2ReaderUIState.Factory f111762E;

    /* JADX INFO: renamed from: F */
    private static UUID f111763F;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z */
    private static EpubReaderUIState.Factory f111765z;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SingleShotTranslator translationManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextTranslationRepository textTranslationRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final OfflineTranslationRepository offlineTranslationRepository;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final OfflineTranslationResponseUseCase offlineTranslationResponse;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final ChatGptTextTranslator chatGptTextTranslator;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final DeeplTextTranslator deeplTextTranslator;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ClaudeTextTranslator claudeTextTranslator;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final OpenRouterTextTranslator openRouterTextTranslator;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final NotificationManager notificationManager;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private NotificationCompat.Builder notificationBuilder;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final Lazy bookEntity;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Lazy translator;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0006R\u0014\u00106\u001a\u0002058\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, m150671d2 = {"Lcom/kursx/smartbook/offline/TextTranslationWorker$Companion;", "", "<init>", "()V", "Ljava/util/UUID;", "a", "()Ljava/util/UUID;", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "epubReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;", "i", "(Lcom/kursx/smartbook/reader/provider/reader_model/EpubReaderUIState$Factory;)V", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "txtReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", "h", "()Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;", C13832nb.f102296q, "(Lcom/kursx/smartbook/reader/provider/reader_model/TxtReaderUIState$Factory;)V", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "sbReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "g", "()Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;", "m", "(Lcom/kursx/smartbook/reader/provider/reader_model/SbReaderUIState$Factory;)V", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "sb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "f", "()Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;", "l", "(Lcom/kursx/smartbook/reader/provider/reader_model/Sb2ReaderUIState$Factory;)V", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "oldFb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", "e", "()Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/reader/provider/reader_model/OldFb2ReaderUIState$Factory;)V", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "fb2ReaderFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "c", "()Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;", "j", "(Lcom/kursx/smartbook/reader/provider/reader_model/Fb2ReaderUIState$Factory;)V", "value", "ID", "Ljava/util/UUID;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "PROGRESS", "Ljava/lang/String;", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final UUID m104418a() {
            TextTranslationWorker.f111763F = UUID.randomUUID();
            return m104421d();
        }

        /* JADX INFO: renamed from: b */
        public final EpubReaderUIState.Factory m104419b() {
            return TextTranslationWorker.f111765z;
        }

        /* JADX INFO: renamed from: c */
        public final Fb2ReaderUIState.Factory m104420c() {
            return TextTranslationWorker.f111762E;
        }

        /* JADX INFO: renamed from: d */
        public final UUID m104421d() {
            return TextTranslationWorker.f111763F;
        }

        /* JADX INFO: renamed from: e */
        public final OldFb2ReaderUIState.Factory m104422e() {
            return TextTranslationWorker.f111761D;
        }

        /* JADX INFO: renamed from: f */
        public final Sb2ReaderUIState.Factory m104423f() {
            return TextTranslationWorker.f111760C;
        }

        /* JADX INFO: renamed from: g */
        public final SbReaderUIState.Factory m104424g() {
            return TextTranslationWorker.f111759B;
        }

        /* JADX INFO: renamed from: h */
        public final TxtReaderUIState.Factory m104425h() {
            return TextTranslationWorker.f111758A;
        }

        /* JADX INFO: renamed from: i */
        public final void m104426i(EpubReaderUIState.Factory factory) {
            TextTranslationWorker.f111765z = factory;
        }

        /* JADX INFO: renamed from: j */
        public final void m104427j(Fb2ReaderUIState.Factory factory) {
            TextTranslationWorker.f111762E = factory;
        }

        /* JADX INFO: renamed from: k */
        public final void m104428k(OldFb2ReaderUIState.Factory factory) {
            TextTranslationWorker.f111761D = factory;
        }

        /* JADX INFO: renamed from: l */
        public final void m104429l(Sb2ReaderUIState.Factory factory) {
            TextTranslationWorker.f111760C = factory;
        }

        /* JADX INFO: renamed from: m */
        public final void m104430m(SbReaderUIState.Factory factory) {
            TextTranslationWorker.f111759B = factory;
        }

        /* JADX INFO: renamed from: n */
        public final void m104431n(TxtReaderUIState.Factory factory) {
            TextTranslationWorker.f111758A = factory;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.TextTranslationWorker$doWork$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.TextTranslationWorker", m151441f = "TextTranslationWorker.kt", m151442l = {95}, m151443m = "doWork")
    static final class C150011 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f111788l;

        /* JADX INFO: renamed from: n */
        int f111790n;

        C150011(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f111788l = obj;
            this.f111790n |= Integer.MIN_VALUE;
            return TextTranslationWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.TextTranslationWorker$doWork$2 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.TextTranslationWorker$doWork$2", m151441f = "TextTranslationWorker.kt", m151442l = {96, 96, 195, InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED, InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C150022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {

        /* JADX INFO: renamed from: l */
        Object f111791l;

        /* JADX INFO: renamed from: m */
        Object f111792m;

        /* JADX INFO: renamed from: n */
        Object f111793n;

        /* JADX INFO: renamed from: o */
        Object f111794o;

        /* JADX INFO: renamed from: p */
        Object f111795p;

        /* JADX INFO: renamed from: q */
        float f111796q;

        /* JADX INFO: renamed from: r */
        int f111797r;

        /* JADX INFO: renamed from: com.kursx.smartbook.offline.TextTranslationWorker$doWork$2$WhenMappings */
        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f111813a;

            static {
                int[] iArr = new int[TextTranslator.values().length];
                try {
                    iArr[TextTranslator.ChatGpt.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TextTranslator.Claude.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TextTranslator.DeepL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TextTranslator.OpenRouter.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TextTranslator.Text.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f111813a = iArr;
            }
        }

        C150022(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public static final boolean m104432A(TextTranslationWorker textTranslationWorker, Direction direction, Ref.IntRef intRef, float f3, String str) {
            return ((Boolean) BuildersKt__BuildersKt.m158290b(null, new TextTranslationWorker$doWork$2$6$1(textTranslationWorker, str, direction, intRef, f3, null), 1, null)).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C */
        public static final Pair m104433C(TextTranslationWorker textTranslationWorker, Direction direction, TranslationUseCase translationUseCase, String str) {
            return (Pair) BuildersKt__BuildersKt.m158290b(null, new TextTranslationWorker$doWork$2$7$1(str, textTranslationWorker, direction, translationUseCase, null), 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: G */
        public static final ChapterModel m104434G(TextTranslationWorker textTranslationWorker, Bookmark bookmark) {
            return ReaderViewModel.INSTANCE.m105776b(textTranslationWorker.m104391M(), bookmark, textTranslationWorker.prefs);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: R */
        public static final ReaderUIState m104435R(TextTranslationWorker textTranslationWorker, ChapterModel chapterModel) {
            TxtReaderUIState.Factory factoryM104425h;
            SbReaderUIState.Factory factoryM104424g;
            Sb2ReaderUIState.Factory factoryM104423f;
            OldFb2ReaderUIState.Factory factoryM104422e;
            Fb2ReaderUIState.Factory factoryM104420c;
            ReaderViewModel.Companion companion = ReaderViewModel.INSTANCE;
            Preferences preferences = textTranslationWorker.prefs;
            Companion companion2 = TextTranslationWorker.INSTANCE;
            EpubReaderUIState.Factory factoryM104419b = companion2.m104419b();
            if (factoryM104419b == null || (factoryM104425h = companion2.m104425h()) == null || (factoryM104424g = companion2.m104424g()) == null || (factoryM104423f = companion2.m104423f()) == null || (factoryM104422e = companion2.m104422e()) == null || (factoryM104420c = companion2.m104420c()) == null) {
                return null;
            }
            return companion.m105775a(preferences, factoryM104419b, factoryM104425h, factoryM104424g, factoryM104423f, factoryM104422e, factoryM104420c, chapterModel, SharedFlowKt.m159283b(0, 0, null, 7, null), CoroutineScopeKt.m158407a(Dispatchers.m158454b()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static final List m104441u(ReaderUIState readerUIState) {
            ChapterTextProvider chapterTextProviderM105677v = readerUIState.m105677v();
            int iM105815f = chapterTextProviderM105677v.m105815f();
            ArrayList arrayList = new ArrayList(iM105815f);
            for (int i3 = 0; i3 < iM105815f; i3++) {
                arrayList.add(chapterTextProviderM105677v.m105816g(i3));
            }
            return arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TextTranslationWorker.this.new C150022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C150022) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:60:0x021f  */
        /* JADX WARN: Code duplicated, block: B:62:0x0234  */
        /* JADX WARN: Code duplicated, block: B:76:0x02a1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:77:0x02a2  */
        /* JADX WARN: Code duplicated, block: B:82:0x02c5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:88:0x02b0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x02ad A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x02a2 -> B:78:0x02a6). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 720
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.offline.TextTranslationWorker.C150022.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.m151743i(uuidRandomUUID, "randomUUID(...)");
        f111763F = uuidRandomUUID;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @AssistedInject
    public TextTranslationWorker(@Assisted @NotNull Context context, @Assisted @NotNull WorkerParameters workerParams, @NotNull SingleShotTranslator translationManager, @NotNull TextTranslationRepository textTranslationRepository, @NotNull BookmarksDao bookmarksDao, @NotNull Preferences prefs, @NotNull PurchasesChecker purchasesChecker, @NotNull EncrDataImpl encrData, @NotNull NetworkManager networkManager, @NotNull Server server, @NotNull OfflineTranslationRepository offlineTranslationRepository, @NotNull BooksDao booksDao, @NotNull StringResource stringResource, @NotNull OfflineTranslationResponseUseCase offlineTranslationResponse, @NotNull ChatGptTextTranslator chatGptTextTranslator, @NotNull DeeplTextTranslator deeplTextTranslator, @NotNull ClaudeTextTranslator claudeTextTranslator, @NotNull OpenRouterTextTranslator openRouterTextTranslator, @ApplicationScope @NotNull CoroutineScope applicationScope) {
        super(context, workerParams);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(workerParams, "workerParams");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(textTranslationRepository, "textTranslationRepository");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(offlineTranslationRepository, "offlineTranslationRepository");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(offlineTranslationResponse, "offlineTranslationResponse");
        Intrinsics.m151744j(chatGptTextTranslator, "chatGptTextTranslator");
        Intrinsics.m151744j(deeplTextTranslator, "deeplTextTranslator");
        Intrinsics.m151744j(claudeTextTranslator, "claudeTextTranslator");
        Intrinsics.m151744j(openRouterTextTranslator, "openRouterTextTranslator");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        this.context = context;
        this.translationManager = translationManager;
        this.textTranslationRepository = textTranslationRepository;
        this.bookmarksDao = bookmarksDao;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.encrData = encrData;
        this.networkManager = networkManager;
        this.server = server;
        this.offlineTranslationRepository = offlineTranslationRepository;
        this.booksDao = booksDao;
        this.stringResource = stringResource;
        this.offlineTranslationResponse = offlineTranslationResponse;
        this.chatGptTextTranslator = chatGptTextTranslator;
        this.deeplTextTranslator = deeplTextTranslator;
        this.claudeTextTranslator = claudeTextTranslator;
        this.openRouterTextTranslator = openRouterTextTranslator;
        this.applicationScope = applicationScope;
        Object systemService = context.getSystemService("notification");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.notificationManager = (NotificationManager) systemService;
        this.bookEntity = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.offline.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTranslationWorker.m104390L(this.f111912b);
            }
        });
        this.translator = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.offline.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTranslationWorker.m104394P(this.f111929b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final BookEntity m104390L(TextTranslationWorker textTranslationWorker) {
        String strM41878k = textTranslationWorker.getInputData().m41878k("FILE_NAME");
        BookEntity bookEntityMo101436b = strM41878k != null ? textTranslationWorker.booksDao.mo101436b(strM41878k) : null;
        Intrinsics.m151741g(bookEntityMo101436b);
        return bookEntityMo101436b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final BookEntity m104391M() {
        return (BookEntity) this.bookEntity.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final TextTranslator m104392N() {
        return (TextTranslator) this.translator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: O */
    public final Object m104393O(float f3, Continuation continuation) throws Throwable {
        TextTranslationWorker$showProgress$1 textTranslationWorker$showProgress$1;
        TextTranslationWorker textTranslationWorker;
        if (continuation instanceof TextTranslationWorker$showProgress$1) {
            textTranslationWorker$showProgress$1 = (TextTranslationWorker$showProgress$1) continuation;
            int i3 = textTranslationWorker$showProgress$1.f111818p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textTranslationWorker$showProgress$1.f111818p = i3 - Integer.MIN_VALUE;
            } else {
                textTranslationWorker$showProgress$1 = new TextTranslationWorker$showProgress$1(this, continuation);
            }
        } else {
            textTranslationWorker$showProgress$1 = new TextTranslationWorker$showProgress$1(this, continuation);
        }
        Object obj = textTranslationWorker$showProgress$1.f111816n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textTranslationWorker$showProgress$1.f111818p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Pair[] pairArr = {TuplesKt.m150704a("PROGRESS", Boxing.m151436d(f3))};
            Data.Builder builder = new Data.Builder();
            Pair pair = pairArr[0];
            builder.m41881b((String) pair.m150681e(), pair.m150682f());
            Data dataM41880a = builder.m41880a();
            Intrinsics.m151743i(dataM41880a, "dataBuilder.build()");
            textTranslationWorker$showProgress$1.f111814l = this;
            textTranslationWorker$showProgress$1.f111815m = f3;
            textTranslationWorker$showProgress$1.f111818p = 1;
            if (setProgress(dataM41880a, textTranslationWorker$showProgress$1) == objF) {
                return objF;
            }
            textTranslationWorker = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = textTranslationWorker$showProgress$1.f111815m;
            textTranslationWorker = (TextTranslationWorker) textTranslationWorker$showProgress$1.f111814l;
            ResultKt.m150695b(obj);
        }
        NotificationCompat.Builder builder2 = textTranslationWorker.notificationBuilder;
        NotificationCompat.Builder builder3 = null;
        if (builder2 == null) {
            Intrinsics.m151734B("notificationBuilder");
            builder2 = null;
        }
        builder2.m26578A(100, (int) f3, false);
        NotificationCompat.Builder builder4 = textTranslationWorker.notificationBuilder;
        if (builder4 == null) {
            Intrinsics.m151734B("notificationBuilder");
            builder4 = null;
        }
        String str = String.format("%.2f%%", Arrays.copyOf(new Object[]{Boxing.m151436d(f3)}, 1));
        Intrinsics.m151743i(str, "format(...)");
        builder4.m26601o(str);
        NotificationManager notificationManager = textTranslationWorker.notificationManager;
        NotificationCompat.Builder builder5 = textTranslationWorker.notificationBuilder;
        if (builder5 == null) {
            Intrinsics.m151734B("notificationBuilder");
        } else {
            builder3 = builder5;
        }
        notificationManager.notify(1, builder3.m26589b());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final TextTranslator m104394P(TextTranslationWorker textTranslationWorker) {
        Translator.Companion companion = Translator.INSTANCE;
        String strM41878k = textTranslationWorker.getInputData().m41878k("TRANSLATOR");
        Intrinsics.m151741g(strM41878k);
        Translator translatorM102627a = companion.m102627a(strM41878k);
        Intrinsics.m151742h(translatorM102627a, "null cannot be cast to non-null type com.kursx.smartbook.entities.TextTranslator");
        return (TextTranslator) translatorM102627a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation continuation) {
        C150011 c150011;
        if (continuation instanceof C150011) {
            c150011 = (C150011) continuation;
            int i3 = c150011.f111790n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c150011.f111790n = i3 - Integer.MIN_VALUE;
            } else {
                c150011 = new C150011(continuation);
            }
        } else {
            c150011 = new C150011(continuation);
        }
        Object objM158288g = c150011.f111788l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c150011.f111790n;
        if (i4 == 0) {
            ResultKt.m150695b(objM158288g);
            CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
            C150022 c150022 = new C150022(null);
            c150011.f111790n = 1;
            objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b, c150022, c150011);
            if (objM158288g == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(objM158288g);
        }
        Intrinsics.m151743i(objM158288g, "withContext(...)");
        return objM158288g;
    }

    @Override // androidx.work.CoroutineWorker
    public Object getForegroundInfo(Continuation continuation) {
        ForegroundInfo foregroundInfo;
        PendingIntent pendingIntentMo41942c = WorkManager.m41938f(getApplicationContext()).mo41942c(getId());
        Intrinsics.m151743i(pendingIntentMo41942c, "createCancelPendingIntent(...)");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            OfflineDictionaryNotifications.f111578a.m104233a(this.context);
        }
        String strM101709n = m104391M().m101709n(this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117907x2, new Object[0]));
        NotificationCompat.Builder builder = null;
        NotificationCompat.Builder builderM26588a = new NotificationCompat.Builder(this.context, "offline_downloading").m26581D(null).m26580C(R.mipmap.f111757a).m26602p(strM101709n).m26584G(strM101709n).m26583F(this.context.getString(TranslatorExtensionsKt.m110173b(m104392N()))).m26610y(true).m26588a(R.mipmap.f111757a, this.context.getString(com.kursx.smartbook.shared.R.string.f117621S), pendingIntentMo41942c);
        this.notificationBuilder = builderM26588a;
        if (i3 >= 29) {
            if (builderM26588a == null) {
                Intrinsics.m151734B("notificationBuilder");
            } else {
                builder = builderM26588a;
            }
            foregroundInfo = new ForegroundInfo(1, builder.m26589b(), 1);
        } else {
            if (builderM26588a == null) {
                Intrinsics.m151734B("notificationBuilder");
            } else {
                builder = builderM26588a;
            }
            foregroundInfo = new ForegroundInfo(1, builder.m26589b());
        }
        return foregroundInfo;
    }
}
