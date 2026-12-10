package androidx.room.migration;

import androidx.sqlite.p010db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Landroidx/room/migration/MigrationImpl;", "Landroidx/room/migration/Migration;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "a", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "getMigrateCallback", "()Lkotlin/jvm/functions/Function1;", "migrateCallback", "room-ktx_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
final class MigrationImpl extends Migration {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 migrateCallback;

    @Override // androidx.room.migration.Migration
    /* JADX INFO: renamed from: a */
    public void mo40620a(SupportSQLiteDatabase database) {
        Intrinsics.m151744j(database, "database");
        this.migrateCallback.invoke(database);
    }
}
