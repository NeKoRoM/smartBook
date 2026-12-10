package com.kursx.smartbook.offline;

import android.app.NotificationManager;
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
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.exception.ReversoStatusException;
import com.kursx.smartbook.server.google.GoogleWordTranslator;
import com.kursx.smartbook.server.reverso.ReversoResponse;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
import com.kursx.smartbook.shared.ApplicationScope;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.kursx.smartbook.words.count.BookWordsDto;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes12.dex */
@HiltWorker
@Metadata(m150670d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 w2\u00020\u0001:\u0001xB\u007f\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJK\u0010/\u001a\u00020.2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\b/\u00100J;\u00104\u001a\b\u0012\u0004\u0012\u0002030 2\u0006\u0010$\u001a\u00020#2\u0006\u00101\u001a\u00020)2\f\u00102\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020.2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020,H\u0096@¢\u0006\u0004\b:\u0010;J\u0010\u0010=\u001a\u00020<H\u0096@¢\u0006\u0004\b=\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010_\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R&\u0010d\u001a\u0012\u0012\u0004\u0012\u00020!0`j\b\u0012\u0004\u0012\u00020!`a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010l\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u001b\u0010$\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u001b\u0010*\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010n\u001a\u0004\br\u0010sR\u001b\u0010&\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010n\u001a\u0004\bu\u0010v¨\u0006y"}, m150671d2 = {"Lcom/kursx/smartbook/offline/WordTranslationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "offlineTranslationRepository", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "notTranslatableRepository", "Lcom/kursx/smartbook/server/google/GoogleWordTranslator;", "googleWordTranslator", "Lcom/kursx/smartbook/server/reverso/ReversoTranslator;", "reversoTranslator", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;Lcom/kursx/smartbook/server/google/GoogleWordTranslator;Lcom/kursx/smartbook/server/reverso/ReversoTranslator;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/DatabaseHelper;Lkotlinx/serialization/json/Json;)V", "", "", "saved", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/entities/Direction;", "direction", "Lcom/kursx/smartbook/words/count/BookWordsDto;", "cache", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lkotlin/coroutines/Continuation;", "Landroidx/work/ListenableWorker$Result;", "continuation", "", "F", "(Ljava/util/List;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/entities/Direction;Lcom/kursx/smartbook/words/count/BookWordsDto;Lcom/kursx/smartbook/entities/Translator;Lkotlin/coroutines/Continuation;)V", "type", "wordsSubList", "Lcom/kursx/smartbook/server/ServerTranslation;", "M", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/entities/Translator;Ljava/util/List;Lcom/kursx/smartbook/entities/Direction;)Ljava/util/List;", "", NotificationCompat.CATEGORY_PROGRESS, "O", "(F)V", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/ForegroundInfo;", "getForegroundInfo", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "c", "Lcom/kursx/smartbook/server/Server;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "f", "Lcom/kursx/smartbook/db/dao/BooksDao;", "g", "Lcom/kursx/smartbook/shared/StringResource;", "D", "()Lcom/kursx/smartbook/shared/StringResource;", "h", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "i", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "j", "Lcom/kursx/smartbook/server/google/GoogleWordTranslator;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/reverso/ReversoTranslator;", "l", "Lkotlinx/coroutines/CoroutineScope;", "Landroid/app/NotificationManager;", "m", "Landroid/app/NotificationManager;", "notificationManager", "Lio/reactivex/disposables/Disposable;", C13832nb.f102296q, "Lio/reactivex/disposables/Disposable;", "C", "()Lio/reactivex/disposables/Disposable;", "N", "(Lio/reactivex/disposables/Disposable;)V", "disposable", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "o", "Ljava/util/HashSet;", "filtered", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Landroidx/core/app/NotificationCompat$Builder;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/core/app/NotificationCompat$Builder;", "notificationBuilder", "r", "Lkotlin/Lazy;", "A", "()Lcom/kursx/smartbook/db/table/BookEntity;", "s", "E", "()Lcom/kursx/smartbook/entities/Translator;", "t", "B", "()Lcom/kursx/smartbook/entities/Direction;", "u", "Companion", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WordTranslationWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v */
    private static UUID f111838v;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final OfflineTranslationRepository offlineTranslationRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final NotTranslatableRepository notTranslatableRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final GoogleWordTranslator googleWordTranslator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ReversoTranslator reversoTranslator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final NotificationManager notificationManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Disposable disposable;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private HashSet filtered;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final WordsCountViewModel wordsCountViewModel;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private NotificationCompat.Builder notificationBuilder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Lazy bookEntity;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Lazy translator;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Lazy direction;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/offline/WordTranslationWorker$Companion;", "", "<init>", "()V", "Ljava/util/UUID;", "a", "()Ljava/util/UUID;", "value", "ID", "Ljava/util/UUID;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "PROGRESS", "Ljava/lang/String;", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final UUID m104484a() {
            WordTranslationWorker.f111838v = UUID.randomUUID();
            return m104485b();
        }

        /* JADX INFO: renamed from: b */
        public final UUID m104485b() {
            return WordTranslationWorker.f111838v;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.WordTranslationWorker$doWork$2 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.WordTranslationWorker$doWork$2", m151441f = "WordTranslationWorker.kt", m151442l = {100, 100, 101, 102, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, 108}, m151443m = "invokeSuspend")
    static final class C150032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {

        /* JADX INFO: renamed from: l */
        Object f111857l;

        /* JADX INFO: renamed from: m */
        Object f111858m;

        /* JADX INFO: renamed from: n */
        Object f111859n;

        /* JADX INFO: renamed from: o */
        int f111860o;

        C150032(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WordTranslationWorker.this.new C150032(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C150032) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0075 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x0085 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00b9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x013f  */
        /* JADX WARN: Code duplicated, block: B:37:0x0144 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x0145 A[PHI: r12
          0x0145: PHI (r12v29 java.lang.Object) = (r12v28 java.lang.Object), (r12v0 java.lang.Object) binds: [B:36:0x0142, B:6:0x0013] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            WordTranslationWorker wordTranslationWorker;
            WordsCountViewModel wordsCountViewModel;
            BookEntity bookEntityM104445A;
            BookWordsDto bookWordsDto;
            WordTranslationWorker wordTranslationWorker2;
            SafeContinuation safeContinuation;
            Object objF = IntrinsicsKt.m151432f();
            switch (this.f111860o) {
                case 0:
                    ResultKt.m150695b(obj);
                    wordTranslationWorker = WordTranslationWorker.this;
                    this.f111857l = wordTranslationWorker;
                    this.f111860o = 1;
                    obj = wordTranslationWorker.getForegroundInfo(this);
                    if (obj == objF) {
                        return objF;
                    }
                    this.f111857l = null;
                    this.f111860o = 2;
                    if (wordTranslationWorker.setForeground((ForegroundInfo) obj, this) == objF) {
                        return objF;
                    }
                    wordsCountViewModel = WordTranslationWorker.this.wordsCountViewModel;
                    bookEntityM104445A = WordTranslationWorker.this.m104445A();
                    this.f111860o = 3;
                    if (wordsCountViewModel.m111205l(bookEntityM104445A, this) == objF) {
                        return objF;
                    }
                    WordsCountViewModel wordsCountViewModel2 = WordTranslationWorker.this.wordsCountViewModel;
                    this.f111860o = 4;
                    obj = wordsCountViewModel2.m111207p(this);
                    if (obj == objF) {
                        return objF;
                    }
                    bookWordsDto = (BookWordsDto) obj;
                    OfflineTranslationRepository offlineTranslationRepository = WordTranslationWorker.this.offlineTranslationRepository;
                    Set setKeySet = bookWordsDto.getWordsCount().keySet();
                    Intrinsics.m151743i(setKeySet, "<get-keys>(...)");
                    Direction directionM104446B = WordTranslationWorker.this.m104446B();
                    String id = WordTranslationWorker.this.m104447E().getId();
                    this.f111857l = bookWordsDto;
                    this.f111860o = 5;
                    obj = offlineTranslationRepository.m101321h(setKeySet, directionM104446B, id, this);
                    if (obj == objF) {
                        return objF;
                    }
                    BookWordsDto bookWordsDto2 = bookWordsDto;
                    List list = (List) obj;
                    wordTranslationWorker2 = WordTranslationWorker.this;
                    this.f111857l = bookWordsDto2;
                    this.f111858m = list;
                    this.f111859n = wordTranslationWorker2;
                    this.f111860o = 6;
                    safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(this));
                    try {
                        wordTranslationWorker2.m104448F(list, wordTranslationWorker2.m104445A(), wordTranslationWorker2.m104446B(), bookWordsDto2, wordTranslationWorker2.m104447E(), safeContinuation);
                        break;
                    } catch (Throwable th) {
                        LoggerKt.m108356c(th, null, 2, null);
                        Data dataM41880a = new Data.Builder().m41883d(MapsKt.m151196g(TuplesKt.m150704a("e", wordTranslationWorker2.getStringResource().invoke(com.kursx.smartbook.shared.R.string.f117566L7, new Object[0]) + "\n" + th.getLocalizedMessage()))).m41880a();
                        Intrinsics.m151743i(dataM41880a, "build(...)");
                        Result.Companion companion = Result.INSTANCE;
                        safeContinuation.resumeWith(Result.m150685b(ListenableWorker.Result.m41898b(dataM41880a)));
                    }
                    obj = safeContinuation.m151425a();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                    return obj;
                case 1:
                    wordTranslationWorker = (WordTranslationWorker) this.f111857l;
                    ResultKt.m150695b(obj);
                    this.f111857l = null;
                    this.f111860o = 2;
                    if (wordTranslationWorker.setForeground((ForegroundInfo) obj, this) == objF) {
                        return objF;
                    }
                    wordsCountViewModel = WordTranslationWorker.this.wordsCountViewModel;
                    bookEntityM104445A = WordTranslationWorker.this.m104445A();
                    this.f111860o = 3;
                    if (wordsCountViewModel.m111205l(bookEntityM104445A, this) == objF) {
                        return objF;
                    }
                    WordsCountViewModel wordsCountViewModel3 = WordTranslationWorker.this.wordsCountViewModel;
                    this.f111860o = 4;
                    obj = wordsCountViewModel3.m111207p(this);
                    if (obj == objF) {
                        return objF;
                    }
                    bookWordsDto = (BookWordsDto) obj;
                    OfflineTranslationRepository offlineTranslationRepository2 = WordTranslationWorker.this.offlineTranslationRepository;
                    Set setKeySet2 = bookWordsDto.getWordsCount().keySet();
                    Intrinsics.m151743i(setKeySet2, "<get-keys>(...)");
                    Direction directionM104446B2 = WordTranslationWorker.this.m104446B();
                    String id2 = WordTranslationWorker.this.m104447E().getId();
                    this.f111857l = bookWordsDto;
                    this.f111860o = 5;
                    obj = offlineTranslationRepository2.m101321h(setKeySet2, directionM104446B2, id2, this);
                    if (obj == objF) {
                        return objF;
                    }
                    BookWordsDto bookWordsDto3 = bookWordsDto;
                    List list2 = (List) obj;
                    wordTranslationWorker2 = WordTranslationWorker.this;
                    this.f111857l = bookWordsDto3;
                    this.f111858m = list2;
                    this.f111859n = wordTranslationWorker2;
                    this.f111860o = 6;
                    safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(this));
                    wordTranslationWorker2.m104448F(list2, wordTranslationWorker2.m104445A(), wordTranslationWorker2.m104446B(), bookWordsDto3, wordTranslationWorker2.m104447E(), safeContinuation);
                    obj = safeContinuation.m151425a();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                    return obj;
                case 2:
                    ResultKt.m150695b(obj);
                    wordsCountViewModel = WordTranslationWorker.this.wordsCountViewModel;
                    bookEntityM104445A = WordTranslationWorker.this.m104445A();
                    this.f111860o = 3;
                    if (wordsCountViewModel.m111205l(bookEntityM104445A, this) == objF) {
                        return objF;
                    }
                    WordsCountViewModel wordsCountViewModel4 = WordTranslationWorker.this.wordsCountViewModel;
                    this.f111860o = 4;
                    obj = wordsCountViewModel4.m111207p(this);
                    if (obj == objF) {
                        return objF;
                    }
                    bookWordsDto = (BookWordsDto) obj;
                    OfflineTranslationRepository offlineTranslationRepository3 = WordTranslationWorker.this.offlineTranslationRepository;
                    Set setKeySet3 = bookWordsDto.getWordsCount().keySet();
                    Intrinsics.m151743i(setKeySet3, "<get-keys>(...)");
                    Direction directionM104446B3 = WordTranslationWorker.this.m104446B();
                    String id3 = WordTranslationWorker.this.m104447E().getId();
                    this.f111857l = bookWordsDto;
                    this.f111860o = 5;
                    obj = offlineTranslationRepository3.m101321h(setKeySet3, directionM104446B3, id3, this);
                    if (obj == objF) {
                        return objF;
                    }
                    BookWordsDto bookWordsDto4 = bookWordsDto;
                    List list3 = (List) obj;
                    wordTranslationWorker2 = WordTranslationWorker.this;
                    this.f111857l = bookWordsDto4;
                    this.f111858m = list3;
                    this.f111859n = wordTranslationWorker2;
                    this.f111860o = 6;
                    safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(this));
                    wordTranslationWorker2.m104448F(list3, wordTranslationWorker2.m104445A(), wordTranslationWorker2.m104446B(), bookWordsDto4, wordTranslationWorker2.m104447E(), safeContinuation);
                    obj = safeContinuation.m151425a();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                    return obj;
                case 3:
                    ResultKt.m150695b(obj);
                    WordsCountViewModel wordsCountViewModel5 = WordTranslationWorker.this.wordsCountViewModel;
                    this.f111860o = 4;
                    obj = wordsCountViewModel5.m111207p(this);
                    if (obj == objF) {
                        return objF;
                    }
                    bookWordsDto = (BookWordsDto) obj;
                    OfflineTranslationRepository offlineTranslationRepository4 = WordTranslationWorker.this.offlineTranslationRepository;
                    Set setKeySet4 = bookWordsDto.getWordsCount().keySet();
                    Intrinsics.m151743i(setKeySet4, "<get-keys>(...)");
                    Direction directionM104446B4 = WordTranslationWorker.this.m104446B();
                    String id4 = WordTranslationWorker.this.m104447E().getId();
                    this.f111857l = bookWordsDto;
                    this.f111860o = 5;
                    obj = offlineTranslationRepository4.m101321h(setKeySet4, directionM104446B4, id4, this);
                    if (obj == objF) {
                        return objF;
                    }
                    BookWordsDto bookWordsDto5 = bookWordsDto;
                    List list4 = (List) obj;
                    wordTranslationWorker2 = WordTranslationWorker.this;
                    this.f111857l = bookWordsDto5;
                    this.f111858m = list4;
                    this.f111859n = wordTranslationWorker2;
                    this.f111860o = 6;
                    safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(this));
                    wordTranslationWorker2.m104448F(list4, wordTranslationWorker2.m104445A(), wordTranslationWorker2.m104446B(), bookWordsDto5, wordTranslationWorker2.m104447E(), safeContinuation);
                    obj = safeContinuation.m151425a();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                    return obj;
                case 4:
                    ResultKt.m150695b(obj);
                    bookWordsDto = (BookWordsDto) obj;
                    OfflineTranslationRepository offlineTranslationRepository5 = WordTranslationWorker.this.offlineTranslationRepository;
                    Set setKeySet5 = bookWordsDto.getWordsCount().keySet();
                    Intrinsics.m151743i(setKeySet5, "<get-keys>(...)");
                    Direction directionM104446B5 = WordTranslationWorker.this.m104446B();
                    String id5 = WordTranslationWorker.this.m104447E().getId();
                    this.f111857l = bookWordsDto;
                    this.f111860o = 5;
                    obj = offlineTranslationRepository5.m101321h(setKeySet5, directionM104446B5, id5, this);
                    if (obj == objF) {
                        return objF;
                    }
                    BookWordsDto bookWordsDto6 = bookWordsDto;
                    List list5 = (List) obj;
                    wordTranslationWorker2 = WordTranslationWorker.this;
                    this.f111857l = bookWordsDto6;
                    this.f111858m = list5;
                    this.f111859n = wordTranslationWorker2;
                    this.f111860o = 6;
                    safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(this));
                    wordTranslationWorker2.m104448F(list5, wordTranslationWorker2.m104445A(), wordTranslationWorker2.m104446B(), bookWordsDto6, wordTranslationWorker2.m104447E(), safeContinuation);
                    obj = safeContinuation.m151425a();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                    return obj;
                case 5:
                    bookWordsDto = (BookWordsDto) this.f111857l;
                    ResultKt.m150695b(obj);
                    BookWordsDto bookWordsDto7 = bookWordsDto;
                    List list6 = (List) obj;
                    wordTranslationWorker2 = WordTranslationWorker.this;
                    this.f111857l = bookWordsDto7;
                    this.f111858m = list6;
                    this.f111859n = wordTranslationWorker2;
                    this.f111860o = 6;
                    safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(this));
                    wordTranslationWorker2.m104448F(list6, wordTranslationWorker2.m104445A(), wordTranslationWorker2.m104446B(), bookWordsDto7, wordTranslationWorker2.m104447E(), safeContinuation);
                    obj = safeContinuation.m151425a();
                    if (obj == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(this);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                    return obj;
                case 6:
                    ResultKt.m150695b(obj);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    static {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.m151743i(uuidRandomUUID, "randomUUID(...)");
        f111838v = uuidRandomUUID;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @AssistedInject
    public WordTranslationWorker(@Assisted @NotNull Context context, @Assisted @NotNull WorkerParameters workerParams, @NotNull Server server, @NotNull OfflineTranslationRepository offlineTranslationRepository, @NotNull BooksDao booksDao, @NotNull StringResource stringResource, @NotNull FirebaseRemoteConfig remoteConfig, @NotNull NotTranslatableRepository notTranslatableRepository, @NotNull GoogleWordTranslator googleWordTranslator, @NotNull ReversoTranslator reversoTranslator, @ApplicationScope @NotNull CoroutineScope applicationScope, @NotNull FilesManager filesManager, @NotNull DatabaseHelper databaseHelper, @NotNull Json json) {
        super(context, workerParams);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(workerParams, "workerParams");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(offlineTranslationRepository, "offlineTranslationRepository");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(notTranslatableRepository, "notTranslatableRepository");
        Intrinsics.m151744j(googleWordTranslator, "googleWordTranslator");
        Intrinsics.m151744j(reversoTranslator, "reversoTranslator");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(json, "json");
        this.context = context;
        this.server = server;
        this.offlineTranslationRepository = offlineTranslationRepository;
        this.booksDao = booksDao;
        this.stringResource = stringResource;
        this.remoteConfig = remoteConfig;
        this.notTranslatableRepository = notTranslatableRepository;
        this.googleWordTranslator = googleWordTranslator;
        this.reversoTranslator = reversoTranslator;
        this.applicationScope = applicationScope;
        Object systemService = context.getSystemService("notification");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.notificationManager = (NotificationManager) systemService;
        this.filtered = new HashSet();
        this.wordsCountViewModel = new WordsCountViewModel(filesManager, databaseHelper, json);
        this.bookEntity = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.offline.k0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WordTranslationWorker.m104479y(this.f111960b);
            }
        });
        this.translator = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.offline.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WordTranslationWorker.m104457P(this.f111962b);
            }
        });
        this.direction = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.offline.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WordTranslationWorker.m104480z(this.f111964b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final BookEntity m104445A() {
        return (BookEntity) this.bookEntity.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final Direction m104446B() {
        return (Direction) this.direction.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final Translator m104447E() {
        return (Translator) this.translator.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m104448F(List saved, final BookEntity bookEntity, final Direction direction, BookWordsDto cache, final Translator translator, final Continuation continuation) {
        final OfflineDictionarySaver offlineDictionarySaver = new OfflineDictionarySaver(this, direction, this.offlineTranslationRepository, continuation);
        final Set setKeySet = cache.getWordsCount().keySet();
        Intrinsics.m151743i(setKeySet, "<get-keys>(...)");
        int iMo101052b = this.remoteConfig.mo101052b("offline_translation_count");
        if ((translator == WordTranslator.GoogleWord || translator == WordTranslator.Reverso) ? false : true) {
            iMo101052b /= 10;
        }
        m104456O((saved.size() * 100.0f) / setKeySet.size());
        if (saved.size() == setKeySet.size()) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(ListenableWorker.Result.m41900d()));
            return;
        }
        HashSet hashSet = new HashSet(setKeySet);
        this.filtered = hashSet;
        hashSet.removeAll(CollectionsKt.m151147t1(saved));
        this.filtered.removeAll(CollectionsKt.m151147t1((List) BuildersKt__BuildersKt.m158290b(null, new WordTranslationWorker$loadFromBook$notTranslatable$1(this, direction, translator, null), 1, null)));
        Observable observableM149408d = Observable.m149402l(new ArrayList(this.filtered)).m149408d(iMo101052b);
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.offline.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordTranslationWorker.m104453K(translator, this, bookEntity, direction, setKeySet, (List) obj);
            }
        };
        Observable observableM149412i = observableM149408d.m149415o(new Function() { // from class: com.kursx.smartbook.offline.o0
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return WordTranslationWorker.m104454L(function1, obj);
            }
        }).m149404A(Schedulers.m150588a()).m149412i(new Action() { // from class: com.kursx.smartbook.offline.p0
            @Override // io.reactivex.functions.Action
            public final void run() throws ReversoStatusException {
                WordTranslationWorker.m104449G(translator, this, direction, setKeySet, bookEntity);
            }
        }).m149412i(new Action() { // from class: com.kursx.smartbook.offline.q0
            @Override // io.reactivex.functions.Action
            public final void run() {
                WordTranslationWorker.m104450H(continuation);
            }
        });
        final Function1 function2 = new Function1() { // from class: com.kursx.smartbook.offline.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordTranslationWorker.m104451I(this.f111982b, offlineDictionarySaver, (Throwable) obj);
            }
        };
        ConnectableObservable connectableObservableM149419s = observableM149412i.m149413k(new Consumer() { // from class: com.kursx.smartbook.offline.s0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                WordTranslationWorker.m104452J(function2, obj);
            }
        }).m149419s();
        connectableObservableM149419s.mo149407b(offlineDictionarySaver);
        this.disposable = connectableObservableM149419s.m150502F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final void m104449G(Translator translator, WordTranslationWorker wordTranslationWorker, Direction direction, Set set, BookEntity bookEntity) throws ReversoStatusException {
        try {
            if (translator == WordTranslator.GoogleWord) {
                Iterator it = new ArrayList(wordTranslationWorker.filtered).iterator();
                Intrinsics.m151743i(it, "iterator(...)");
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (wordTranslationWorker.isStopped()) {
                        return;
                    }
                    if (BuildersKt__BuildersKt.m158290b(null, new WordTranslationWorker$loadFromBook$observable$2$1(wordTranslationWorker, str, direction, null), 1, null) != null) {
                        wordTranslationWorker.filtered.remove(str);
                        wordTranslationWorker.m104456O(100.0f - ((wordTranslationWorker.filtered.size() * 100.0f) / set.size()));
                        Unit unit = Unit.f175455a;
                    }
                }
                return;
            }
            if (translator == WordTranslator.Reverso) {
                wordTranslationWorker.reversoTranslator.m106491t(false);
                Iterator it2 = new ArrayList(wordTranslationWorker.filtered).iterator();
                Intrinsics.m151743i(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (wordTranslationWorker.isStopped()) {
                        return;
                    }
                    try {
                        if (((ReversoResponse) BuildersKt.m158286e(new C15004xd96d53d4(CoroutineExceptionHandler.INSTANCE, wordTranslationWorker), new WordTranslationWorker$loadFromBook$observable$2$4(wordTranslationWorker, str2, direction, bookEntity, null))) != null) {
                            wordTranslationWorker.filtered.remove(str2);
                            wordTranslationWorker.m104456O(100.0f - ((wordTranslationWorker.filtered.size() * 100.0f) / set.size()));
                            Unit unit2 = Unit.f175455a;
                        }
                    } catch (ReversoStatusException e3) {
                        if (e3.getCode() == 429) {
                            Disposable disposable = wordTranslationWorker.disposable;
                            if (disposable == null || !disposable.mo149435d()) {
                                throw e3;
                            }
                        } else {
                            LoggerKt.m108356c(e3, null, 2, null);
                        }
                        Unit unit3 = Unit.f175455a;
                    } catch (InterruptedIOException e4) {
                        LoggerKt.m108356c(new Throwable("InterruptedIOException", e4), null, 2, null);
                        return;
                    }
                }
            }
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final void m104450H(Continuation continuation) {
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m150685b(ListenableWorker.Result.m41900d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Unit m104451I(WordTranslationWorker wordTranslationWorker, OfflineDictionarySaver offlineDictionarySaver, Throwable th) {
        try {
            Result.Companion companion = Result.INSTANCE;
            Intrinsics.m151741g(th);
            offlineDictionarySaver.onError(th);
            Result.m150685b(Unit.f175455a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m150685b(ResultKt.m150694a(th2));
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final void m104452J(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Pair m104453K(Translator translator, WordTranslationWorker wordTranslationWorker, BookEntity bookEntity, Direction direction, Set set, List buffered) throws IOException {
        Intrinsics.m151744j(buffered, "buffered");
        List listM104455M = wordTranslationWorker.m104455M(bookEntity, translator, buffered, direction);
        wordTranslationWorker.m104456O(100.0f - ((wordTranslationWorker.filtered.size() * 100.0f) / set.size()));
        return TuplesKt.m150704a(translator, listM104455M);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Pair m104454L(Function1 function1, Object p2) {
        Intrinsics.m151744j(p2, "p0");
        return (Pair) function1.invoke(p2);
    }

    /* JADX INFO: renamed from: M */
    private final List m104455M(BookEntity bookEntity, Translator type, List wordsSubList, Direction direction) throws IOException {
        if (isStopped()) {
            return CollectionsKt.m151042n();
        }
        try {
            List<ServerTranslation> listMo106073a = this.server.mo106073a(type, direction, wordsSubList, bookEntity.getFilename());
            if (listMo106073a == null) {
                listMo106073a = CollectionsKt.m151042n();
            }
            HashSet hashSet = new HashSet();
            for (ServerTranslation serverTranslation : listMo106073a) {
                hashSet.add(serverTranslation.getText());
                this.filtered.remove(serverTranslation.getText());
            }
            if (type == WordTranslator.YandexWord) {
                for (Object obj : CollectionsKt.m151102P0(wordsSubList, hashSet)) {
                    Intrinsics.m151743i(obj, "next(...)");
                    BuildersKt__BuildersKt.m158290b(null, new WordTranslationWorker$processSublist$1(this, (String) obj, direction, type, null), 1, null);
                }
            }
            return listMo106073a;
        } catch (IOException e3) {
            Disposable disposable = this.disposable;
            if (disposable != null && !disposable.mo149435d()) {
                throw e3;
            }
            return CollectionsKt.m151042n();
        } catch (HttpException e4) {
            Disposable disposable2 = this.disposable;
            if (disposable2 != null && !disposable2.mo149435d()) {
                throw e4;
            }
            return CollectionsKt.m151042n();
        } catch (Throwable th) {
            LoggerKt.m108355b(th, "Throwable");
            return CollectionsKt.m151042n();
        }
    }

    /* JADX INFO: renamed from: O */
    private final void m104456O(float progress) {
        if (isStopped()) {
            return;
        }
        NotificationCompat.Builder builder = null;
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new WordTranslationWorker$showProgress$1(this, progress, null), 3, null);
        NotificationCompat.Builder builder2 = this.notificationBuilder;
        if (builder2 == null) {
            Intrinsics.m151734B("notificationBuilder");
            builder2 = null;
        }
        builder2.m26578A(100, (int) progress, false);
        NotificationCompat.Builder builder3 = this.notificationBuilder;
        if (builder3 == null) {
            Intrinsics.m151734B("notificationBuilder");
            builder3 = null;
        }
        String str = String.format("%.2f%%", Arrays.copyOf(new Object[]{Float.valueOf(progress)}, 1));
        Intrinsics.m151743i(str, "format(...)");
        builder3.m26601o(str);
        NotificationManager notificationManager = this.notificationManager;
        NotificationCompat.Builder builder4 = this.notificationBuilder;
        if (builder4 == null) {
            Intrinsics.m151734B("notificationBuilder");
        } else {
            builder = builder4;
        }
        notificationManager.notify(1, builder.m26589b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Translator m104457P(WordTranslationWorker wordTranslationWorker) {
        String strM41878k = wordTranslationWorker.getInputData().m41878k("TRANSLATOR");
        Translator translatorM102627a = strM41878k != null ? Translator.INSTANCE.m102627a(strM41878k) : null;
        Intrinsics.m151741g(translatorM102627a);
        return translatorM102627a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final BookEntity m104479y(WordTranslationWorker wordTranslationWorker) {
        String strM41878k = wordTranslationWorker.getInputData().m41878k("FILE_NAME");
        BookEntity bookEntityMo101436b = strM41878k != null ? wordTranslationWorker.booksDao.mo101436b(strM41878k) : null;
        Intrinsics.m151741g(bookEntityMo101436b);
        return bookEntityMo101436b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Direction m104480z(WordTranslationWorker wordTranslationWorker) {
        String strM41878k = wordTranslationWorker.getInputData().m41878k("DIRECTION");
        Direction direction = strM41878k != null ? new Direction(strM41878k) : null;
        Intrinsics.m151741g(direction);
        return direction;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Disposable getDisposable() {
        return this.disposable;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final StringResource getStringResource() {
        return this.stringResource;
    }

    /* JADX INFO: renamed from: N */
    public final void m104483N(Disposable disposable) {
        this.disposable = disposable;
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new C150032(null), continuation);
    }

    @Override // androidx.work.CoroutineWorker
    public Object getForegroundInfo(Continuation continuation) {
        ForegroundInfo foregroundInfo;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            OfflineDictionaryNotifications.f111578a.m104233a(this.context);
        }
        NotificationCompat.Builder builder = null;
        NotificationCompat.Builder builderM26588a = new NotificationCompat.Builder(this.context, "offline_downloading").m26581D(null).m26580C(R.mipmap.f111757a).m26602p(m104445A().m101709n(this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117907x2, new Object[0]))).m26583F(this.context.getString(TranslatorExtensionsKt.m110173b(m104447E()))).m26610y(true).m26588a(R.mipmap.f111757a, this.context.getString(com.kursx.smartbook.shared.R.string.f117621S), WorkManager.m41938f(getApplicationContext()).mo41942c(getId()));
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
