package com.kursx.smartbook.database;

import app.cash.sqldelight.SuspendingTransacter;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlSchema;
import com.kursx.smartbook.database.database.SmartBookDatabaseImplKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import tables.BookStatisticsQueries;
import tables.DividingQueries;
import tables.EmphasisQueries;
import tables.KnownWordsQueries;
import tables.NotTranslatableQueries;
import tables.NotificationQueries;
import tables.OfflineTranslationQueries;
import tables.ReadingTimeV2Queries;
import tables.RecommendationQueries;
import tables.RewordReferenceQueries;
import tables.TextTranslationQueries;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00172\u00020\u0001:\u0001.R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lapp/cash/sqldelight/SuspendingTransacter;", "Ltables/BookStatisticsQueries;", "i", "()Ltables/BookStatisticsQueries;", "bookStatisticsQueries", "Ltables/DividingQueries;", "c", "()Ltables/DividingQueries;", "dividingQueries", "Ltables/EmphasisQueries;", "j", "()Ltables/EmphasisQueries;", "emphasisQueries", "Ltables/KnownWordsQueries;", "g", "()Ltables/KnownWordsQueries;", "knownWordsQueries", "Ltables/NotTranslatableQueries;", "e", "()Ltables/NotTranslatableQueries;", "notTranslatableQueries", "Ltables/NotificationQueries;", "a", "()Ltables/NotificationQueries;", "notificationQueries", "Ltables/OfflineTranslationQueries;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ltables/OfflineTranslationQueries;", "offlineTranslationQueries", "Ltables/ReadingTimeV2Queries;", CampaignEx.JSON_KEY_AD_K, "()Ltables/ReadingTimeV2Queries;", "readingTimeV2Queries", "Ltables/RecommendationQueries;", "f", "()Ltables/RecommendationQueries;", "recommendationQueries", "Ltables/RewordReferenceQueries;", "h", "()Ltables/RewordReferenceQueries;", "rewordReferenceQueries", "Ltables/TextTranslationQueries;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ltables/TextTranslationQueries;", "textTranslationQueries", "Companion", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface SmartBookDatabase extends SuspendingTransacter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f107124a;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/database/SmartBookDatabase$Companion;", "", "<init>", "()V", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "Lcom/kursx/smartbook/database/SmartBookDatabase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lapp/cash/sqldelight/db/SqlDriver;)Lcom/kursx/smartbook/database/SmartBookDatabase;", "Lapp/cash/sqldelight/db/SqlSchema;", "Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "", "a", "()Lapp/cash/sqldelight/db/SqlSchema;", "Schema", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f107124a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SqlSchema m101134a() {
            return SmartBookDatabaseImplKt.m101230a(Reflection.m151767b(SmartBookDatabase.class));
        }

        /* JADX INFO: renamed from: b */
        public final SmartBookDatabase m101135b(SqlDriver driver) {
            Intrinsics.m151744j(driver, "driver");
            return SmartBookDatabaseImplKt.m101231b(Reflection.m151767b(SmartBookDatabase.class), driver);
        }
    }

    /* JADX INFO: renamed from: a */
    NotificationQueries mo101123a();

    /* JADX INFO: renamed from: b */
    TextTranslationQueries mo101124b();

    /* JADX INFO: renamed from: c */
    DividingQueries mo101125c();

    /* JADX INFO: renamed from: d */
    OfflineTranslationQueries mo101126d();

    /* JADX INFO: renamed from: e */
    NotTranslatableQueries mo101127e();

    /* JADX INFO: renamed from: f */
    RecommendationQueries mo101128f();

    /* JADX INFO: renamed from: g */
    KnownWordsQueries mo101129g();

    /* JADX INFO: renamed from: h */
    RewordReferenceQueries mo101130h();

    /* JADX INFO: renamed from: i */
    BookStatisticsQueries mo101131i();

    /* JADX INFO: renamed from: j */
    EmphasisQueries mo101132j();

    /* JADX INFO: renamed from: k */
    ReadingTimeV2Queries mo101133k();
}
