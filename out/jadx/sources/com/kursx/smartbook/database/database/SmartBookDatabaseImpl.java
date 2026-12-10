package com.kursx.smartbook.database.database;

import app.cash.sqldelight.SuspendingTransacterImpl;
import app.cash.sqldelight.p011db.AfterVersion;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import com.json.C13832nb;
import com.kursx.smartbook.database.SmartBookDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import tables.BookStatisticsQueries;
import tables.DividingQueries;
import tables.EmphasisQueries;
import tables.KnownWordsQueries;
import tables.NotTranslatableQueries;
import tables.NotificationQueries;
import tables.OfflineTranslationQueries;
import tables.ReadingTimeQueries;
import tables.ReadingTimeV2Queries;
import tables.RecommendationQueries;
import tables.RewordReferenceQueries;
import tables.TextTranslationQueries;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001FB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0013\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010+\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b\u000e\u0010*R\u001a\u00100\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b.\u0010/R\u001a\u00105\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u001a\u0010:\u001a\u0002068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b\u0019\u00109R\u001a\u0010?\u001a\u00020;8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b#\u0010>R\u001a\u0010E\u001a\u00020@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D¨\u0006G"}, m150671d2 = {"Lcom/kursx/smartbook/database/database/SmartBookDatabaseImpl;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "Ltables/BookStatisticsQueries;", "c", "Ltables/BookStatisticsQueries;", "i", "()Ltables/BookStatisticsQueries;", "bookStatisticsQueries", "Ltables/DividingQueries;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ltables/DividingQueries;", "()Ltables/DividingQueries;", "dividingQueries", "Ltables/EmphasisQueries;", "e", "Ltables/EmphasisQueries;", "j", "()Ltables/EmphasisQueries;", "emphasisQueries", "Ltables/KnownWordsQueries;", "f", "Ltables/KnownWordsQueries;", "g", "()Ltables/KnownWordsQueries;", "knownWordsQueries", "Ltables/NotTranslatableQueries;", "Ltables/NotTranslatableQueries;", "()Ltables/NotTranslatableQueries;", "notTranslatableQueries", "Ltables/NotificationQueries;", "h", "Ltables/NotificationQueries;", "a", "()Ltables/NotificationQueries;", "notificationQueries", "Ltables/OfflineTranslationQueries;", "Ltables/OfflineTranslationQueries;", "()Ltables/OfflineTranslationQueries;", "offlineTranslationQueries", "Ltables/ReadingTimeQueries;", "Ltables/ReadingTimeQueries;", "getReadingTimeQueries", "()Ltables/ReadingTimeQueries;", "readingTimeQueries", "Ltables/ReadingTimeV2Queries;", CampaignEx.JSON_KEY_AD_K, "Ltables/ReadingTimeV2Queries;", "()Ltables/ReadingTimeV2Queries;", "readingTimeV2Queries", "Ltables/RecommendationQueries;", "l", "Ltables/RecommendationQueries;", "()Ltables/RecommendationQueries;", "recommendationQueries", "Ltables/RewordReferenceQueries;", "m", "Ltables/RewordReferenceQueries;", "()Ltables/RewordReferenceQueries;", "rewordReferenceQueries", "Ltables/TextTranslationQueries;", C13832nb.f102296q, "Ltables/TextTranslationQueries;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ltables/TextTranslationQueries;", "textTranslationQueries", "Schema", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class SmartBookDatabaseImpl extends SuspendingTransacterImpl implements SmartBookDatabase {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BookStatisticsQueries bookStatisticsQueries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DividingQueries dividingQueries;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final EmphasisQueries emphasisQueries;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final KnownWordsQueries knownWordsQueries;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final NotTranslatableQueries notTranslatableQueries;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final NotificationQueries notificationQueries;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final OfflineTranslationQueries offlineTranslationQueries;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ReadingTimeQueries readingTimeQueries;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ReadingTimeV2Queries readingTimeV2Queries;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final RecommendationQueries recommendationQueries;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final RewordReferenceQueries rewordReferenceQueries;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final TextTranslationQueries textTranslationQueries;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f\"\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/database/database/SmartBookDatabaseImpl$Schema;", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "", "<init>", "()V", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "", "oldVersion", "newVersion", "f", "(Lapp/cash/sqldelight/db/SqlDriver;JJ)Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lapp/cash/sqldelight/db/SqlDriver;)Lkotlin/jvm/functions/Function1;", "", "Lapp/cash/sqldelight/db/AfterVersion;", "callbacks", "e", "(Lapp/cash/sqldelight/db/SqlDriver;JJ[Lapp/cash/sqldelight/db/AfterVersion;)Lkotlin/jvm/functions/Function1;", MobileAdsBridge.versionMethodName, "()J", "version", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Schema implements SqlSchema<QueryResult.AsyncValue<Unit>> {

        /* JADX INFO: renamed from: a */
        public static final Schema f107441a = new Schema();

        private Schema() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final Function1 m101227f(SqlDriver driver, long oldVersion, long newVersion) {
            return QueryResult.AsyncValue.m42631c(new SmartBookDatabaseImpl$Schema$migrateInternal$1(oldVersion, newVersion, driver, null));
        }

        @Override // app.cash.sqldelight.p011db.SqlSchema
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ QueryResult mo42618a(SqlDriver sqlDriver, long j3, long j4, AfterVersion[] afterVersionArr) {
            return QueryResult.AsyncValue.m42630b(m101229e(sqlDriver, j3, j4, afterVersionArr));
        }

        @Override // app.cash.sqldelight.p011db.SqlSchema
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ QueryResult mo42619b(SqlDriver sqlDriver) {
            return QueryResult.AsyncValue.m42630b(m101228d(sqlDriver));
        }

        /* JADX INFO: renamed from: d */
        public Function1 m101228d(SqlDriver driver) {
            Intrinsics.m151744j(driver, "driver");
            return QueryResult.AsyncValue.m42631c(new SmartBookDatabaseImpl$Schema$create$1(driver, null));
        }

        /* JADX INFO: renamed from: e */
        public Function1 m101229e(SqlDriver driver, long oldVersion, long newVersion, AfterVersion... callbacks) {
            Intrinsics.m151744j(driver, "driver");
            Intrinsics.m151744j(callbacks, "callbacks");
            return QueryResult.AsyncValue.m42631c(new SmartBookDatabaseImpl$Schema$migrate$1(oldVersion, callbacks, newVersion, driver, null));
        }

        @Override // app.cash.sqldelight.p011db.SqlSchema
        public long getVersion() {
            return 21L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartBookDatabaseImpl(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
        this.bookStatisticsQueries = new BookStatisticsQueries(driver);
        this.dividingQueries = new DividingQueries(driver);
        this.emphasisQueries = new EmphasisQueries(driver);
        this.knownWordsQueries = new KnownWordsQueries(driver);
        this.notTranslatableQueries = new NotTranslatableQueries(driver);
        this.notificationQueries = new NotificationQueries(driver);
        this.offlineTranslationQueries = new OfflineTranslationQueries(driver);
        this.readingTimeQueries = new ReadingTimeQueries(driver);
        this.readingTimeV2Queries = new ReadingTimeV2Queries(driver);
        this.recommendationQueries = new RecommendationQueries(driver);
        this.rewordReferenceQueries = new RewordReferenceQueries(driver);
        this.textTranslationQueries = new TextTranslationQueries(driver);
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: a, reason: from getter */
    public NotificationQueries getNotificationQueries() {
        return this.notificationQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: b, reason: from getter */
    public TextTranslationQueries getTextTranslationQueries() {
        return this.textTranslationQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: c, reason: from getter */
    public DividingQueries getDividingQueries() {
        return this.dividingQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: d, reason: from getter */
    public OfflineTranslationQueries getOfflineTranslationQueries() {
        return this.offlineTranslationQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: e, reason: from getter */
    public NotTranslatableQueries getNotTranslatableQueries() {
        return this.notTranslatableQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: f, reason: from getter */
    public RecommendationQueries getRecommendationQueries() {
        return this.recommendationQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: g, reason: from getter */
    public KnownWordsQueries getKnownWordsQueries() {
        return this.knownWordsQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: h, reason: from getter */
    public RewordReferenceQueries getRewordReferenceQueries() {
        return this.rewordReferenceQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: i, reason: from getter */
    public BookStatisticsQueries getBookStatisticsQueries() {
        return this.bookStatisticsQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: j, reason: from getter */
    public EmphasisQueries getEmphasisQueries() {
        return this.emphasisQueries;
    }

    @Override // com.kursx.smartbook.database.SmartBookDatabase
    /* JADX INFO: renamed from: k, reason: from getter */
    public ReadingTimeV2Queries getReadingTimeV2Queries() {
        return this.readingTimeV2Queries;
    }
}
