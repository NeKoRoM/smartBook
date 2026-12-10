package com.kursx.smartbook.p214di.module;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.p011db.SqlDriver;
import com.json.C13832nb;
import com.kursx.smartbook.SmartBook;
import com.kursx.smartbook.database.dao.BookStatisticsDao;
import com.kursx.smartbook.database.dao.DividingDao;
import com.kursx.smartbook.database.dao.EmphasisDao;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.database.dao.NotTranslatableDao;
import com.kursx.smartbook.database.dao.NotificationDao;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.database.dao.RewordReferenceDao;
import com.kursx.smartbook.database.dao.TextTranslationDao;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.dictionary.SDSynchronization;
import com.kursx.smartbook.dictionary.SynchronizationModule;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.offline.EmphasisManager;
import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepositoryImpl;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.StaticWordSelector;
import com.kursx.smartbook.server.EmphasisM;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\"2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020%2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u00020(2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0002062\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u0002092\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020<2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020?2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020B2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bC\u0010DJ\u0017\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020EH\u0007¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u00020J2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020M2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u00020P2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bQ\u0010RJ\u0019\u0010T\u001a\u00020S2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bT\u0010UJ\u0019\u0010W\u001a\u00020V2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bW\u0010XJ\u0019\u0010Z\u001a\u00020Y2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bZ\u0010[J\u0019\u0010]\u001a\u00020\\2\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b]\u0010^J/\u0010d\u001a\u00020c2\u0006\u0010_\u001a\u00020\u00192\u0006\u0010`\u001a\u0002092\u0006\u0010b\u001a\u00020a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\bd\u0010e¨\u0006f"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/DBModule;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/DBHelper;", "databaseHelper", "Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "ankiCardsDao", "Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "sdWordsDao", "Lcom/kursx/smartbook/export/reword/ReWordDao;", "reWordDao", "Lcom/kursx/smartbook/dictionary/SDSynchronization;", "sdSynchronization", "Lcom/kursx/smartbook/db/dao/WordsDao;", "g", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/DBHelper;Lcom/kursx/smartbook/export/anki/AnkiCardsDao;Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;Lcom/kursx/smartbook/export/reword/ReWordDao;Lcom/kursx/smartbook/dictionary/SDSynchronization;)Lcom/kursx/smartbook/db/dao/WordsDao;", "Landroid/content/Context;", "context", "Lapp/cash/sqldelight/db/SqlDriver;", "v", "(Landroid/content/Context;)Lapp/cash/sqldelight/db/SqlDriver;", "dbHelper", "Landroid/database/sqlite/SQLiteDatabase;", "u", "(Lcom/kursx/smartbook/db/DBHelper;)Landroid/database/sqlite/SQLiteDatabase;", "Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "t", "(Lcom/kursx/smartbook/db/DBHelper;)Lcom/kursx/smartbook/db/dao/sb/SBWordsDao;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "c", "(Lcom/kursx/smartbook/db/DBHelper;)Lcom/kursx/smartbook/db/dao/BooksDao;", "Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "a", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "Lcom/kursx/smartbook/database/dao/EmphasisDao;", "f", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/EmphasisDao;", "Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "r", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/RecommendationsDao;", "Lcom/kursx/smartbook/offline/EmphasisManager;", "emphasisManager", "Lcom/kursx/smartbook/server/EmphasisM;", "e", "(Lcom/kursx/smartbook/offline/EmphasisManager;)Lcom/kursx/smartbook/server/EmphasisM;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/DBHelper;)Lcom/kursx/smartbook/db/dao/BookmarksDao;", "Lcom/kursx/smartbook/db/DatabaseHelper;", "h", "(Lcom/kursx/smartbook/db/DBHelper;)Lcom/kursx/smartbook/db/DatabaseHelper;", "Lcom/kursx/smartbook/database/dao/RewordReferenceDao;", "s", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/RewordReferenceDao;", "Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", TtmlNode.TAG_P, "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/ReadingTimeDao;", "Lcom/kursx/smartbook/database/dao/NotTranslatableDao;", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/NotTranslatableDao;", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", C13832nb.f102296q, "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "i", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/KnownWordsDao;", "Lcom/kursx/smartbook/reader/StaticWordSelector;", "staticWordSelector", "Lcom/kursx/smartbook/db/dao/WordSelector;", "y", "(Lcom/kursx/smartbook/reader/StaticWordSelector;)Lcom/kursx/smartbook/db/dao/WordSelector;", "Lcom/kursx/smartbook/database/dao/NotificationDao;", "m", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/NotificationDao;", "Lcom/kursx/smartbook/database/dao/DividingDao;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/DividingDao;", "Lcom/kursx/smartbook/database/dao/TextTranslationDao;", "w", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/dao/TextTranslationDao;", "Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "l", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/repository/NotTranslatableRepository;", "Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "x", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/repository/TextTranslationRepository;", "Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "o", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "j", "(Landroid/content/Context;)Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "writableDatabase", "readingTimeDao", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", CampaignEx.JSON_KEY_AD_Q, "(Landroid/database/sqlite/SQLiteDatabase;Lcom/kursx/smartbook/database/dao/ReadingTimeDao;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/prefs/Preferences;)Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class DBModule {

    /* JADX INFO: renamed from: a */
    public static final DBModule f108387a = new DBModule();

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f108388a;

        static {
            int[] iArr = new int[SynchronizationApp.values().length];
            try {
                iArr[SynchronizationApp.ReWord.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SynchronizationApp.Anki.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SynchronizationApp.SmartDictionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f108388a = iArr;
        }
    }

    private DBModule() {
    }

    /* JADX INFO: renamed from: a */
    public final BookStatisticsDao m101909a(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101232a();
    }

    /* JADX INFO: renamed from: b */
    public final BookmarksDao m101910b(DBHelper dbHelper) {
        Intrinsics.m151744j(dbHelper, "dbHelper");
        return dbHelper.mo101349c();
    }

    /* JADX INFO: renamed from: c */
    public final BooksDao m101911c(DBHelper dbHelper) {
        Intrinsics.m151744j(dbHelper, "dbHelper");
        return dbHelper.mo101351e();
    }

    /* JADX INFO: renamed from: d */
    public final DividingDao m101912d(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101233b();
    }

    /* JADX INFO: renamed from: e */
    public final EmphasisM m101913e(EmphasisManager emphasisManager) {
        Intrinsics.m151744j(emphasisManager, "emphasisManager");
        return emphasisManager;
    }

    /* JADX INFO: renamed from: f */
    public final EmphasisDao m101914f(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101234c();
    }

    /* JADX INFO: renamed from: g */
    public final WordsDao m101915g(Preferences prefs, DBHelper databaseHelper, AnkiCardsDao ankiCardsDao, SDWordsDao sdWordsDao, ReWordDao reWordDao, SDSynchronization sdSynchronization) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(ankiCardsDao, "ankiCardsDao");
        Intrinsics.m151744j(sdWordsDao, "sdWordsDao");
        Intrinsics.m151744j(reWordDao, "reWordDao");
        Intrinsics.m151744j(sdSynchronization, "sdSynchronization");
        int i3 = WhenMappings.f108388a[SynchronizationModule.f108744a.m102270a(prefs, sdSynchronization).ordinal()];
        if (i3 == 1) {
            return reWordDao;
        }
        if (i3 != 2) {
            return i3 != 3 ? databaseHelper.mo101348b() : sdWordsDao;
        }
        return ankiCardsDao;
    }

    /* JADX INFO: renamed from: h */
    public final DatabaseHelper m101916h(DBHelper dbHelper) {
        Intrinsics.m151744j(dbHelper, "dbHelper");
        return dbHelper;
    }

    /* JADX INFO: renamed from: i */
    public final KnownWordsDao m101917i(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101235d();
    }

    /* JADX INFO: renamed from: j */
    public final KnownWordsRepository m101918j(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101236e();
    }

    /* JADX INFO: renamed from: k */
    public final NotTranslatableDao m101919k(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101237f();
    }

    /* JADX INFO: renamed from: l */
    public final NotTranslatableRepository m101920l(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101238g();
    }

    /* JADX INFO: renamed from: m */
    public final NotificationDao m101921m(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101239h();
    }

    /* JADX INFO: renamed from: n */
    public final OfflineTranslationDao m101922n(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101240i();
    }

    /* JADX INFO: renamed from: o */
    public final OfflineTranslationRepository m101923o(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101241j();
    }

    /* JADX INFO: renamed from: p */
    public final ReadingTimeDao m101924p(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101242k();
    }

    /* JADX INFO: renamed from: q */
    public final ReadingTimeRepository m101925q(SQLiteDatabase writableDatabase, ReadingTimeDao readingTimeDao, BookStatisticsRepository bookStatisticsRepository, Preferences prefs) {
        Intrinsics.m151744j(writableDatabase, "writableDatabase");
        Intrinsics.m151744j(readingTimeDao, "readingTimeDao");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(prefs, "prefs");
        return new ReadingTimeRepositoryImpl(writableDatabase, readingTimeDao, bookStatisticsRepository, prefs);
    }

    /* JADX INFO: renamed from: r */
    public final RecommendationsDao m101926r(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101243l();
    }

    /* JADX INFO: renamed from: s */
    public final RewordReferenceDao m101927s(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101245n();
    }

    /* JADX INFO: renamed from: t */
    public final SBWordsDao m101928t(DBHelper dbHelper) {
        Intrinsics.m151744j(dbHelper, "dbHelper");
        return dbHelper.mo101348b();
    }

    /* JADX INFO: renamed from: u */
    public final SQLiteDatabase m101929u(DBHelper dbHelper) {
        Intrinsics.m151744j(dbHelper, "dbHelper");
        return dbHelper.getWritableDatabase();
    }

    /* JADX INFO: renamed from: v */
    public final SqlDriver m101930v(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101246o();
    }

    /* JADX INFO: renamed from: w */
    public final TextTranslationDao m101931w(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101247p();
    }

    /* JADX INFO: renamed from: x */
    public final TextTranslationRepository m101932x(Context context) {
        Intrinsics.m151744j(context, "context");
        return ((SmartBook) context).m100052i().m101248q();
    }

    /* JADX INFO: renamed from: y */
    public final WordSelector m101933y(StaticWordSelector staticWordSelector) {
        Intrinsics.m151744j(staticWordSelector, "staticWordSelector");
        return staticWordSelector;
    }
}
