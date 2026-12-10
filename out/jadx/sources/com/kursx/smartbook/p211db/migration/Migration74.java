package com.kursx.smartbook.p211db.migration;

import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/db/migration/Migration74;", "", "<init>", "()V", "Landroid/database/sqlite/SQLiteDatabase;", "database", "", "raw", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)V", "a", "(Landroid/database/sqlite/SQLiteDatabase;)V", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Migration74 {

    /* JADX INFO: renamed from: a */
    public static final Migration74 f107921a = new Migration74();

    private Migration74() {
    }

    /* JADX INFO: renamed from: b */
    private final void m101530b(SQLiteDatabase database, String raw) {
        try {
            database.execSQL(raw);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m101531a(SQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        database.execSQL("CREATE TABLE IF NOT EXISTS `lang` (`author` VARCHAR , `book` INTEGER , `lang` VARCHAR , `name` VARCHAR , `_id` INTEGER PRIMARY KEY AUTOINCREMENT )");
        m101530b(database, "ALTER TABLE book ADD COLUMN version FLOAT;");
        m101530b(database, "ALTER TABLE book ADD COLUMN config VARCHAR;");
        m101530b(database, "ALTER TABLE book ADD COLUMN wrapped SMALLINT;");
        m101530b(database, "ALTER TABLE enword ADD COLUMN tags VARCHAR;");
        m101530b(database, "ALTER TABLE ruword ADD COLUMN added VARCHAR;");
        m101530b(database, "ALTER TABLE ruword ADD COLUMN tags VARCHAR;");
        m101530b(database, "ALTER TABLE book ADD COLUMN direction VARCHAR;");
        m101530b(database, "ALTER TABLE bookmark ADD COLUMN last SMALLINT;");
        m101530b(database, "ALTER TABLE bookmark ADD COLUMN deleted SMALLINT;");
        m101530b(database, "ALTER TABLE bookmark ADD COLUMN filename VARCHAR;");
        m101530b(database, "ALTER TABLE book ADD COLUMN premium SMALLINT;");
        m101530b(database, "ALTER TABLE daytime ADD COLUMN book VARCHAR;");
        m101530b(database, "ALTER TABLE bookmark ADD COLUMN time LONG DEFAULT 0;");
        m101530b(database, "ALTER TABLE book ADD COLUMN time LONG DEFAULT 0;");
        m101530b(database, "ALTER TABLE pairword ADD COLUMN context VARCHAR;");
        m101530b(database, "ALTER TABLE daytime ADD COLUMN sent SMALLINT DEFAULT 0;");
        m101530b(database, "ALTER TABLE book ADD COLUMN offline SMALLINT;");
        m101530b(database, "ALTER TABLE enword ADD COLUMN added VARCHAR DEFAULT '';");
        database.execSQL("UPDATE bookmark SET last = 0;");
        database.execSQL("UPDATE bookmark SET deleted = 0;");
        m101530b(database, "UPDATE bookmark SET filename = (SELECT filename FROM book WHERE _id = bookmark.book)");
        database.execSQL("DELETE FROM bookmark WHERE filename IS NULL OR chapters_path = \"\";");
        database.execSQL("UPDATE pairword SET context = '' WHERE context IS NULL;");
    }
}
