package com.kursx.smartbook.p211db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b!\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/db/NewDBImport;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "knownWordsRepository", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "", "newDBVersion", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/database/repository/KnownWordsRepository;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;J)V", "Landroid/database/sqlite/SQLiteDatabase;", "db", "", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "database", "", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toLanguage", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "c", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class NewDBImport extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewDBImport(Context context, BookStatisticsRepository bookStatisticsRepository, KnownWordsRepository knownWordsRepository, RecommendationsRepository recommendationsRepository, long j3) {
        super(context, "new_db.sqlite", (SQLiteDatabase.CursorFactory) null, (int) j3);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(knownWordsRepository, "knownWordsRepository");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.knownWordsRepository = knownWordsRepository;
        this.recommendationsRepository = recommendationsRepository;
    }

    /* JADX INFO: renamed from: d */
    public final void m101364d() {
        getWritableDatabase().execSQL("DELETE FROM dividing");
        getWritableDatabase().execSQL("DELETE FROM emphasis");
        getWritableDatabase().execSQL("DELETE FROM not_translatable");
        getWritableDatabase().execSQL("DELETE FROM notification");
        getWritableDatabase().execSQL("DELETE FROM offline_translation");
        getWritableDatabase().execSQL("DELETE FROM reword_reference");
        getWritableDatabase().execSQL("DELETE FROM text_translation");
    }

    /* JADX INFO: renamed from: e */
    public final Object m101365e(Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new NewDBImport$migrateBookStatistics$2(this, null), continuation);
    }

    /* JADX INFO: renamed from: g */
    public final Object m101366g(String str, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new NewDBImport$migrateKnownWords$2(this, str, null), continuation);
    }

    /* JADX INFO: renamed from: h */
    public final Object m101367h(Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new NewDBImport$migrateRecommendations$2(this, null), continuation);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion) {
        Intrinsics.m151744j(database, "database");
        if (oldVersion == 1) {
            database.execSQL("ALTER TABLE book_statistics ADD COLUMN clicks INTEGER NOT NULL DEFAULT 0;");
            database.execSQL("ALTER TABLE book_statistics ADD COLUMN finished INTEGER NOT NULL DEFAULT 0;");
            database.execSQL("DELETE FROM book_statistics WHERE file_name == '' OR time < 300;");
        }
        if (oldVersion <= 2) {
            database.execSQL("ALTER TABLE book_statistics ADD COLUMN sent INTEGER NOT NULL DEFAULT 0");
        }
        if (oldVersion <= 4) {
            database.execSQL("UPDATE book_statistics SET file_name = REPLACE(file_name, '/','');");
            database.execSQL("UPDATE book_statistics SET file_name = REPLACE(file_name, '#','');");
            database.execSQL("UPDATE book_statistics SET file_name = REPLACE(file_name, '$','');");
            database.execSQL("UPDATE book_statistics SET file_name = REPLACE(file_name, '\\','');");
            database.execSQL("UPDATE book_statistics SET file_name = REPLACE(file_name, '[','');");
            database.execSQL("UPDATE book_statistics SET file_name = REPLACE(file_name, ']','');");
            database.execSQL("UPDATE book_statistics SET file_name = REPLACE(file_name, '\\','');");
        }
        if (oldVersion <= 7) {
            database.execSQL("CREATE TABLE recommendation (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, word TEXT NOT NULL, language TEXT NOT NULL, count INTEGER NOT NULL DEFAULT 1);");
        }
        if (oldVersion <= 11) {
            database.execSQL("CREATE TABLE IF NOT EXISTS `known_word` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL);");
        }
    }
}
