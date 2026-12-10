package com.kursx.smartbook.p211db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.entities.PagesMode;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.p211db.dao.BookmarksDaoImpl;
import com.kursx.smartbook.p211db.dao.BooksDaoImpl;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.migration.Migration53;
import com.kursx.smartbook.p211db.migration.Migration61;
import com.kursx.smartbook.p211db.migration.Migration67;
import com.kursx.smartbook.p211db.migration.Migration68;
import com.kursx.smartbook.p211db.migration.Migration74;
import com.kursx.smartbook.p211db.migration.Migration77;
import com.kursx.smartbook.p211db.migration.Migration84;
import com.kursx.smartbook.p211db.migration.Migration90;
import com.kursx.smartbook.p211db.migration.Migration94;
import com.kursx.smartbook.p211db.migration.Migration95;
import com.kursx.smartbook.p211db.migration.Migration97;
import com.kursx.smartbook.p211db.migration.Migration99;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.NarratorMode;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.FileLogger;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.sql.SQLException;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002By\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b(\u0010)J@\u0010/\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*2&\u0010.\u001a\"\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020-0,H\u0096@¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00109R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00109R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00109R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00109R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010L\u001a\u00020G8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010P\u001a\u00020M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010N\u001a\u0004\bB\u0010OR\u001a\u0010U\u001a\u00020Q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bH\u0010T¨\u0006V"}, m150671d2 = {"Lcom/kursx/smartbook/db/DBHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Lcom/kursx/smartbook/db/DatabaseHelper;", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/migration/Migration99;", "migration99", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "offlineTranslationDao", "Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "recommendationsDao", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Ljavax/inject/Provider;Ljavax/inject/Provider;Lcom/kursx/smartbook/prefs/Preferences;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V", "Landroid/database/sqlite/SQLiteDatabase;", "database", "", "raw", "", CampaignEx.JSON_KEY_AD_Q, "(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)V", "clear", "()V", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/database/sqlite/SQLiteDatabase;I)V", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lkotlin/Function4;", "", "callback", "a", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "c", "Lkotlinx/coroutines/CoroutineScope;", "getApplicationScope", "()Lkotlinx/coroutines/CoroutineScope;", "Ljavax/inject/Provider;", "f", "g", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/FileLogger;", "l", "Lkotlin/Lazy;", C13832nb.f102296q, "()Lcom/kursx/smartbook/shared/FileLogger;", "fileLogger", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "m", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", TtmlNode.TAG_P, "()Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "sbWordsDao", "Lcom/kursx/smartbook/db/dao/BookmarksDaoImpl;", "Lcom/kursx/smartbook/db/dao/BookmarksDaoImpl;", "()Lcom/kursx/smartbook/db/dao/BookmarksDaoImpl;", "bookmarksDao", "Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "o", "Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "()Lcom/kursx/smartbook/db/dao/BooksDaoImpl;", "booksDao", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Singleton
@SourceDebugExtension
public final class DBHelper extends SQLiteOpenHelper implements DatabaseHelper {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Provider directoriesManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Provider filesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Provider migration99;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Provider bookStatisticsRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Provider offlineTranslationDao;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Provider recommendationsDao;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy fileLogger;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final SBWordsDao sbWordsDao;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final BookmarksDaoImpl bookmarksDao;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final BooksDaoImpl booksDao;

    /* JADX INFO: renamed from: com.kursx.smartbook.db.DBHelper$onUpgrade$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.db.DBHelper$onUpgrade$1", m151441f = "DBHelper.kt", m151442l = {158}, m151443m = "invokeSuspend")
    static final class C145581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f107650l;

        C145581(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DBHelper.this.new C145581(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145581) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f107650l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                RecommendationsDao recommendationsDao = (RecommendationsDao) DBHelper.this.recommendationsDao.get();
                this.f107650l = 1;
                if (recommendationsDao.mo101215h(this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.db.DBHelper$onUpgrade$2 */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.db.DBHelper$onUpgrade$2", m151441f = "DBHelper.kt", m151442l = {172, 173}, m151443m = "invokeSuspend")
    static final class C145592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f107652l;

        C145592(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DBHelper.this.new C145592(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C145592) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f107652l;
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            OfflineTranslationDao offlineTranslationDao = (OfflineTranslationDao) DBHelper.this.offlineTranslationDao.get();
            String id = WordTranslator.Reverso.getId();
            this.f107652l = 1;
            if (offlineTranslationDao.mo101185b(id, this) == objF) {
                return objF;
            }
            OfflineTranslationDao offlineTranslationDao2 = (OfflineTranslationDao) DBHelper.this.offlineTranslationDao.get();
            String id2 = WordTranslator.Oxford.getId();
            this.f107652l = 2;
            if (offlineTranslationDao2.mo101185b(id2, this) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBHelper(Context context, CoroutineScope applicationScope, Provider directoriesManager, Provider filesManager, Preferences prefs, Provider migration99, Provider bookStatisticsRepository, Provider offlineTranslationDao, Provider recommendationsDao) {
        super(context, "smartbook", (SQLiteDatabase.CursorFactory) null, 127);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(migration99, "migration99");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(offlineTranslationDao, "offlineTranslationDao");
        Intrinsics.m151744j(recommendationsDao, "recommendationsDao");
        this.context = context;
        this.applicationScope = applicationScope;
        this.directoriesManager = directoriesManager;
        this.filesManager = filesManager;
        this.prefs = prefs;
        this.migration99 = migration99;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.offlineTranslationDao = offlineTranslationDao;
        this.recommendationsDao = recommendationsDao;
        this.fileLogger = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.db.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DBHelper.m101344k(this.f107760b);
            }
        });
        this.sbWordsDao = new SBWordsDao(getWritableDatabase());
        this.bookmarksDao = new BookmarksDaoImpl(getWritableDatabase(), bookStatisticsRepository);
        this.booksDao = new BooksDaoImpl(context, getWritableDatabase(), bookStatisticsRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final FileLogger m101344k(DBHelper dBHelper) {
        CoroutineScope coroutineScope = dBHelper.applicationScope;
        Object obj = dBHelper.directoriesManager.get();
        Intrinsics.m151743i(obj, "get(...)");
        return new FileLogger(coroutineScope, (DirectoriesManager) obj);
    }

    /* JADX INFO: renamed from: n */
    private final FileLogger m101345n() {
        return (FileLogger) this.fileLogger.getValue();
    }

    /* JADX INFO: renamed from: q */
    private final void m101346q(SQLiteDatabase database, String raw) {
        try {
            database.execSQL(raw);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.kursx.smartbook.p211db.DatabaseHelper
    /* JADX INFO: renamed from: a */
    public Object mo101347a(ReadingTimeRepository readingTimeRepository, Function4 function4, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158454b(), new DBHelper$sendBookStatistics$2(this, readingTimeRepository, function4, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.p211db.DatabaseHelper
    public void clear() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            writableDatabase.execSQL("DELETE FROM enword");
            writableDatabase.execSQL("DELETE FROM ruword");
            writableDatabase.execSQL("DELETE FROM pairword");
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // com.kursx.smartbook.p211db.DatabaseHelper
    /* JADX INFO: renamed from: d */
    public void mo101350d(SQLiteDatabase database, int oldVersion) {
        Intrinsics.m151744j(database, "database");
        if (oldVersion < 54) {
            Migration53.f107917a.m101526a(database);
        }
        if (oldVersion < 61) {
            Migration61.f107918a.m101527a(database);
        }
        if (oldVersion < 67) {
            Migration67.f107919a.m101528a(database);
        }
        if (oldVersion < 68) {
            Migration68.f107920a.m101529a(database);
        }
        if (oldVersion < 77) {
            Migration77.f107922a.m101532a(database);
        }
        if (oldVersion < 74) {
            Migration74.f107921a.m101531a(database);
        }
        if (oldVersion < 83) {
            database.execSQL("UPDATE book SET config = '{\"chapters\":[{\"chapterName\":\"1# My Family\"},{\"chapterName\":\"2# Meg\"},{\"chapterName\":\"3# Russo\"},{\"chapterName\":\"4# Holidays\"},{\"chapterName\":\"5# Amazing London\"},{\"chapterName\":\"6# Lunches for School\"},{\"chapterName\":\"7# Music\"},{\"chapterName\":\"8# The USA\"},{\"chapterName\":\"9# Little White Dog\"},{\"chapterName\":\"10# Nature\"},{\"chapterName\":\"11# Hobby\"},{\"chapterName\":\"12# Traveling\"},{\"chapterName\":\"13# Friendship\"},{\"chapterName\":\"14# Family\"},{\"chapterName\":\"15# Weather\"},{\"chapterName\":\"16# Great Britain\"},{\"chapterName\":\"17# Ecological Proplems\"},{\"chapterName\":\"18# Leisure Time\"},{\"chapterName\":\"19# Giraffes\"},{\"chapterName\":\"20# Joseph Blackwell\"},{\"chapterName\":\"21# Peter Swanton\"},{\"chapterName\":\"22# Eating Habits and Healthy Lifestyle\"}]}' WHERE filename = 'collection_of_simple_english_texts.sb'");
        }
        if (oldVersion < 85) {
            database.execSQL("DELETE FROM book WHERE config = ''");
        }
        if (oldVersion < 86) {
            database.execSQL("ALTER TABLE enword ADD COLUMN lang VARCHAR DEFAULT 'en';");
        }
        if (oldVersion < 97) {
            m101346q(database, "ALTER TABLE book ADD COLUMN language VARCHAR;");
            m101346q(database, "ALTER TABLE book ADD COLUMN translation VARCHAR;");
        }
        if (oldVersion < 100) {
            database.execSQL("UPDATE book SET translation = 'ru' WHERE filename LIKE '%.sb' OR filename LIKE '%.sb2'");
        }
        if (oldVersion < 103) {
            new SBWordsDao(database).m101511t();
        }
        if (oldVersion < 109) {
            m101346q(database, "ALTER TABLE book ADD COLUMN encoding VARCHAR;");
        }
        if (oldVersion < 110) {
            m101346q(database, "ALTER TABLE book ADD COLUMN splitter VARCHAR DEFAULT '(\n\n|\r\n\r\n)';");
        }
        if (oldVersion < 111) {
            database.execSQL("UPDATE book SET version = 1 WHERE filename LIKE '%.epub';");
        }
        if (oldVersion < 114) {
            m101346q(database, "UPDATE enword SET tags = replace(tags,'Smart Book,','')");
            m101346q(database, "UPDATE ruword SET tags = replace(tags,'Smart Book,','')");
            m101346q(database, "UPDATE enword SET tags = replace(tags,'smart_book,','')");
            m101346q(database, "UPDATE ruword SET tags = replace(tags,'smart_book,','')");
            m101346q(database, "UPDATE enword SET word = replace(word,'''''','''')");
            m101346q(database, "UPDATE ruword SET word = replace(word,'''''','''')");
        }
        if (oldVersion < 119) {
            database.execSQL("DELETE FROM bookmark WHERE chapters_path = ''");
        }
        if (oldVersion < 126) {
            m101346q(database, "ALTER TABLE book ADD COLUMN level VARCHAR;");
        }
    }

    @Override // com.kursx.smartbook.p211db.DatabaseHelper
    /* JADX INFO: renamed from: l, reason: from getter and merged with bridge method [inline-methods] */
    public BookmarksDaoImpl mo101349c() {
        return this.bookmarksDao;
    }

    @Override // com.kursx.smartbook.p211db.DatabaseHelper
    /* JADX INFO: renamed from: m, reason: from getter and merged with bridge method [inline-methods] */
    public BooksDaoImpl mo101351e() {
        return this.booksDao;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        try {
            database.execSQL("CREATE TABLE `enword` (`lang` VARCHAR , `en_transcription` VARCHAR , `added` VARCHAR , `tags` VARCHAR , `_id` INTEGER PRIMARY KEY AUTOINCREMENT , `part_of_speech` INTEGER , `word` VARCHAR )");
            database.execSQL("CREATE TABLE `ruword` (`added` VARCHAR , `tags` VARCHAR , `_id` INTEGER PRIMARY KEY AUTOINCREMENT , `part_of_speech` INTEGER , `word` VARCHAR )");
            database.execSQL("CREATE TABLE `pairword` (`context` VARCHAR , `english` INTEGER , `russian` INTEGER , `_id` INTEGER PRIMARY KEY AUTOINCREMENT )");
            database.execSQL("CREATE TABLE `bookmark` (`filename` VARCHAR , `chapters_path` VARCHAR , `dividing` VARCHAR , `deleted` SMALLINT , `last` SMALLINT , `position` INTEGER , `time` BIGINT , `_id` INTEGER PRIMARY KEY AUTOINCREMENT )");
            database.execSQL("CREATE TABLE `book` (`level` VARCHAR , `author` VARCHAR , `config` VARCHAR , `encoding` VARCHAR , `filename` VARCHAR , `hash` VARCHAR , `premium` SMALLINT , `wrapped` SMALLINT , `language` VARCHAR , `english_name` VARCHAR , `offline` SMALLINT , `splitter` VARCHAR , `thumbnail` VARCHAR , `translation` VARCHAR , `used` INTEGER , `version` FLOAT , `_id` INTEGER PRIMARY KEY AUTOINCREMENT )");
            database.execSQL("CREATE TABLE `daytime` (`book` VARCHAR , `date` VARCHAR , `sent` SMALLINT , `time` BIGINT , `_id` INTEGER PRIMARY KEY AUTOINCREMENT )");
            database.execSQL("CREATE TABLE `lang` (`author` VARCHAR , `book` INTEGER , `lang` VARCHAR , `name` VARCHAR , `_id` INTEGER PRIMARY KEY AUTOINCREMENT )");
        } catch (SQLException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion) {
        String strMo104948i;
        Intrinsics.m151744j(database, "database");
        m101345n().m108279a("MIGRATION", oldVersion + "->" + newVersion);
        BookmarksDaoImpl bookmarksDaoImpl = new BookmarksDaoImpl(database, this.bookStatisticsRepository);
        BooksDaoImpl booksDaoImpl = new BooksDaoImpl(this.context, database, this.bookStatisticsRepository);
        mo101350d(database, oldVersion);
        if (oldVersion < 80) {
            this.prefs.m104931C(SBKey.INSTALL_DATE.f112606c, "2020-07-01");
        }
        if (oldVersion < 82) {
            this.prefs.m104931C(new SBKey(ASCIISecrets.f117213a.m108153v(), null, 2, null), TextTranslator.Text.getId());
        }
        if (oldVersion < 84) {
            Migration84 migration84 = Migration84.f107923a;
            Context context = this.context;
            Object obj = this.filesManager.get();
            Intrinsics.m151743i(obj, "get(...)");
            migration84.m101533a(context, booksDaoImpl, (FilesManager) obj);
        }
        if (oldVersion < 90) {
            Migration90.f107924a.m101534a(database, this.prefs);
        }
        if (oldVersion < 94) {
            Migration94 migration94 = Migration94.f107925a;
            Context context2 = this.context;
            Object obj2 = this.directoriesManager.get();
            Intrinsics.m151743i(obj2, "get(...)");
            migration94.m101535a(booksDaoImpl, bookmarksDaoImpl, context2, (DirectoriesManager) obj2);
        }
        if (oldVersion < 95) {
            Migration95 migration95 = Migration95.f107926a;
            Object obj3 = this.directoriesManager.get();
            Intrinsics.m151743i(obj3, "get(...)");
            migration95.m101536a(booksDaoImpl, (DirectoriesManager) obj3);
        }
        if (oldVersion < 97) {
            Migration97.f107927a.m101542c(this.prefs, booksDaoImpl, database);
        }
        if (oldVersion < 99) {
            ((Migration99) this.migration99.get()).m101543a(booksDaoImpl);
        }
        if (oldVersion < 105) {
            Preferences preferences = this.prefs;
            SBKey.SETTINGS_TYPEFACE settings_typeface = SBKey.SETTINGS_TYPEFACE.f112711c;
            if (!preferences.mo104940a(settings_typeface)) {
                this.prefs.m104931C(settings_typeface, "droidserif_regular");
            }
            Preferences preferences2 = this.prefs;
            SBKey.SETTINGS_TRANSLATION_TYPEFACE settings_translation_typeface = SBKey.SETTINGS_TRANSLATION_TYPEFACE.f112709c;
            if (!preferences2.mo104940a(settings_translation_typeface)) {
                Preferences preferences3 = this.prefs;
                preferences3.m104931C(settings_translation_typeface, ArraysKt.m150978h0(new String[]{"ru", "uk", "be"}, preferences3.m104959v()) ? "roboto" : "droidserif_regular");
            }
        }
        if (oldVersion < 107) {
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new C145581(null), 3, null);
        }
        if (oldVersion < 113) {
            Preferences preferences4 = this.prefs;
            SBKey.SETTINGS_VOICES settings_voices = SBKey.SETTINGS_VOICES.f112713c;
            String strM104958u = preferences4.m104958u(settings_voices);
            if (strM104958u != null) {
                Preferences preferences5 = this.prefs;
                preferences5.m104931C(settings_voices.m104992b(Preferences.m104927l(preferences5, SBKey.SETTINGS_TTS_ENGINE.f112710c, null, 2, null)), strM104958u);
            }
        }
        if (oldVersion < 116) {
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new C145592(null), 3, null);
        }
        if (oldVersion < 117 && (strMo104948i = this.prefs.mo104948i("PREFERRED_LANGUAGE")) != null) {
            this.prefs.m104931C(SBKey.PREFERRED_LANGUAGES.f112642c, strMo104948i);
        }
        boolean z2 = true;
        if (oldVersion < 120) {
            Preferences preferences6 = this.prefs;
            SBKey.SETTINGS_PAGER settings_pager = SBKey.SETTINGS_PAGER.f112691c;
            boolean zM104950k = preferences6.m104950k(settings_pager, false);
            this.prefs.m104937I(settings_pager);
            if (zM104950k) {
                if (this.context.getResources().getInteger(R.integer.f114267a) == 1) {
                    this.prefs.m104931C(settings_pager, PagesMode.Top.getValue());
                } else {
                    this.prefs.m104931C(settings_pager, PagesMode.Bottom.getValue());
                }
            }
        }
        if (oldVersion < 121 && this.prefs.m104950k(SBKey.SETTINGS_AUTO_SPEECH.f112673c, false)) {
            this.prefs.m104931C(SBKey.SETTINGS_NARRATOR.f112689c, NarratorMode.Source.getValue());
        }
        if (oldVersion < 122) {
            this.prefs.m104937I(SBKey.RAFFLES.f112648c);
        }
        if (oldVersion < 123) {
            Preferences preferences7 = this.prefs;
            SBKey.SETTING_SHOW_RECOMMENDATIONS setting_show_recommendations = SBKey.SETTING_SHOW_RECOMMENDATIONS.f112718c;
            if (!preferences7.mo104940a(SBKey.NIGHT_RECOMMENDATIONS_COLOR.f112628c) && !this.prefs.mo104940a(SBKey.RECOMMENDATIONS_COLOR.f112655c)) {
                z2 = false;
            }
            preferences7.m104932D(setting_show_recommendations, z2);
        }
    }

    @Override // com.kursx.smartbook.p211db.DatabaseHelper
    /* JADX INFO: renamed from: p, reason: from getter and merged with bridge method [inline-methods] */
    public SBWordsDao mo101348b() {
        return this.sbWordsDao;
    }
}
