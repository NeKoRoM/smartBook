package androidx.work.impl;

import androidx.room.migration.Migration;
import androidx.sqlite.p010db.SupportSQLiteDatabase;

/* JADX INFO: loaded from: classes14.dex */
class WorkDatabase_AutoMigration_18_19_Impl extends Migration {
    public WorkDatabase_AutoMigration_18_19_Impl() {
        super(18, 19);
    }

    @Override // androidx.room.migration.Migration
    /* JADX INFO: renamed from: a */
    public void mo40620a(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.mo40331H("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
